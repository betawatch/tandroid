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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class c59 extends e {
    public boolean E;
    public boolean F;
    public u49 G;
    public boolean H;
    public final y49 I;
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
    public h49 a0;
    public long b;
    public int b0;
    public gj4 c;
    public int c0;
    public q59 d;
    public int d0;
    public g59 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public a59 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final cs9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public r04 y;

    public c59(Bundle bundle) {
        super(bundle);
        this.I = new y49(this, (byte) 0);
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
        this.p0 = new cs9();
        this.q0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void a0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void d0(e eVar) {
        mb1.j0(eVar.getParentActivity(), 1, new md(eVar.getCurrentAccount(), (Object) eVar, (byte) 13));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float z2 = zzb.z(f, 2.0f, 3.0f, f * f);
            if (!z) {
                z2 = 1.0f - z2;
            }
            iArr[i] = ((int) ((z2 * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            pl.j3(parentActivity, false);
            pl.p3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.s0 == null) {
                    this.s0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    public final void b0(AnimatorSet animatorSet) {
        m0();
        boolean z = !this.E;
        int i = this.currentAccount;
        this.Z = i;
        this.X = es7.f(i).p(null, -1, z);
        this.Y = es7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        q59 q59Var;
        if (this.h == null || (q59Var = this.d) == null || q59Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - pl.M(10.0f)));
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
        u49 u49Var = this.G;
        if (u49Var != null) {
            u49Var.g();
            this.G = null;
        }
        g59 g59Var = this.e;
        if (g59Var != null) {
            g59Var.l();
            this.e = null;
        }
        super.clearViews();
        q59 q59Var = this.d;
        if (q59Var != null) {
            q59Var.O0();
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
        e59 e59Var;
        char c;
        boolean startsWith;
        long j2;
        e59 e59Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        z39[] z39VarArr = z39.f;
        if (z39VarArr[i] == null) {
            z39VarArr[i] = new z39(i);
        }
        z39 z39Var = z39VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = z39Var.b;
        le0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = z39Var.b;
        bb8 bb8Var = new bb8((Object) this, (Object) z39Var, (Object) (tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null), (byte) 19);
        byte b = 7;
        byte b2 = 0;
        if (z39Var.d) {
            bb8Var.run();
        } else {
            z39Var.e.add(bb8Var);
            if (!z39Var.c) {
                z39Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = z39Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(z39Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new qc(b2), new rn8(z39Var, b));
            }
        }
        Activity parentActivity = getParentActivity();
        dz7 dz7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (dz7Var != null && this.c == null) {
            gj4 gj4Var = new gj4((Object) dz7Var, (byte) 20);
            dz7Var.b.add(gj4Var);
            dz7Var.a();
            this.c = gj4Var;
        }
        int i2 = this.currentAccount;
        long j3 = this.a;
        long j4 = this.b;
        ah7 s1 = ah7.s1(i2);
        String k = a10.k(new StringBuilder("https://"), s1.P2, "/");
        if (j3 != 0 || j4 == 0) {
            if (j3 == ygc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j3));
            String p = X1 != null ? mhc.p(X1) : null;
            if (p != null) {
                j2 = 0;
                e59Var = new e59(k.concat(p), p, true, false, z, j3, z);
            } else if (z) {
                if (X1 == null || X1.phone == null) {
                    j = 0;
                } else {
                    ArrayList v = jx2.r(i2).v(6);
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
                            ArrayList v2 = jx2.r(i2).v(7);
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
                                str2 = a10.i("+", str2);
                            }
                            String str3 = str2;
                            j = 0;
                            e59Var = new e59(a10.i(k, str3), str3, false, false, true, j3, true);
                            e59Var2 = e59Var;
                        }
                        if (c != 0) {
                        }
                        startsWith = X1.phone.startsWith("+");
                        String str22 = X1.phone;
                        if (!startsWith) {
                        }
                        String str32 = str22;
                        j = 0;
                        e59Var = new e59(a10.i(k, str32), str32, false, false, true, j3, true);
                        e59Var2 = e59Var;
                    }
                    j = 0;
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = s1.P4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : s1.P4;
                e59Var = new e59(tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null, X1 != null ? mhc.r(X1) : str, false, true, true, j3, true);
                e59Var2 = e59Var;
            } else {
                j2 = 0;
                e59Var = new e59(k, X1 != null ? mhc.r(X1) : str, false, false, false, j3, false);
            }
            j = j2;
            e59Var2 = e59Var;
        } else {
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j4));
            String K = oe2.K(M0, false);
            if (K != null) {
                e59Var2 = new e59(k.concat(K), K, true, false, false, -j4, oe2.w(1, M0));
                j = 0;
            } else {
                j = 0;
                e59Var2 = new e59(k, M0 != null ? M0.title : "", false, false, false, -j4, false);
            }
        }
        this.f = new FrameLayout(context);
        q59 q59Var = new q59(context, this.currentAccount, e59Var2.a, e59Var2.b, e59Var2.c, new gj4((Object) this, (byte) 29));
        this.d = q59Var;
        this.f.addView(q59Var, sye.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean Q1 = pl.Q1();
            q59 q59Var2 = this.d;
            if (Q1) {
                q59Var2.setReveal(1.0f);
                q59Var2.T4 = false;
            } else {
                q59Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        g59 g59Var = this.e;
        if (g59Var != null) {
            g59Var.l();
        }
        int i5 = this.currentAccount;
        q59 q59Var3 = this.d;
        g59 g59Var2 = new g59(i5, q59Var3, e59Var2);
        this.e = g59Var2;
        boolean z2 = e59Var2.d;
        q59Var3.setTimerOnly(z2);
        q59Var3.setTemporaryLink(z2);
        LongSparseArray h = g59.h(i5);
        long j5 = e59Var2.f;
        f59 f59Var = (f59) h.get(j5);
        if (f59Var != null) {
            shareTheme = f59Var.a;
        } else {
            ah7 s12 = ah7.s1(i5);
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
            q59Var3.setInstantTheme(true);
            g59Var2.a(shareTheme);
            q59Var3.setInstantTheme(false);
        }
        boolean z3 = e59Var2.g;
        q59Var3.setThemeEditable(z3);
        if (z3) {
            q59Var3.setGiftsOwner(j5);
        }
        if (e59Var2.e) {
            es7.f(i5).b(g59Var2, es7.k0);
            if (z2) {
                ah7 s13 = ah7.s1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = s13.P4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : s13.P4;
                g59Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    g59Var2.m();
                } else {
                    q59Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            g59Var2.r();
            g59Var2.g();
            g59Var2.p();
        } else {
            q59Var3.setFeeStars(j);
            g59Var2.g();
        }
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        i15 i15Var = new i15(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!i15Var.j2) {
            i15Var.j2 = true;
            m4b m4bVar = i15Var.l2;
            if (m4bVar != null && (m4bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) i15Var.l2.getParent();
                int indexOfChild = viewGroup.indexOfChild(i15Var.l2);
                viewGroup.removeView(i15Var.l2);
                m4b m4bVar2 = new m4b(i15Var.getContext(), es7.Y3, 2);
                i15Var.l2 = m4bVar2;
                viewGroup.addView(m4bVar2, indexOfChild, sye.c(-1.0f, -1));
            }
            oa6 oa6Var = i15Var.m2;
            if (oa6Var != null) {
                String M0 = qf6.M0(2131750239, null);
                a31 a31Var = i15Var.a2;
                a31Var.setText(M0);
                a31Var.setBreakStrategy(2);
                oa6Var.setVisibility(8);
            }
            i15Var.P1.O(false);
        }
        i15Var.show();
    }

    public final void f0() {
        if (this.G != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.k7);
        rectF2.set(this.d.h7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - pl.M(20.0f), (this.f.getHeight() / 2.0f) - pl.M(20.0f), (this.f.getWidth() / 2.0f) + pl.M(20.0f), (this.f.getHeight() / 2.0f) + pl.M(20.0f));
        }
        this.d.setScanHidden(true);
        u49 u49Var = new u49(getParentActivity(), rectF, rectF2, new ap3((Object) this, (byte) 28));
        this.G = u49Var;
        u49Var.setButtonLabel(qf6.M0(2131746184, null));
        u49 u49Var2 = this.G;
        u49Var2.setOnGallery(new s49(this, u49Var2, (byte) 3));
        this.f.addView(this.G, sye.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        a59 a59Var = this.h;
        if (!z) {
            if (a59Var != null && a59Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            r04 r04Var = this.y;
            if (r04Var == null || r04Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (a59Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            a59 a59Var2 = new a59(this, getParentActivity(), this.currentAccount, new z49(this));
            this.h = a59Var2;
            a59Var2.setOutlineProvider(new b59(this, (byte) 0));
            this.h.setClipToOutline(true);
            r04 r04Var2 = new r04(getParentActivity(), new yt8(this, (byte) 3));
            this.y = r04Var2;
            r04Var2.b = this.h;
            this.d.setOnPicksChanged(new y49(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, sye.e(-1, -1, 48));
            c0();
            this.f.post(new y49(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, sye.e(-1, -1, 48));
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
        o59 o59Var = this.d.n;
        int i4 = t0 ^ (o59Var != null ? o59Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        a59 a59Var3 = this.h;
        q59 q59Var = this.d;
        o59 o59Var2 = q59Var.n;
        int i5 = o59Var2 != null ? o59Var2.b : -16777216;
        if (i5 != q59Var.c2) {
            q59Var.c2 = i5;
            q59Var.d2 = (mo2.f(0.13f, -1, q59.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        a59Var3.setHeaderColor(q59Var.d2);
        if (this.h.getVisibility() != 0) {
            a59 a59Var4 = this.h;
            if (a59Var4.K) {
                a59Var4.K = false;
                a59Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.r0) {
            return;
        }
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0() {
        q59 q59Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (q59Var = this.d) == null || q59Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new s49(this, T0, (byte) 2));
            }
        }
    }

    public final void i0(String str) {
        q59 q59Var;
        if (getParentActivity() == null || (q59Var = this.d) == null || q59Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri C0 = T0 != null ? pl.C0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, qf6.M0(2131748916, null)));
        } catch (ActivityNotFoundException e) {
            ve4.g(e, true);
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

    public final void k0(Canvas canvas, View view, float f, float f2, float f3) {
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
        q59 q59Var = this.d;
        int[] iArr2 = this.l0;
        q59Var.getLocationOnScreen(iArr2);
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
        q59 q59Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = q59Var2.A1;
        paint.setColor(q59Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        o59 o59Var = this.d.n;
        paint2.setColor(o59Var != null ? o59Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        a59 a59Var;
        if (this.r0 || (a59Var = this.h) == null) {
            return;
        }
        l49 tabs = a59Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(pl.M(20.0f));
        float[] fArr = dod.a[0];
        int ceil = (int) Math.ceil(pl.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new md8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new v49(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new b59(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = pl.M(10.0f);
            int M2 = pl.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        h49 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new w49(this, grid, tabs);
        grid.f3 = new s03(this, grid, (byte) 2);
        r04 r04Var = this.y;
        if (r04Var.U != grid) {
            r04Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new hq2(r04Var, (byte) 10));
        }
        int M3 = pl.M(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, pl.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new dk1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            es7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            es7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        q59 q59Var;
        h49 h49Var = this.a0;
        if (h49Var == null || (q59Var = this.d) == null) {
            return;
        }
        int M = pl.M(q59Var.J.isEmpty() ? 12.0f : 73.0f);
        if (h49Var.getPaddingBottom() != M) {
            h49Var.setPadding(h49Var.getPaddingLeft(), h49Var.getPaddingTop(), h49Var.getPaddingRight(), M);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        u49 u49Var = this.G;
        if (u49Var != null) {
            if (z) {
                u49Var.e();
            }
            return false;
        }
        q59 q59Var = this.d;
        if (q59Var != null) {
            float f = q59Var.l1;
            if (f > 0.5f || q59Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        q59Var.m1 = 0.0f;
                    } else if (q59Var.g1 > 0.5f) {
                        q59Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || pl.Q1()) {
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
        byte b = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new mt7(this, (byte) 28));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new dx((Object) this, z, (Object) runnable, (byte) 9));
        pl.e3(new s49(this, animatorSet, b));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && mka.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        gj4 gj4Var = this.c;
        if (gj4Var != null) {
            dz7 dz7Var = (dz7) gj4Var.b;
            if (dz7Var.b.remove(gj4Var)) {
                dz7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        u49 u49Var = this.G;
        if (u49Var != null) {
            u49Var.g();
            this.G = null;
        }
        g59 g59Var = this.e;
        if (g59Var != null) {
            g59Var.l();
            this.e = null;
        }
        q59 q59Var = this.d;
        if (q59Var != null) {
            q59Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        u49 u49Var = this.G;
        if (u49Var != null) {
            u49Var.g();
            u49 u49Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(u49Var2);
            }
            if (this.G == u49Var2) {
                this.G = null;
            }
            q59 q59Var = this.d;
            if (q59Var != null) {
                q59Var.setScanHidden(false);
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
                h0();
            }
            this.F = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            f0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = pl.U2(qf6.M0(2131746217, null));
        alertDialog$Builder.j(qf6.M0(2131747014, null), new v49(this));
        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
        int i2 = wtb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            pl.j3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            q59 q59Var = this.d;
            if (q59Var != null) {
                q59Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = b49.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && mka.o() == 2) {
            j = Math.max(0L, Math.round(dod.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        y49 y49Var = this.I;
        frameLayout.removeCallbacks(y49Var);
        this.f.postDelayed(y49Var, j + 680);
    }
}
