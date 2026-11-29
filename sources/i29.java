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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class i29 extends e {
    public boolean E;
    public boolean F;
    public y19 G;
    public boolean H;
    public final c29 I;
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
    public n19 a0;
    public long b;
    public int b0;
    public tk3 c;
    public int c0;
    public w29 d;
    public int d0;
    public m29 e;
    public float e0;
    public FrameLayout f;
    public boolean f0;
    public LinearGradient g0;
    public g29 h;
    public final Paint h0;
    public final RectF i0;
    public final int[] j0;
    public final int[] k0;
    public final int[] l0;
    private final Path m0;
    public float n;
    public final RectF n0;
    public Paint o0;
    public final kp9 p0;
    public final RectF q0;
    public float r;
    public boolean r0;
    public float s;
    public Boolean s0;
    public float w;
    public float x;
    public sz3 y;

    public i29(Bundle bundle) {
        super(bundle);
        this.I = new c29(this, (byte) 0);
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
        this.p0 = new kp9();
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
        nb1.j0(eVar.getParentActivity(), 1, new ee(eVar.getCurrentAccount(), (Object) eVar, (byte) 14));
    }

    public static LinearGradient j0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = yqb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final void Z() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            hm.h3(parentActivity, false);
            hm.n3(window, false);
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
        this.X = op7.f(i).p(null, -1, z);
        this.Y = op7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void c0() {
        w29 w29Var;
        if (this.h == null || (w29Var = this.d) == null || w29Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - hm.L(10.0f)));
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
        y19 y19Var = this.G;
        if (y19Var != null) {
            y19Var.g();
            this.G = null;
        }
        m29 m29Var = this.e;
        if (m29Var != null) {
            m29Var.l();
            this.e = null;
        }
        super.clearViews();
        w29 w29Var = this.d;
        if (w29Var != null) {
            w29Var.O0();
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

    /* JADX WARN: Code restructure failed: missing block: B:137:0x01ab, code lost:
    
        if (r5 != 1) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01be  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        k29 k29Var;
        long j;
        char c;
        boolean startsWith;
        k29 k29Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        f19[] f19VarArr = f19.f;
        if (f19VarArr[i] == null) {
            f19VarArr[i] = new f19(i);
        }
        f19 f19Var = f19VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = f19Var.b;
        ne0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = f19Var.b;
        bd8 bd8Var = new bd8(this, f19Var, tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null, (byte) 14);
        byte b = 6;
        byte b2 = 0;
        if (f19Var.d) {
            bd8Var.run();
        } else {
            f19Var.e.add(bd8Var);
            if (!f19Var.c) {
                f19Var.c = true;
                TLRPC.TL_messages_getShareThemeBackdrops tL_messages_getShareThemeBackdrops = new TLRPC.TL_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = f19Var.b;
                tL_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(f19Var.a).sendRequestTyped(tL_messages_getShareThemeBackdrops, new lc(b2), new tl8(f19Var, b));
            }
        }
        Activity parentActivity = getParentActivity();
        kw7 kw7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).t1 : null;
        if (kw7Var != null && this.c == null) {
            tk3 tk3Var = new tk3((Object) kw7Var, (byte) 24);
            kw7Var.b.add(tk3Var);
            kw7Var.a();
            this.c = tk3Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        ye7 t1 = ye7.t1(i2);
        String k = b10.k(new StringBuilder("https://"), t1.N2, "/");
        long j4 = 0;
        if (j2 != 0 || j3 == 0) {
            if (j2 == aec.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User Y1 = t1.Y1(Long.valueOf(j2));
            String p = Y1 != null ? nec.p(Y1) : null;
            if (p != null) {
                j = 0;
                k29Var = new k29(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (Y1 != null && Y1.phone != null) {
                    ArrayList v = rw2.r(i2).v(6);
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
                            ArrayList v2 = rw2.r(i2).v(7);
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
                            startsWith = Y1.phone.startsWith("+");
                            String str2 = Y1.phone;
                            if (!startsWith) {
                                str2 = b10.i("+", str2);
                            }
                            String str3 = str2;
                            j = 0;
                            k29Var = new k29(b10.i(k, str3), str3, false, false, true, j2, true);
                        }
                        if (c != 0) {
                        }
                        startsWith = Y1.phone.startsWith("+");
                        String str22 = Y1.phone;
                        if (!startsWith) {
                        }
                        String str32 = str22;
                        j = 0;
                        k29Var = new k29(b10.i(k, str32), str32, false, false, true, j2, true);
                    }
                    j4 = 0;
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = t1.O4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : t1.O4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = j4;
                k29Var = new k29(str4, Y1 != null ? nec.r(Y1) : str, false, true, true, j2, true);
            } else {
                j = 0;
                k29Var = new k29(k, Y1 != null ? nec.r(Y1) : str, false, false, false, j2, false);
            }
            k29Var2 = k29Var;
        } else {
            TLRPC.Chat N0 = t1.N0(Long.valueOf(j3));
            String K = de2.K(N0, false);
            if (K != null) {
                k29Var2 = new k29(k.concat(K), K, true, false, false, -j3, de2.w(1, N0));
                j = 0;
            } else {
                j = 0;
                k29Var2 = new k29(k, N0 != null ? N0.title : "", false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        w29 w29Var = new w29(context, this.currentAccount, k29Var2.a, k29Var2.b, k29Var2.c, new e29(this, b2));
        this.d = w29Var;
        this.f.addView(w29Var, dve.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.E);
        this.d.setRevealOpening(true);
        if (this.H) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.I, 680L);
        } else {
            boolean O1 = hm.O1();
            w29 w29Var2 = this.d;
            if (O1) {
                w29Var2.setReveal(1.0f);
                w29Var2.T4 = false;
            } else {
                w29Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        m29 m29Var = this.e;
        if (m29Var != null) {
            m29Var.l();
        }
        int i5 = this.currentAccount;
        w29 w29Var3 = this.d;
        m29 m29Var2 = new m29(i5, w29Var3, k29Var2);
        this.e = m29Var2;
        boolean z2 = k29Var2.d;
        w29Var3.setTimerOnly(z2);
        w29Var3.setTemporaryLink(z2);
        LongSparseArray h = m29.h(i5);
        long j5 = k29Var2.f;
        l29 l29Var = (l29) h.get(j5);
        if (l29Var != null) {
            shareTheme = l29Var.a;
        } else {
            ye7 t12 = ye7.t1(i5);
            if (j5 > j) {
                TLRPC.UserFull Z1 = t12.Z1(j5);
                if (Z1 != null) {
                    shareTheme = Z1.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull O0 = t12.O0(-j5);
                if (O0 != null) {
                    shareTheme = O0.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            }
        }
        if (shareTheme != null) {
            w29Var3.setInstantTheme(true);
            m29Var2.a(shareTheme);
            w29Var3.setInstantTheme(false);
        }
        boolean z3 = k29Var2.g;
        w29Var3.setThemeEditable(z3);
        if (z3) {
            w29Var3.setGiftsOwner(j5);
        }
        if (k29Var2.e) {
            op7.f(i5).b(m29Var2, op7.k0);
            if (z2) {
                ye7 t13 = ye7.t1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = t13.O4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : t13.O4;
                m29Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    m29Var2.m();
                } else {
                    w29Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            m29Var2.r();
            m29Var2.g();
            m29Var2.p();
        } else {
            w29Var3.setFeeStars(j);
            m29Var2.g();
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
        rz4 rz4Var = new rz4(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!rz4Var.n2) {
            rz4Var.n2 = true;
            o1b o1bVar = rz4Var.p2;
            if (o1bVar != null && (o1bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) rz4Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(rz4Var.p2);
                viewGroup.removeView(rz4Var.p2);
                o1b o1bVar2 = new o1b(rz4Var.getContext(), op7.Y3, 2);
                rz4Var.p2 = o1bVar2;
                viewGroup.addView(o1bVar2, indexOfChild, dve.c(-1.0f, -1));
            }
            n86 n86Var = rz4Var.q2;
            if (n86Var != null) {
                String M0 = nd6.M0(2131750215, null);
                b31 b31Var = rz4Var.e2;
                b31Var.setText(M0);
                b31Var.setBreakStrategy(2);
                n86Var.setVisibility(8);
            }
            rz4Var.T1.O(false);
        }
        rz4Var.show();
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
            rectF.set((this.f.getWidth() / 2.0f) - hm.L(20.0f), (this.f.getHeight() / 2.0f) - hm.L(20.0f), (this.f.getWidth() / 2.0f) + hm.L(20.0f), (this.f.getHeight() / 2.0f) + hm.L(20.0f));
        }
        this.d.setScanHidden(true);
        y19 y19Var = new y19(getParentActivity(), rectF, rectF2, new et8((Object) this, (byte) 2));
        this.G = y19Var;
        y19Var.setButtonLabel(nd6.M0(2131746165, null));
        y19 y19Var2 = this.G;
        y19Var2.setOnGallery(new lr8(this, y19Var2, (byte) 29));
        this.f.addView(this.G, dve.c(-1.0f, -1));
    }

    public final void g0(float f, float f2, boolean z) {
        g29 g29Var = this.h;
        if (!z) {
            if (g29Var != null && g29Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            sz3 sz3Var = this.y;
            if (sz3Var == null || sz3Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (g29Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            g29 g29Var2 = new g29(this, getParentActivity(), this.currentAccount, new f29(this));
            this.h = g29Var2;
            g29Var2.setOutlineProvider(new h29(this, (byte) 0));
            this.h.setClipToOutline(true);
            sz3 sz3Var2 = new sz3(getParentActivity(), new dr8(this, (byte) 3));
            this.y = sz3Var2;
            sz3Var2.b = this.h;
            this.d.setOnPicksChanged(new c29(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, dve.e(-1, -1, 48));
            c0();
            this.f.post(new c29(this, (byte) 2));
        }
        c0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, dve.e(-1, -1, 48));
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
        u29 u29Var = this.d.n;
        int i4 = t0 ^ (u29Var != null ? u29Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.J) {
            this.h.setTranslationY(f);
            this.J = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        g29 g29Var3 = this.h;
        w29 w29Var = this.d;
        u29 u29Var2 = w29Var.n;
        int i5 = u29Var2 != null ? u29Var2.b : -16777216;
        if (i5 != w29Var.c2) {
            w29Var.c2 = i5;
            w29Var.d2 = (co2.f(0.13f, -1, w29.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        g29Var3.setHeaderColor(w29Var.d2);
        if (this.h.getVisibility() != 0) {
            g29 g29Var4 = this.h;
            if (g29Var4.K) {
                g29Var4.K = false;
                g29Var4.e();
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
        w29 w29Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (w29Var = this.d) == null || w29Var.getCurrentLink() == null) {
            return;
        }
        byte b = 28;
        if ((Build.VERSION.SDK_INT <= 28 || f21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.F = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.c(new lr8(this, T0, b));
            }
        }
    }

    public final void i0(String str) {
        w29 w29Var;
        if (getParentActivity() == null || (w29Var = this.d) == null || w29Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri B0 = T0 != null ? hm.B0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (B0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", B0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, nd6.M0(2131748892, null)));
        } catch (ActivityNotFoundException e) {
            fd4.g(e, true);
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
        w29 w29Var = this.d;
        int[] iArr2 = this.l0;
        w29Var.getLocationOnScreen(iArr2);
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
        w29 w29Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = w29Var2.A1;
        paint.setColor(w29Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.o0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.o0 = paint2;
        }
        u29 u29Var = this.d.n;
        paint2.setColor(u29Var != null ? u29Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.o0);
    }

    public final void l0() {
        g29 g29Var;
        if (this.r0 || (g29Var = this.h) == null) {
            return;
        }
        r19 tabs = g29Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(hm.L(20.0f));
        float[] fArr = okd.a[0];
        int ceil = (int) Math.ceil(hm.N(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.b0 = Math.max(0, i);
        this.c0 = Math.max(0, i);
        this.d0 = Math.max(0, ceil - 4);
        tabs.a = new va8((Object) this, (Object) tabs, (byte) 18);
        tabs.b = new z19(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.b0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.c0, i2, this.d0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new h29(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int L = hm.L(10.0f);
            int L2 = hm.L(2.0f);
            if (marginLayoutParams.leftMargin != L || marginLayoutParams.rightMargin != L || marginLayoutParams.topMargin != L2) {
                marginLayoutParams.leftMargin = L;
                marginLayoutParams.rightMargin = L;
                marginLayoutParams.topMargin = L2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        n19 grid = this.h.getGrid();
        this.r0 = true;
        grid.g3 = new a29(this, grid, tabs);
        grid.f3 = new a03(this, grid, (byte) 2);
        sz3 sz3Var = this.y;
        if (sz3Var.U != grid) {
            sz3Var.U = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.j(new wp2(sz3Var, (byte) 10));
        }
        int L3 = hm.L(44.0f);
        this.a0 = grid;
        grid.setPadding(grid.getPaddingLeft(), L3, hm.L(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        n0();
        grid.setClipToPadding(false);
        grid.j(new ck1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void m0() {
        if (this.X >= 0) {
            op7.f(this.Z).j(this.X);
        }
        if (this.Y >= 0) {
            op7.e().j(this.Y);
        }
        this.Y = -1;
        this.X = -1;
    }

    public final void n0() {
        w29 w29Var;
        n19 n19Var = this.a0;
        if (n19Var == null || (w29Var = this.d) == null) {
            return;
        }
        int L = hm.L(w29Var.J.isEmpty() ? 12.0f : 73.0f);
        if (n19Var.getPaddingBottom() != L) {
            n19Var.setPadding(n19Var.getPaddingLeft(), n19Var.getPaddingTop(), n19Var.getPaddingRight(), L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        y19 y19Var = this.G;
        if (y19Var != null) {
            if (z) {
                y19Var.e();
            }
            return false;
        }
        w29 w29Var = this.d;
        if (w29Var != null) {
            float f = w29Var.l1;
            if (f > 0.5f || w29Var.g1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        w29Var.m1 = 0.0f;
                    } else if (w29Var.g1 > 0.5f) {
                        w29Var.h1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || hm.O1()) {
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
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new fx7(this, (byte) 26));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new qx((Object) this, z, (Object) runnable, (byte) 9));
        hm.c3(new lr8(this, animatorSet, (byte) 27));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.E = bundle3 != null && bundle3.getBoolean("immediate") && rha.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        m0();
        tk3 tk3Var = this.c;
        if (tk3Var != null) {
            kw7 kw7Var = (kw7) tk3Var.b;
            if (kw7Var.b.remove(tk3Var)) {
                kw7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.I);
        }
        y19 y19Var = this.G;
        if (y19Var != null) {
            y19Var.g();
            this.G = null;
        }
        m29 m29Var = this.e;
        if (m29Var != null) {
            m29Var.l();
            this.e = null;
        }
        w29 w29Var = this.d;
        if (w29Var != null) {
            w29Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        y19 y19Var = this.G;
        if (y19Var != null) {
            y19Var.g();
            y19 y19Var2 = this.G;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(y19Var2);
            }
            if (this.G == y19Var2) {
                this.G = null;
            }
            w29 w29Var = this.d;
            if (w29Var != null) {
                w29Var.setScanHidden(false);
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
        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131746198, null));
        alertDialog$Builder.j(nd6.M0(2131746995, null), new z19(this));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        int i2 = brb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Z();
        if (getParentActivity() != null) {
            hm.h3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.H = true;
            w29 w29Var = this.d;
            if (w29Var != null) {
                w29Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = h19.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && rha.o() == 2) {
            j = Math.max(0L, Math.round(okd.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        c29 c29Var = this.I;
        frameLayout.removeCallbacks(c29Var);
        this.f.postDelayed(c29Var, j + 680);
    }
}
