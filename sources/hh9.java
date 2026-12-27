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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class hh9 extends e {
    public boolean H;
    public boolean I;
    public zg9 J;
    public boolean K;
    public final dh9 L;
    public int M;
    public final Paint N;
    public float O;
    public final int[] P;
    public final int[] Q;
    public LinearGradient R;
    public final Paint S;
    public final Matrix T;
    public final Paint U;
    public final RectF V;
    public final float[] W;
    public final int[] X;
    public final int[] Y;
    public LinearGradient Z;
    public long a;
    public int a0;
    public long b;
    public int b0;
    public zo4 c;
    public int c0;
    public vh9 d;
    public ng9 d0;
    public lh9 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public fh9 h;
    public float h0;
    public boolean i0;
    public LinearGradient j0;
    public final Paint k0;
    public final RectF l0;
    public final int[] m0;
    public float n;
    public final int[] n0;
    public final int[] o0;
    private final Path p0;
    public final RectF q0;
    public float r;
    public Paint r0;
    public float s;
    public final x3a s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public k54 y;

    public hh9(Bundle bundle) {
        super(bundle);
        this.L = new dh9(this, (byte) 0);
        this.N = new Paint();
        this.O = Float.NaN;
        this.P = new int[2];
        this.Q = new int[2];
        this.S = new Paint();
        this.T = new Matrix();
        this.U = new Paint(1);
        this.V = new RectF();
        this.W = new float[2];
        this.X = new int[2];
        this.Y = new int[2];
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.k0 = new Paint();
        this.l0 = new RectF();
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = new int[2];
        this.p0 = new Path();
        this.q0 = new RectF();
        this.s0 = new x3a();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void i0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void l0(e eVar) {
        jd1.r0(eVar.getParentActivity(), 1, new re(eVar.getCurrentAccount(), (Object) eVar, (byte) 12));
    }

    public static LinearGradient r0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = ayb.B(f, 2.0f, 3.0f, f * f);
            if (!z) {
                B = 1.0f - B;
            }
            iArr[i] = ((int) ((B * 255.0f) + 0.5f)) << 24;
            fArr[i] = f;
        }
        return new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            this.J = null;
        }
        lh9 lh9Var = this.e;
        if (lh9Var != null) {
            lh9Var.l();
            this.e = null;
        }
        super.clearViews();
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            vh9Var.O0();
            this.d = null;
        }
        this.f = null;
        this.h = null;
        this.y = null;
        this.d0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01a8, code lost:
    
        if (r3 != 1) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        jh9 jh9Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        jh9 jh9Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        eg9[] eg9VarArr = eg9.f;
        if (eg9VarArr[i] == null) {
            eg9VarArr[i] = new eg9(i);
        }
        eg9 eg9Var = eg9VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = eg9Var.b;
        y51.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = eg9Var.b;
        zc9 zc9Var = new zc9(this, eg9Var, tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null, (byte) 1);
        byte b = 0;
        if (eg9Var.d) {
            zc9Var.run();
        } else {
            eg9Var.e.add(zc9Var);
            if (!eg9Var.c) {
                eg9Var.c = true;
                h8d h8dVar = new h8d();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = eg9Var.b;
                h8dVar.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(eg9Var.a).sendRequestTyped(h8dVar, new oc(b), new hz8(eg9Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        ra8 ra8Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).z1 : null;
        if (ra8Var != null && this.c == null) {
            zo4 zo4Var = new zo4((Object) ra8Var, (byte) 23);
            ra8Var.b.add(zo4Var);
            ra8Var.a();
            this.c = zo4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        kq7 w1 = kq7.w1(i2);
        String k = w50.k(new StringBuilder("https://"), w1.S2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == mfe.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User b2 = w1.b2(Long.valueOf(j2));
            String p = b2 != null ? zfe.p(b2) : null;
            if (p != null) {
                j = 0;
                jh9Var = new jh9(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (b2 != null && b2.phone != null && (v = b03.r(i2).v(6)) != null) {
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
                        ArrayList v2 = b03.r(i2).v(7);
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
                        startsWith = b2.phone.startsWith("+");
                        String str2 = b2.phone;
                        if (!startsWith) {
                            str2 = w50.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        jh9Var = new jh9(w50.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = b2.phone.startsWith("+");
                    String str22 = b2.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    jh9Var = new jh9(w50.i(k, str32), str32, false, false, true, j2, true);
                }
                a3c a3cVar = w1.V4;
                a3c a3cVar2 = (a3cVar == null || ((long) a3cVar.expires) <= System.currentTimeMillis() / 1000) ? null : w1.V4;
                String str4 = a3cVar2 != null ? a3cVar2.url : null;
                j = 0;
                jh9Var = new jh9(str4, b2 != null ? zfe.r(b2) : str, false, true, true, j2, true);
            } else {
                j = 0;
                jh9Var = new jh9(k, b2 != null ? zfe.r(b2) : str, false, false, false, j2, false);
            }
            jh9Var2 = jh9Var;
        } else {
            TLRPC.Chat O0 = w1.O0(Long.valueOf(j3));
            String K = yg2.K(O0, false);
            if (K != null) {
                jh9Var2 = new jh9(k.concat(K), K, true, false, false, -j3, yg2.w(1, O0));
                j = 0;
            } else {
                String str5 = O0 != null ? O0.title : "";
                j = 0;
                jh9Var2 = new jh9(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        vh9 vh9Var = new vh9(context, this.currentAccount, jh9Var2.a, jh9Var2.b, jh9Var2.c, new zl8(this, (byte) 9));
        this.d = vh9Var;
        this.f.addView(vh9Var, tzg.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.H);
        this.d.setRevealOpening(true);
        if (this.K) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.L, 680L);
        } else {
            boolean S1 = an.S1();
            vh9 vh9Var2 = this.d;
            if (S1) {
                vh9Var2.setReveal(1.0f);
                vh9Var2.W4 = false;
            } else {
                vh9Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        lh9 lh9Var = this.e;
        if (lh9Var != null) {
            lh9Var.l();
        }
        int i5 = this.currentAccount;
        vh9 vh9Var3 = this.d;
        lh9 lh9Var2 = new lh9(i5, vh9Var3, jh9Var2);
        this.e = lh9Var2;
        boolean z2 = jh9Var2.d;
        vh9Var3.setTimerOnly(z2);
        vh9Var3.setTemporaryLink(z2);
        LongSparseArray h = lh9.h(i5);
        long j4 = jh9Var2.f;
        kh9 kh9Var = (kh9) h.get(j4);
        if (kh9Var != null) {
            shareTheme = kh9Var.a;
        } else {
            kq7 w12 = kq7.w1(i5);
            if (j4 > j) {
                TLRPC.UserFull c2 = w12.c2(j4);
                if (c2 != null) {
                    shareTheme = c2.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull P0 = w12.P0(-j4);
                if (P0 != null) {
                    shareTheme = P0.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            }
        }
        if (shareTheme != null) {
            vh9Var3.setInstantTheme(true);
            lh9Var2.a(shareTheme);
            vh9Var3.setInstantTheme(false);
        }
        boolean z3 = jh9Var2.g;
        vh9Var3.setThemeEditable(z3);
        if (z3) {
            vh9Var3.setGiftsOwner(j4);
        }
        if (jh9Var2.e) {
            e38.f(i5).b(lh9Var2, e38.m0);
            if (z2) {
                kq7 w13 = kq7.w1(i5);
                a3c a3cVar3 = w13.V4;
                a3c a3cVar4 = (a3cVar3 == null || ((long) a3cVar3.expires) <= System.currentTimeMillis() / 1000) ? null : w13.V4;
                lh9Var2.r = a3cVar4;
                if (a3cVar4 == null) {
                    lh9Var2.m();
                } else {
                    vh9Var3.setLinkExpires(a3cVar4.expires);
                }
            }
            lh9Var2.r();
            lh9Var2.g();
            lh9Var2.p();
        } else {
            vh9Var3.setFeeStars(j);
            lh9Var2.g();
        }
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void h0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            an.m3(parentActivity, false);
            an.s3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.v0 == null) {
                    this.v0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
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

    public final void j0(AnimatorSet animatorSet) {
        u0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = e38.f(i).p(null, -1, z);
        this.b0 = e38.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void k0() {
        vh9 vh9Var;
        if (this.h == null || (vh9Var = this.d) == null || vh9Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - an.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    public final void m0() {
        if (getParentActivity() == null) {
            return;
        }
        x85 x85Var = new x85(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!x85Var.m2) {
            x85Var.m2 = true;
            cib cibVar = x85Var.p2;
            if (cibVar != null && (cibVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) x85Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(x85Var.p2);
                viewGroup.removeView(x85Var.p2);
                cib cibVar2 = new cib(x85Var.getContext(), e38.Y3, 2);
                x85Var.p2 = cibVar2;
                viewGroup.addView(cibVar2, indexOfChild, tzg.c(-1.0f, -1));
            }
            pj6 pj6Var = x85Var.q2;
            if (pj6Var != null) {
                String M0 = qo6.M0(2131750166, null);
                w41 w41Var = x85Var.d2;
                w41Var.setText(M0);
                w41Var.setBreakStrategy(2);
                pj6Var.setVisibility(8);
            }
            x85Var.S1.O(false);
        }
        x85Var.show();
    }

    public final void n0() {
        if (this.J != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.n7);
        rectF2.set(this.d.k7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - an.M(20.0f), (this.f.getHeight() / 2.0f) - an.M(20.0f), (this.f.getWidth() / 2.0f) + an.M(20.0f), (this.f.getHeight() / 2.0f) + an.M(20.0f));
        }
        this.d.setScanHidden(true);
        zg9 zg9Var = new zg9(getParentActivity(), rectF, rectF2, new qs8((Object) this, (byte) 5));
        this.J = zg9Var;
        zg9Var.setButtonLabel(qo6.M0(2131746034, null));
        zg9 zg9Var2 = this.J;
        zg9Var2.setOnGallery(new wg9(this, zg9Var2));
        this.f.addView(this.J, tzg.c(-1.0f, -1));
    }

    public final void o0(float f, float f2, boolean z) {
        fh9 fh9Var = this.h;
        if (!z) {
            if (fh9Var != null && fh9Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            k54 k54Var = this.y;
            if (k54Var == null || k54Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (fh9Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            fh9 fh9Var2 = new fh9(this, getParentActivity(), this.currentAccount, new eh9(this));
            this.h = fh9Var2;
            fh9Var2.setOutlineProvider(new gh9(this, (byte) 0));
            this.h.setClipToOutline(true);
            byte b = 2;
            k54 k54Var2 = new k54(getParentActivity(), new c89(this, b));
            this.y = k54Var2;
            k54Var2.b = this.h;
            this.d.setOnPicksChanged(new dh9(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, tzg.e(-1, -1, 48));
            k0();
            this.f.post(new dh9(this, b));
        }
        k0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, tzg.e(-1, -1, 48));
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
        th9 th9Var = this.d.n;
        int i4 = t0 ^ (th9Var != null ? th9Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.M) {
            this.h.setTranslationY(f);
            this.M = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        fh9 fh9Var3 = this.h;
        vh9 vh9Var = this.d;
        th9 th9Var2 = vh9Var.n;
        int i5 = th9Var2 != null ? th9Var2.b : -16777216;
        if (i5 != vh9Var.f2) {
            vh9Var.f2 = i5;
            vh9Var.g2 = (gr2.f(0.13f, -1, vh9.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        fh9Var3.setHeaderColor(vh9Var.g2);
        if (this.h.getVisibility() != 0) {
            fh9 fh9Var4 = this.h;
            if (fh9Var4.N) {
                fh9Var4.N = false;
                fh9Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.u0) {
            return;
        }
        t0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            if (z) {
                zg9Var.e();
            }
            return false;
        }
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            float f = vh9Var.o1;
            if (f > 0.5f || vh9Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        vh9Var.p1 = 0.0f;
                    } else if (vh9Var.j1 > 0.5f) {
                        vh9Var.k1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || an.S1()) {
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
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new d79(this, (byte) 8));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new oy((Object) this, z, (Object) runnable, (byte) 9));
        an.h3(new wg9(this, animatorSet, b));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.H = bundle3 != null && bundle3.getBoolean("immediate") && pxa.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        u0();
        zo4 zo4Var = this.c;
        if (zo4Var != null) {
            ra8 ra8Var = (ra8) zo4Var.b;
            if (ra8Var.b.remove(zo4Var)) {
                ra8Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            this.J = null;
        }
        lh9 lh9Var = this.e;
        if (lh9Var != null) {
            lh9Var.l();
            this.e = null;
        }
        vh9 vh9Var = this.d;
        if (vh9Var != null) {
            vh9Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zg9 zg9Var = this.J;
        if (zg9Var != null) {
            zg9Var.g();
            zg9 zg9Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(zg9Var2);
            }
            if (this.J == zg9Var2) {
                this.J = null;
            }
            vh9 vh9Var = this.d;
            if (vh9Var != null) {
                vh9Var.setScanHidden(false);
            }
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || Build.VERSION.SDK_INT < 29 || this.v0 == null) {
            return;
        }
        parentActivity.getWindow().setNavigationBarContrastEnforced(this.v0.booleanValue());
        this.v0 = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 4) {
            boolean z = iArr.length > 0 && iArr[0] == 0;
            if (this.I && z) {
                this.I = false;
                p0();
            }
            this.I = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            n0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
        alertDialog$Builder.j(qo6.M0(2131746865, null), new ah9(this));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        int i2 = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        h0();
        if (getParentActivity() != null) {
            an.m3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            vh9 vh9Var = this.d;
            if (vh9Var != null) {
                vh9Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = gg9.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && pxa.o() == 2) {
            j = Math.max(0L, Math.round(wof.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        dh9 dh9Var = this.L;
        frameLayout.removeCallbacks(dh9Var);
        this.f.postDelayed(dh9Var, j + 680);
    }

    public final void p0() {
        vh9 vh9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (vh9Var = this.d) == null || vh9Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || a41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.I = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new wg9(this, T0, (byte) 3));
            }
        }
    }

    public final void q0(String str) {
        vh9 vh9Var;
        if (getParentActivity() == null || (vh9Var = this.d) == null || vh9Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri D0 = T0 != null ? an.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (D0 != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", D0);
            intent.addFlags(1);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        try {
            getParentActivity().startActivity(Intent.createChooser(intent, qo6.M0(2131748812, null)));
        } catch (ActivityNotFoundException e) {
            mk4.g(e, true);
        }
    }

    public final void s0(Canvas canvas, View view, float f, float f2, float f3) {
        if (this.d0 == null || this.d == null) {
            return;
        }
        float f4 = this.e0;
        RectF rectF = this.l0;
        rectF.set(f + f4, this.f0 + 0.0f, f2 - f4, f3 - this.g0);
        canvas.save();
        this.p0.rewind();
        this.p0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.p0);
        int[] iArr = this.m0;
        view.getLocationOnScreen(iArr);
        vh9 vh9Var = this.d;
        int[] iArr2 = this.o0;
        vh9Var.getLocationOnScreen(iArr2);
        float max = Math.max(0.01f, view.getScaleX());
        canvas.translate(f, 0.0f);
        float f5 = 1.0f / max;
        canvas.scale(f5, f5);
        float f6 = (rectF.left - f) * max;
        float f7 = (rectF.top - 0.0f) * max;
        float f8 = (rectF.right - f) * max;
        float f9 = (rectF.bottom - 0.0f) * max;
        RectF rectF2 = this.q0;
        rectF2.set(f6, f7, f8, f9);
        vh9 vh9Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = vh9Var2.D1;
        paint.setColor(vh9Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.r0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.r0 = paint2;
        }
        th9 th9Var = this.d.n;
        paint2.setColor(th9Var != null ? th9Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
    }

    public final void t0() {
        fh9 fh9Var;
        if (this.u0 || (fh9Var = this.h) == null) {
            return;
        }
        rg9 tabs = fh9Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(an.M(20.0f));
        float[] fArr = wof.a[0];
        int ceil = (int) Math.ceil(an.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new il8((Object) this, (Object) tabs, (byte) 22);
        tabs.b = new ah9(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new gh9(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = an.M(10.0f);
            int M2 = an.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        ng9 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new bh9(this, grid, tabs);
        grid.i3 = new k33(this, grid, (byte) 2);
        k54 k54Var = this.y;
        if (k54Var.a0 != grid) {
            k54Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new ts2(k54Var, (byte) 11));
        }
        int M3 = an.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, an.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        v0();
        grid.setClipToPadding(false);
        grid.l(new cm1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void u0() {
        if (this.a0 >= 0) {
            e38.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            e38.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void v0() {
        vh9 vh9Var;
        ng9 ng9Var = this.d0;
        if (ng9Var == null || (vh9Var = this.d) == null) {
            return;
        }
        int M = an.M(vh9Var.M.isEmpty() ? 12.0f : 73.0f);
        if (ng9Var.getPaddingBottom() != M) {
            ng9Var.setPadding(ng9Var.getPaddingLeft(), ng9Var.getPaddingTop(), ng9Var.getPaddingRight(), M);
        }
    }
}
