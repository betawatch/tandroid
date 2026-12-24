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
import org.telegram.tlgen.TLMethod_messages_getShareThemeBackdrops;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class mh9 extends e {
    public boolean H;
    public boolean I;
    public eh9 J;
    public boolean K;
    public final ih9 L;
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
    public up4 c;
    public int c0;
    public bi9 d;
    public sg9 d0;
    public qh9 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public kh9 h;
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
    public final e4a s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public q54 y;

    public mh9(Bundle bundle) {
        super(bundle);
        this.L = new ih9(this, (byte) 0);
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
        this.s0 = new e4a();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void h0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void k0(e eVar) {
        pd1.q0(eVar.getParentActivity(), 1, new re(eVar.getCurrentAccount(), (Object) eVar, (byte) 12));
    }

    public static LinearGradient q0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = xyb.B(f, 2.0f, 3.0f, f * f);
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
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            this.J = null;
        }
        qh9 qh9Var = this.e;
        if (qh9Var != null) {
            qh9Var.l();
            this.e = null;
        }
        super.clearViews();
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            bi9Var.O0();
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
        oh9 oh9Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        oh9 oh9Var2;
        TLRPC.ShareTheme shareTheme;
        int i = this.currentAccount;
        jg9[] jg9VarArr = jg9.f;
        if (jg9VarArr[i] == null) {
            jg9VarArr[i] = new jg9(i);
        }
        jg9 jg9Var = jg9VarArr[i];
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = jg9Var.b;
        hg0.a(tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null);
        TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops2 = jg9Var.b;
        dd9 dd9Var = new dd9(this, jg9Var, tL_shareThemeBackdrops2 != null ? tL_shareThemeBackdrops2.backdrops : null, (byte) 1);
        byte b = 0;
        if (jg9Var.d) {
            dd9Var.run();
        } else {
            jg9Var.e.add(dd9Var);
            if (!jg9Var.c) {
                jg9Var.c = true;
                TLMethod_messages_getShareThemeBackdrops tLMethod_messages_getShareThemeBackdrops = new TLMethod_messages_getShareThemeBackdrops();
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops3 = jg9Var.b;
                tLMethod_messages_getShareThemeBackdrops.hash = tL_shareThemeBackdrops3 != null ? tL_shareThemeBackdrops3.hash : 0;
                ConnectionsManager.getInstance(jg9Var.a).sendRequestTyped(tLMethod_messages_getShareThemeBackdrops, new oc(b), new mz8(jg9Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        va8 va8Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).A1 : null;
        if (va8Var != null && this.c == null) {
            up4 up4Var = new up4((Object) va8Var, (byte) 25);
            va8Var.b.add(up4Var);
            va8Var.a();
            this.c = up4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        pq7 v1 = pq7.v1(i2);
        String k = y50.k(new StringBuilder("https://"), v1.S2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == hwc.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            TLRPC.User a2 = v1.a2(Long.valueOf(j2));
            String p = a2 != null ? uwc.p(a2) : null;
            if (p != null) {
                j = 0;
                oh9Var = new oh9(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (a2 != null && a2.phone != null && (v = j03.r(i2).v(6)) != null) {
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
                        ArrayList v2 = j03.r(i2).v(7);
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
                        startsWith = a2.phone.startsWith("+");
                        String str2 = a2.phone;
                        if (!startsWith) {
                            str2 = y50.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        oh9Var = new oh9(y50.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = a2.phone.startsWith("+");
                    String str22 = a2.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    oh9Var = new oh9(y50.i(k, str32), str32, false, false, true, j2, true);
                }
                TLRPC.TL_exportedContactToken tL_exportedContactToken = v1.V4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken2 = (tL_exportedContactToken == null || ((long) tL_exportedContactToken.expires) <= System.currentTimeMillis() / 1000) ? null : v1.V4;
                String str4 = tL_exportedContactToken2 != null ? tL_exportedContactToken2.url : null;
                j = 0;
                oh9Var = new oh9(str4, a2 != null ? uwc.r(a2) : str, false, true, true, j2, true);
            } else {
                j = 0;
                oh9Var = new oh9(k, a2 != null ? uwc.r(a2) : str, false, false, false, j2, false);
            }
            oh9Var2 = oh9Var;
        } else {
            TLRPC.Chat N0 = v1.N0(Long.valueOf(j3));
            String K = hh2.K(N0, false);
            if (K != null) {
                oh9Var2 = new oh9(k.concat(K), K, true, false, false, -j3, hh2.w(1, N0));
                j = 0;
            } else {
                String str5 = N0 != null ? N0.title : "";
                j = 0;
                oh9Var2 = new oh9(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        bi9 bi9Var = new bi9(context, this.currentAccount, oh9Var2.a, oh9Var2.b, oh9Var2.c, new r39((Object) this, (byte) 3));
        this.d = bi9Var;
        this.f.addView(bi9Var, mgf.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.H);
        this.d.setRevealOpening(true);
        if (this.K) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.L, 680L);
        } else {
            boolean S1 = cn.S1();
            bi9 bi9Var2 = this.d;
            if (S1) {
                bi9Var2.setReveal(1.0f);
                bi9Var2.W4 = false;
            } else {
                bi9Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        qh9 qh9Var = this.e;
        if (qh9Var != null) {
            qh9Var.l();
        }
        int i5 = this.currentAccount;
        bi9 bi9Var3 = this.d;
        qh9 qh9Var2 = new qh9(i5, bi9Var3, oh9Var2);
        this.e = qh9Var2;
        boolean z2 = oh9Var2.d;
        bi9Var3.setTimerOnly(z2);
        bi9Var3.setTemporaryLink(z2);
        LongSparseArray h = qh9.h(i5);
        long j4 = oh9Var2.f;
        ph9 ph9Var = (ph9) h.get(j4);
        if (ph9Var != null) {
            shareTheme = ph9Var.a;
        } else {
            pq7 v12 = pq7.v1(i5);
            if (j4 > j) {
                TLRPC.UserFull b2 = v12.b2(j4);
                if (b2 != null) {
                    shareTheme = b2.share_theme;
                    if (shareTheme == null) {
                        shareTheme = new TLRPC.TL_shareThemeDefault();
                    }
                }
                shareTheme = null;
            } else {
                TLRPC.ChatFull O0 = v12.O0(-j4);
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
            bi9Var3.setInstantTheme(true);
            qh9Var2.a(shareTheme);
            bi9Var3.setInstantTheme(false);
        }
        boolean z3 = oh9Var2.g;
        bi9Var3.setThemeEditable(z3);
        if (z3) {
            bi9Var3.setGiftsOwner(j4);
        }
        if (oh9Var2.e) {
            j38.f(i5).b(qh9Var2, j38.m0);
            if (z2) {
                pq7 v13 = pq7.v1(i5);
                TLRPC.TL_exportedContactToken tL_exportedContactToken3 = v13.V4;
                TLRPC.TL_exportedContactToken tL_exportedContactToken4 = (tL_exportedContactToken3 == null || ((long) tL_exportedContactToken3.expires) <= System.currentTimeMillis() / 1000) ? null : v13.V4;
                qh9Var2.r = tL_exportedContactToken4;
                if (tL_exportedContactToken4 == null) {
                    qh9Var2.m();
                } else {
                    bi9Var3.setLinkExpires(tL_exportedContactToken4.expires);
                }
            }
            qh9Var2.r();
            qh9Var2.g();
            qh9Var2.p();
        } else {
            bi9Var3.setFeeStars(j);
            qh9Var2.g();
        }
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            cn.l3(parentActivity, false);
            cn.r3(window, false);
            if (Build.VERSION.SDK_INT >= 29) {
                if (this.v0 == null) {
                    this.v0 = Boolean.valueOf(window.isNavigationBarContrastEnforced());
                }
                window.setNavigationBarContrastEnforced(false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return -16777216;
    }

    public final void i0(AnimatorSet animatorSet) {
        t0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = j38.f(i).p(null, -1, z);
        this.b0 = j38.e().p(null, -1, z);
        animatorSet.start();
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

    public final void j0() {
        bi9 bi9Var;
        if (this.h == null || (bi9Var = this.d) == null || bi9Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - cn.M(10.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (layoutParams.height == max && layoutParams.leftMargin == r2 && layoutParams.rightMargin == width) {
            return;
        }
        layoutParams.height = max;
        layoutParams.leftMargin = r2;
        layoutParams.rightMargin = width;
        this.h.setLayoutParams(layoutParams);
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        c95 c95Var = new c95(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!c95Var.m2) {
            c95Var.m2 = true;
            iib iibVar = c95Var.p2;
            if (iibVar != null && (iibVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) c95Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(c95Var.p2);
                viewGroup.removeView(c95Var.p2);
                iib iibVar2 = new iib(c95Var.getContext(), j38.Y3, 2);
                c95Var.p2 = iibVar2;
                viewGroup.addView(iibVar2, indexOfChild, mgf.c(-1.0f, -1));
            }
            vj6 vj6Var = c95Var.q2;
            if (vj6Var != null) {
                String M0 = xo6.M0(2131750167, null);
                c51 c51Var = c95Var.d2;
                c51Var.setText(M0);
                c51Var.setBreakStrategy(2);
                vj6Var.setVisibility(8);
            }
            c95Var.S1.O(false);
        }
        c95Var.show();
    }

    public final void m0() {
        if (this.J != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.n7);
        rectF2.set(this.d.k7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - cn.M(20.0f), (this.f.getHeight() / 2.0f) - cn.M(20.0f), (this.f.getWidth() / 2.0f) + cn.M(20.0f), (this.f.getHeight() / 2.0f) + cn.M(20.0f));
        }
        this.d.setScanHidden(true);
        eh9 eh9Var = new eh9(getParentActivity(), rectF, rectF2, new zp8(this, (byte) 8));
        this.J = eh9Var;
        eh9Var.setButtonLabel(xo6.M0(2131746031, null));
        eh9 eh9Var2 = this.J;
        eh9Var2.setOnGallery(new bh9(this, eh9Var2));
        this.f.addView(this.J, mgf.c(-1.0f, -1));
    }

    public final void n0(float f, float f2, boolean z) {
        kh9 kh9Var = this.h;
        if (!z) {
            if (kh9Var != null && kh9Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            q54 q54Var = this.y;
            if (q54Var == null || q54Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (kh9Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            kh9 kh9Var2 = new kh9(this, getParentActivity(), this.currentAccount, new jh9(this));
            this.h = kh9Var2;
            kh9Var2.setOutlineProvider(new lh9(this, (byte) 0));
            this.h.setClipToOutline(true);
            q54 q54Var2 = new q54(getParentActivity(), new dw8(this, (byte) 5));
            this.y = q54Var2;
            q54Var2.b = this.h;
            this.d.setOnPicksChanged(new ih9(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, mgf.e(-1, -1, 48));
            j0();
            this.f.post(new ih9(this, (byte) 2));
        }
        j0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, mgf.e(-1, -1, 48));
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
        zh9 zh9Var = this.d.n;
        int i4 = t0 ^ (zh9Var != null ? zh9Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.M) {
            this.h.setTranslationY(f);
            this.M = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        kh9 kh9Var3 = this.h;
        bi9 bi9Var = this.d;
        zh9 zh9Var2 = bi9Var.n;
        int i5 = zh9Var2 != null ? zh9Var2.b : -16777216;
        if (i5 != bi9Var.f2) {
            bi9Var.f2 = i5;
            bi9Var.g2 = (or2.f(0.13f, -1, bi9.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        kh9Var3.setHeaderColor(bi9Var.g2);
        if (this.h.getVisibility() != 0) {
            kh9 kh9Var4 = this.h;
            if (kh9Var4.N) {
                kh9Var4.N = false;
                kh9Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.u0) {
            return;
        }
        s0();
    }

    public final void o0() {
        bi9 bi9Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (bi9Var = this.d) == null || bi9Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.I = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new bh9(this, T0, (byte) 3));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            if (z) {
                eh9Var.e();
            }
            return false;
        }
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            float f = bi9Var.o1;
            if (f > 0.5f || bi9Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        bi9Var.p1 = 0.0f;
                    } else if (bi9Var.j1 > 0.5f) {
                        bi9Var.k1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || cn.S1()) {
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
        ofFloat.addUpdateListener(new f99(this, (byte) 7));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new qy((Object) this, z, (Object) runnable, (byte) 9));
        cn.g3(new bh9(this, animatorSet, b));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.H = bundle3 != null && bundle3.getBoolean("immediate") && yxa.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t0();
        up4 up4Var = this.c;
        if (up4Var != null) {
            va8 va8Var = (va8) up4Var.b;
            if (va8Var.b.remove(up4Var)) {
                va8Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            this.J = null;
        }
        qh9 qh9Var = this.e;
        if (qh9Var != null) {
            qh9Var.l();
            this.e = null;
        }
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            bi9Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        eh9 eh9Var = this.J;
        if (eh9Var != null) {
            eh9Var.g();
            eh9 eh9Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(eh9Var2);
            }
            if (this.J == eh9Var2) {
                this.J = null;
            }
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.setScanHidden(false);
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
                o0();
            }
            this.I = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            m0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
        alertDialog$Builder.j(xo6.M0(2131746862, null), new fh9(this));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        int i2 = l8c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, l8c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        g0();
        if (getParentActivity() != null) {
            cn.l3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            bi9 bi9Var = this.d;
            if (bi9Var != null) {
                bi9Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = lg9.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && yxa.o() == 2) {
            j = Math.max(0L, Math.round(l5e.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        ih9 ih9Var = this.L;
        frameLayout.removeCallbacks(ih9Var);
        this.f.postDelayed(ih9Var, j + 680);
    }

    public final void p0(String str) {
        bi9 bi9Var;
        if (getParentActivity() == null || (bi9Var = this.d) == null || bi9Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri D0 = T0 != null ? cn.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, xo6.M0(2131748809, null)));
        } catch (ActivityNotFoundException e) {
            tk4.g(e, true);
        }
    }

    public final void r0(Canvas canvas, View view, float f, float f2, float f3) {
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
        bi9 bi9Var = this.d;
        int[] iArr2 = this.o0;
        bi9Var.getLocationOnScreen(iArr2);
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
        bi9 bi9Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = bi9Var2.D1;
        paint.setColor(bi9Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.r0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.r0 = paint2;
        }
        zh9 zh9Var = this.d.n;
        paint2.setColor(zh9Var != null ? zh9Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
    }

    public final void s0() {
        kh9 kh9Var;
        if (this.u0 || (kh9Var = this.h) == null) {
            return;
        }
        wg9 tabs = kh9Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(cn.M(20.0f));
        float[] fArr = l5e.a[0];
        int ceil = (int) Math.ceil(cn.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new ol8((Object) this, (Object) tabs, (byte) 21);
        tabs.b = new fh9(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new lh9(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = cn.M(10.0f);
            int M2 = cn.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        sg9 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new gh9(this, grid, tabs);
        grid.i3 = new s33(this, grid, (byte) 2);
        q54 q54Var = this.y;
        if (q54Var.a0 != grid) {
            q54Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new bt2(q54Var, (byte) 11));
        }
        int M3 = cn.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, cn.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        u0();
        grid.setClipToPadding(false);
        grid.l(new im1(this, tabs, (byte) 9));
        tabs.bringToFront();
    }

    public final void t0() {
        if (this.a0 >= 0) {
            j38.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            j38.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void u0() {
        bi9 bi9Var;
        sg9 sg9Var = this.d0;
        if (sg9Var == null || (bi9Var = this.d) == null) {
            return;
        }
        int M = cn.M(bi9Var.M.isEmpty() ? 12.0f : 73.0f);
        if (sg9Var.getPaddingBottom() != M) {
            sg9Var.setPadding(sg9Var.getPaddingLeft(), sg9Var.getPaddingTop(), sg9Var.getPaddingRight(), M);
        }
    }
}
