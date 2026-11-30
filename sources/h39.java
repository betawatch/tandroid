// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class h39 extends e {
    public boolean E;
    public boolean F;
    public x29 G;
    public boolean H;
    public final b39 I;
    public int J;
    public final Paint K;
    public float L;
    public final int[] M;
    public final int[] N;
    public LinearGradient O;
    public final Paint P;
    public final Matrix Q;
    public final Paint R;
    public final RectF S;
    public final float[] T;
    public final int[] U;
    public final int[] V;
    public LinearGradient W;
    public int X;
    public int Y;
    public int Z;
    public long a;
    public m29 a0;
    public long b;
    public int b0;
    public yj3 c;
    public int c0;
    public v39 d;
    public int d0;
    public l39 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public f39 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final iq9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public zy3 y;

    public h39(Bundle bundle) {
        super(bundle);
        this.I = new b39(this, (byte) 0);
        this.K = new Paint();
        this.L = Float.NaN;
        this.M = new int[2];
        this.N = new int[2];
        this.P = new Paint();
        this.Q = new Matrix();
        this.R = new Paint(1);
        this.S = new RectF();
        this.T = new float[2];
        this.U = new int[2];
        this.V = new int[2];
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.h0 = new Paint();
        this.i0 = new RectF();
        this.j0 = new int[2];
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new Path();
        this.n0 = new RectF();
        this.p0 = new iq9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void Z(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Z(viewGroup.getChildAt(i));
            }
        }
    }

    public static void c0(e eVar) {
        na1.i0(eVar.getParentActivity(), 1, new ed(eVar.getCurrentAccount(), (Object) eVar, (byte) 14));
    }

    public static LinearGradient i0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = irb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Y() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            hl.i3(parentActivity, false);
            hl.o3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void a0(AnimatorSet animatorSet) {
        l0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = lq7.f(i).p(null, -1, z);
        this.Y = lq7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void b0() {
        v39 v39Var;
        if (this.h == null || (v39Var = this.d) == null || v39Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - hl.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        x29 x29Var = this.G;
        if (x29Var != null) {
            x29Var.g();
            this.G = null;
        }
        l39 l39Var = this.e;
        if (l39Var != null) {
            l39Var.l();
            this.e = null;
        }
        super.clearViews();
        v39 v39Var = this.d;
        if (v39Var != null) {
            v39Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.a0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01aa, code lost:
    
        if (r3 != 1) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bd  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        long j;
        j39 j39Var;
        char c;
        boolean startsWith;
        long j2;
        j39 j39Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        e29[] e29VarArr = e29.f;
        if (e29VarArr[i] == null) {
            e29VarArr[i] = new e29(i);
        }
        e29 e29Var = e29VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = e29Var.b;
        nd0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = e29Var.b;
        h98 h98Var = new h98((Object) this, (Object) e29Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 19);
        byte b = 7;
        byte b2 = 0;
        if (e29Var.d) {
            h98Var.run();
        } else {
            e29Var.e.add(h98Var);
            if (!e29Var.c) {
                e29Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = e29Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(e29Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new ic(b2), new wl8(e29Var, b));
            }
        }
        Activity parentActivity = getParentActivity();
        ix7 ix7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (ix7Var != null && this.c == null) {
            yj3 yj3Var = new yj3((Object) ix7Var, (byte) 24);
            ix7Var.b.add(yj3Var);
            ix7Var.a();
            this.c = yj3Var;
        }
        int i2 = this.currentAccount;
        long j3 = this.a;
        long j4 = this.b;
        ef7 s1 = ef7.s1(i2);
        String k = b00.k(new StringBuilder("https://"), s1.N2, "/");
        if (j3 != 0 || j4 == 0) {
            if (j3 == wec.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j3));
            String p = X1 != null ? jfc.p(X1) : null;
            if (p != null) {
                j2 = 0;
                j39Var = new j39(k.concat(p), p, true, false, z, j3, z);
            } else if (z) {
                if (X1 == null || X1.phone == null) {
                    j = 0;
                } else {
                    ArrayList v = wv2.r(i2).v(6);
                    if (v != null) {
                        int size = v.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = v.get(i3);
                            i3++;
                            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) obj;
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowAll)) {
                                if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                                    break;
                                }
                                if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                                    c = 1;
                                    break;
                                }
                            } else {
                                c = 0;
                                break;
                            }
                        }
                        c = 2;
                        if (c == 2) {
                            ArrayList v2 = wv2.r(i2).v(7);
                            if (v2 != null && !v2.isEmpty()) {
                                int size2 = v2.size();
                                int i4 = 0;
                                while (i4 < size2) {
                                    Object obj2 = v2.get(i4);
                                    i4++;
                                    TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj2;
                                    if (!(privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll)) {
                                        if ((privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll) || (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts)) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            startsWith = X1.phone.startsWith("+");
                            String str2 = X1.phone;
                            if (!startsWith) {
                                str2 = b00.i("+", str2);
                            }
                            String str3 = str2;
                            j = 0;
                            j39Var = new j39(b00.i(k, str3), str3, false, false, true, j3, true);
                            j39Var2 = j39Var;
                        }
                        if (c != 0) {
                        }
                        startsWith = X1.phone.startsWith("+");
                        String str22 = X1.phone;
                        if (!startsWith) {
                        }
                        String str32 = str22;
                        j = 0;
                        j39Var = new j39(b00.i(k, str32), str32, false, false, true, j3, true);
                        j39Var2 = j39Var;
                    }
                    j = 0;
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.N4;
                j39Var = new j39(tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null, X1 != null ? jfc.r(X1) : str, false, true, true, j3, true);
                j39Var2 = j39Var;
            } else {
                j2 = 0;
                j39Var = new j39(k, X1 != null ? jfc.r(X1) : str, false, false, false, j3, false);
            }
            j = j2;
            j39Var2 = j39Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j4));
            String K = gd2.K(M0, false);
            if (K != null) {
                j39Var2 = new j39(k.concat(K), K, true, false, false, -j4, gd2.w(1, M0));
                j = 0;
            } else {
                j = 0;
                j39Var2 = new j39(k, M0 != null ? M0.title : "", false, false, false, -j4, false);
            }
        }
        this.f = new FrameLayout(context);
        v39 v39Var = new v39(context, this.currentAccount, j39Var2.a, j39Var2.b, j39Var2.c, new d39(this, (byte) 0));
        this.d = v39Var;
        this.f.addView(v39Var, rwe.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean P1 = hl.P1();
            v39 v39Var2 = this.d;
            if (P1) {
                v39Var2.setReveal(1.0f);
                v39Var2.T4 = false;
            } else {
                v39Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        l39 l39Var = this.e;
        if (l39Var != null) {
            l39Var.l();
        }
        int i5 = this.currentAccount;
        v39 v39Var3 = this.d;
        l39 l39Var2 = new l39(i5, v39Var3, j39Var2);
        this.e = l39Var2;
        boolean z2 = j39Var2.d;
        v39Var3.setTimerOnly(z2);
        v39Var3.setTemporaryLink(z2);
        LongSparseArray h = l39.h(i5);
        long j5 = j39Var2.f;
        k39 k39Var = (k39) h.get(j5);
        if (k39Var != null) {
            shareTheme = k39Var.a;
        } else {
            ef7 s12 = ef7.s1(i5);
            if (j5 > j) {
                TLRPC.UserFull Y1 = s12.Y1(j5);
                if (Y1 != null) {
                    shareTheme = Y1.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull N0 = s12.N0(-j5);
                if (N0 != null) {
                    shareTheme = N0.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            }
        }
        if (shareTheme != null) {
            v39Var3.setInstantTheme(true);
            l39Var2.a(shareTheme);
            v39Var3.setInstantTheme(false);
        }
        boolean z3 = j39Var2.g;
        v39Var3.setThemeEditable(z3);
        if (z3) {
            v39Var3.setGiftsOwner(j5);
        }
        if (j39Var2.e) {
            lq7.f(i5).b(l39Var2, lq7.k0);
            if (z2) {
                ef7 s13 = ef7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.N4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.N4;
                l39Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    l39Var2.m();
                } else {
                    v39Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            l39Var2.r();
            l39Var2.g();
            l39Var2.p();
        } else {
            v39Var3.setFeeStars(j);
            l39Var2.g();
        }
        return this.f;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        qz4 qz4Var = new qz4(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!qz4Var.n2) {
            qz4Var.n2 = true;
            o2b o2bVar = qz4Var.p2;
            if (o2bVar != null && (o2bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) qz4Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(qz4Var.p2);
                viewGroup.removeView(qz4Var.p2);
                o2b o2bVar2 = new o2b(qz4Var.getContext(), lq7.Y3, 2);
                qz4Var.p2 = o2bVar2;
                viewGroup.addView(o2bVar2, indexOfChild, rwe.c(-1.0f, -1));
            }
            v86 v86Var = qz4Var.q2;
            if (v86Var != null) {
                String M0 = xd6.M0(2131750239, null);
                c21 c21Var = qz4Var.e2;
                c21Var.setText(M0);
                c21Var.setBreakStrategy(2);
                v86Var.setVisibility(8);
            }
            qz4Var.T1.O(false);
        }
        qz4Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - hl.M(20.0f), (this.f.getHeight() / 2.0f) - hl.M(20.0f), (this.f.getWidth() / 2.0f) + hl.M(20.0f), (this.f.getHeight() / 2.0f) + hl.M(20.0f));
        }
        this.d.setScanHidden(true);
        byte b = 2;
        x29 x29Var = new x29(getParentActivity(), rectF, rectF2, new du8(this, b));
        this.G = x29Var;
        x29Var.setButtonLabel(xd6.M0(2131746189, null));
        x29 x29Var2 = this.G;
        x29Var2.setOnGallery(new c39(this, x29Var2, b));
        this.f.addView(this.G, rwe.c(-1.0f, -1));
    }

    public final void f0(float f, float f2, boolean z) {
        f39 f39Var = this.h;
        if (!z) {
            if (f39Var != null && f39Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            zy3 zy3Var = this.y;
            if (zy3Var == null || zy3Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (f39Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            f39 f39Var2 = new f39(this, getParentActivity(), this.currentAccount, new e39(this));
            this.h = f39Var2;
            f39Var2.setOutlineProvider(new g39(this, (byte) 0));
            this.h.setClipToOutline(true);
            zy3 zy3Var2 = new zy3(getParentActivity(), new es8(this, (byte) 3));
            this.y = zy3Var2;
            zy3Var2.b = this.h;
            this.d.setOnPicksChanged(new b39(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, rwe.e(-1, -1, 48));
            b0();
            this.f.post(new b39(this, (byte) 2));
        }
        b0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, rwe.e(-1, -1, 48));
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        if (layoutParams2.height != i || layoutParams2.leftMargin != i2 || layoutParams2.rightMargin != i3) {
            layoutParams2.height = i;
            layoutParams2.leftMargin = i2;
            layoutParams2.rightMargin = i3;
            this.y.setLayoutParams(layoutParams2);
        }
        this.y.setTranslationY(f);
        this.y.setAlpha(f2);
        this.y.invalidateOutline();
        this.y.invalidate();
        if (this.y.getVisibility() != 0) {
            this.y.setVisibility(0);
        }
        int t0 = this.d.t0();
        t39 t39Var = this.d.n;
        int i4 = t0 ^ (t39Var != null ? t39Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        f39 f39Var3 = this.h;
        v39 v39Var = this.d;
        t39 t39Var2 = v39Var.n;
        int i5 = t39Var2 != null ? t39Var2.b : -16777216;
        if (i5 != v39Var.c2) {
            v39Var.c2 = i5;
            v39Var.d2 = (fn2.f(0.13f, -1, v39.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        f39Var3.setHeaderColor(v39Var.d2);
        if (this.h.getVisibility() != 0) {
            f39 f39Var4 = this.h;
            if (f39Var4.K) {
                f39Var4.K = false;
                f39Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        k0();
    }

    public final void g0() {
        v39 v39Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (v39Var = this.d) == null || v39Var.getCurrentLink() == null) {
            return;
        }
        byte b = 1;
        if ((Build.VERSION.SDK_INT <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.c(new c39(this, T0, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0(String str) {
        v39 v39Var;
        if (getParentActivity() == null || (v39Var = this.d) == null || v39Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? hl.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (C0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", C0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, xd6.M0(2131748916, null)));
        } catch (ActivityNotFoundException e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void j0(Canvas canvas, View view, float f, float f2, float f3) {
        if (this.a0 == null || this.d == null) {
            return;
        }
        float f4 = this.b0;
        RectF rectF = this.i0;
        rectF.set(f + f4, this.c0 + 0.0f, f2 - f4, f3 - this.d0);
        canvas.save();
        this.m0.rewind();
        this.m0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.m0);
        int[] iArr = this.j0;
        view.getLocationOnScreen(iArr);
        v39 v39Var = this.d;
        int[] iArr2 = this.l0;
        v39Var.getLocationOnScreen(iArr2);
        float max = Math.max(0.01f, view.getScaleX());
        canvas.translate(f, 0.0f);
        float f5 = 1.0f / max;
        canvas.scale(f5, f5);
        float f6 = (rectF.left - f) * max;
        float f7 = (rectF.top - 0.0f) * max;
        float f8 = (rectF.right - f) * max;
        float f9 = (rectF.bottom - 0.0f) * max;
        RectF rectF2 = this.n0;
        rectF2.set(f6, f7, f8, f9);
        v39 v39Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = v39Var2.A1;
        paint.setColor(v39Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        t39 t39Var = this.d.n;
        paint2.setColor(t39Var != null ? t39Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void k0() {
        f39 f39Var;
        if (this.r0 || (f39Var = this.h) == null) {
            return;
        }
        q29 tabs = f39Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(hl.M(20.0f));
        float[] fArr = zld.a[0];
        int ceil = (int) Math.ceil(hl.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new rb8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new y29(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new g39(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = hl.M(10.0f);
            int M2 = hl.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        m29 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new z29(this, grid, tabs);
        grid.f3 = new fz2(this, grid, (byte) 2);
        zy3 zy3Var = this.y;
        byte b = 9;
        if (zy3Var.U != grid) {
            zy3Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new dp2(zy3Var, b));
        }
        int M3 = hl.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, hl.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        m0();
        grid.setClipToPadding(false);
        grid.j(new dj1(this, tabs, b));
        tabs.bringToFront();
    }

    public final void l0() {
        if (this.X >= 0) {
            lq7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            lq7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void m0() {
        v39 v39Var;
        m29 m29Var = this.a0;
        if (m29Var == null || (v39Var = this.d) == null) {
            return;
        }
        int M = hl.M(v39Var.J.isEmpty() ? 12.0f : 73.0f);
        if (m29Var.getPaddingBottom() != M) {
            m29Var.setPadding(m29Var.getPaddingLeft(), m29Var.getPaddingTop(), m29Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        x29 x29Var = this.G;
        if (x29Var != null) {
            if (z) {
                x29Var.e();
            }
            return false;
        }
        v39 v39Var = this.d;
        if (v39Var != null) {
            float f = v39Var.l1;
            if (f > 0.5f || v39Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        v39Var.m1 = 0.0f;
                    } else if (v39Var.g1 > 0.5f) {
                        v39Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || hl.P1()) {
            return null;
        }
        this.d.setRevealOpening(z);
        float f = 1.0f;
        float f2 = 0.0f;
        this.d.setReveal(z ? 0.0f : 1.0f);
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        byte b = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new p18(this, (byte) 24));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new qw((Object) this, z, (Object) runnable, (byte) 9));
        hl.d3(new c39(this, animatorSet, b));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && qia.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l0();
        yj3 yj3Var = this.c;
        if (yj3Var != null) {
            ix7 ix7Var = (ix7) yj3Var.b;
            if (ix7Var.b.remove(yj3Var)) {
                ix7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        x29 x29Var = this.G;
        if (x29Var != null) {
            x29Var.g();
            this.G = null;
        }
        l39 l39Var = this.e;
        if (l39Var != null) {
            l39Var.l();
            this.e = null;
        }
        v39 v39Var = this.d;
        if (v39Var != null) {
            v39Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        x29 x29Var = this.G;
        if (x29Var != null) {
            x29Var.g();
            x29 x29Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(x29Var2);
            }
            if (this.G == x29Var2) {
                this.G = null;
            }
            v39 v39Var = this.d;
            if (v39Var != null) {
                v39Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || Build.VERSION.SDK_INT < 29 || this.s0 == null) {
            return;
        }
        parentActivity.getWindow().setNavigationBarContrastEnforced(this.s0.booleanValue());
        this.s0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 4) {
            boolean z = iArr.length > 0 && iArr[0] == 0;
            if (this.F && z) {
                this.F = false;
                g0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            e0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hl.T2(xd6.M0(2131746222, null));
        alertDialog$Builder.j(xd6.M0(2131747019, null), new y29(this));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        int i2 = xrb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, xrb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Y();
        if (getParentActivity() != null) {
            hl.i3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            v39 v39Var = this.d;
            if (v39Var != null) {
                v39Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = g29.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && qia.o() == 2) {
            j = Math.max(0L, Math.round(zld.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        b39 b39Var = this.I;
        frameLayout.removeCallbacks(b39Var);
        this.f.postDelayed(b39Var, j + 680);
    }
}
