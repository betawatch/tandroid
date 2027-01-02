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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class h19 extends e {
    public boolean H;
    public boolean I;
    public a19 J;
    public boolean K;
    public final e19 L;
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
    public kg4 c;
    public int c0;
    public v19 d;
    public o09 d0;
    public l19 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public f19 h;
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
    public final dm9 s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public yy3 y;

    public h19(Bundle bundle) {
        super(bundle);
        this.L = new e19(this, (byte) 0);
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
        this.s0 = new dm9();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void g0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void j0(e eVar) {
        hb1.r0(eVar.getParentActivity(), 1, new pe(eVar.getCurrentAccount(), (Object) eVar, (byte) 16));
    }

    public static LinearGradient r0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float A = dja.A(f, 2.0f, 3.0f, f * f);
            if (!z) {
                A = 1.0f - A;
            }
            iArr[i] = ((int) ((A * 255.0f) + 0.5f)) << 24;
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
        a19 a19Var = this.J;
        if (a19Var != null) {
            a19Var.g();
            this.J = null;
        }
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.l();
            this.e = null;
        }
        super.clearViews();
        v19 v19Var = this.d;
        if (v19Var != null) {
            v19Var.O0();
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

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01af, code lost:
    
        if (r3 != 1) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bf  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        j19 j19Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        j19 j19Var2;
        nvc nvcVar;
        int i = this.currentAccount;
        g09[] g09VarArr = g09.f;
        byte b = 0;
        if (g09VarArr[i] == null) {
            g09VarArr[i] = new g09(i, (byte) 0);
        }
        g09 g09Var = g09VarArr[i];
        qvc qvcVar = (qvc) g09Var.d;
        e41.a(qvcVar != null ? qvcVar.backdrops : null);
        qvc qvcVar2 = (qvc) g09Var.d;
        qv8 qv8Var = new qv8(this, g09Var, qvcVar2 != null ? qvcVar2.backdrops : null, (byte) 3);
        if (g09Var.b) {
            qv8Var.run();
        } else {
            ((ArrayList) g09Var.e).add(qv8Var);
            if (!g09Var.a) {
                g09Var.a = true;
                jce jceVar = new jce();
                qvc qvcVar3 = (qvc) g09Var.d;
                jceVar.hash = qvcVar3 != null ? qvcVar3.hash : 0;
                ConnectionsManager.getInstance(g09Var.c).sendRequestTyped(jceVar, new mc(b), new uk8(g09Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        rx7 rx7Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).z1 : null;
        if (rx7Var != null && this.c == null) {
            kg4 kg4Var = new kg4(rx7Var);
            rx7Var.b.add(kg4Var);
            rx7Var.a();
            this.c = kg4Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        rd7 w1 = rd7.w1(i2);
        String k = b50.k(new StringBuilder("https://"), w1.S2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == yhf.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            w8d b2 = w1.b2(Long.valueOf(j2));
            String p = b2 != null ? hif.p(b2) : null;
            if (p != null) {
                j = 0;
                j19Var = new j19(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (b2 != null && b2.phone != null && (v = wu2.r(i2).v(6)) != null) {
                    int size = v.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = v.get(i3);
                        i3++;
                        hpc hpcVar = (hpc) obj;
                        if (!(hpcVar instanceof ipc)) {
                            if (hpcVar instanceof ppc) {
                                break;
                            }
                            if (hpcVar instanceof mpc) {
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
                        ArrayList v2 = wu2.r(i2).v(7);
                        if (v2 != null && !v2.isEmpty()) {
                            int size2 = v2.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj2 = v2.get(i4);
                                i4++;
                                hpc hpcVar2 = (hpc) obj2;
                                if (!(hpcVar2 instanceof ipc)) {
                                    if ((hpcVar2 instanceof ppc) || (hpcVar2 instanceof mpc)) {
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
                            str2 = b50.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        j19Var = new j19(b50.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = b2.phone.startsWith("+");
                    String str22 = b2.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    j19Var = new j19(b50.i(k, str32), str32, false, false, true, j2, true);
                }
                ivb ivbVar = w1.V4;
                ivb ivbVar2 = (ivbVar == null || ((long) ivbVar.expires) <= System.currentTimeMillis() / 1000) ? null : w1.V4;
                String str4 = ivbVar2 != null ? ivbVar2.url : null;
                j = 0;
                j19Var = new j19(str4, b2 != null ? hif.r(b2) : str, false, true, true, j2, true);
            } else {
                j = 0;
                j19Var = new j19(k, b2 != null ? hif.r(b2) : str, false, false, false, j2, false);
            }
            j19Var2 = j19Var;
        } else {
            jlb O0 = w1.O0(Long.valueOf(j3));
            String K = lc2.K(false, O0);
            if (K != null) {
                j19Var2 = new j19(k.concat(K), K, true, false, false, -j3, lc2.w(1, O0));
                j = 0;
            } else {
                String str5 = O0 != null ? O0.title : "";
                j = 0;
                j19Var2 = new j19(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        v19 v19Var = new v19(context, this.currentAccount, j19Var2.a, j19Var2.b, j19Var2.c, new dk8(this, (byte) 4));
        this.d = v19Var;
        this.f.addView(v19Var, f2i.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.H);
        this.d.setRevealOpening(true);
        if (this.K) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.L, 680L);
        } else {
            boolean S1 = pm.S1();
            v19 v19Var2 = this.d;
            if (S1) {
                v19Var2.setReveal(1.0f);
                v19Var2.b5 = false;
            } else {
                v19Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.l();
        }
        int i5 = this.currentAccount;
        v19 v19Var3 = this.d;
        l19 l19Var2 = new l19(i5, v19Var3, j19Var2);
        this.e = l19Var2;
        boolean z2 = j19Var2.d;
        v19Var3.setTimerOnly(z2);
        v19Var3.setTemporaryLink(z2);
        LongSparseArray h = l19.h(i5);
        long j4 = j19Var2.f;
        k19 k19Var = (k19) h.get(j4);
        if (k19Var != null) {
            nvcVar = k19Var.a;
        } else {
            rd7 w12 = rd7.w1(i5);
            if (j4 > j) {
                x8d c2 = w12.c2(j4);
                if (c2 != null) {
                    nvcVar = c2.share_theme;
                    if (nvcVar == null) {
                        nvcVar = new tvc();
                    }
                }
                nvcVar = null;
            } else {
                nlb P0 = w12.P0(-j4);
                if (P0 != null) {
                    nvcVar = P0.share_theme;
                    if (nvcVar == null) {
                        nvcVar = new tvc();
                    }
                }
                nvcVar = null;
            }
        }
        if (nvcVar != null) {
            v19Var3.setInstantTheme(true);
            l19Var2.a(nvcVar);
            v19Var3.setInstantTheme(false);
        }
        boolean z3 = j19Var2.g;
        v19Var3.setThemeEditable(z3);
        if (z3) {
            v19Var3.setGiftsOwner(j4);
        }
        if (j19Var2.e) {
            jq7.f(i5).b(l19Var2, jq7.m0);
            if (z2) {
                rd7 w13 = rd7.w1(i5);
                ivb ivbVar3 = w13.V4;
                ivb ivbVar4 = (ivbVar3 == null || ((long) ivbVar3.expires) <= System.currentTimeMillis() / 1000) ? null : w13.V4;
                l19Var2.r = ivbVar4;
                if (ivbVar4 == null) {
                    l19Var2.m();
                } else {
                    v19Var3.setLinkExpires(ivbVar4.expires);
                }
            }
            l19Var2.r();
            l19Var2.g();
            l19Var2.p();
        } else {
            v19Var3.setFeeStars(j);
            l19Var2.g();
        }
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            pm.m3(parentActivity, false);
            pm.s3(window, false);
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

    public final void h0(AnimatorSet animatorSet) {
        u0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = jq7.f(i).p(null, -1, z);
        this.b0 = jq7.e().p(null, -1, z);
        animatorSet.start();
    }

    public final void i0() {
        v19 v19Var;
        if (this.h == null || (v19Var = this.d) == null || v19Var.getWidth() == 0) {
            return;
        }
        int max = Math.max(1, (int) (this.d.a1() - ((int) this.d.H0())));
        this.d.getClass();
        int width = (int) (this.f.getWidth() - (this.d.getWidth() - pm.M(10.0f)));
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

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        h05 h05Var = new h05(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!h05Var.m2) {
            h05Var.m2 = true;
            uwa uwaVar = h05Var.p2;
            if (uwaVar != null && (uwaVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) h05Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(h05Var.p2);
                viewGroup.removeView(h05Var.p2);
                uwa uwaVar2 = new uwa(h05Var.getContext(), jq7.Y3, 2);
                h05Var.p2 = uwaVar2;
                viewGroup.addView(uwaVar2, indexOfChild, f2i.c(-1.0f, -1));
            }
            x76 x76Var = h05Var.q2;
            if (x76Var != null) {
                String M0 = md6.M0(2131750166, null);
                kk kkVar = h05Var.d2;
                kkVar.setText(M0);
                kkVar.setBreakStrategy(2);
                x76Var.setVisibility(8);
            }
            h05Var.S1.O(false);
        }
        h05Var.show();
    }

    public final void l0() {
        if (this.J != null || this.d == null || this.f == null || getParentActivity() == null) {
            return;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        rectF.set(this.d.s7);
        rectF2.set(this.d.p7);
        if (rectF.isEmpty()) {
            rectF.set((this.f.getWidth() / 2.0f) - pm.M(20.0f), (this.f.getHeight() / 2.0f) - pm.M(20.0f), (this.f.getWidth() / 2.0f) + pm.M(20.0f), (this.f.getHeight() / 2.0f) + pm.M(20.0f));
        }
        this.d.setScanHidden(true);
        a19 a19Var = new a19(getParentActivity(), rectF, rectF2, new vm7(this, (byte) 10));
        this.J = a19Var;
        a19Var.setButtonLabel(md6.M0(2131746001, null));
        a19 a19Var2 = this.J;
        a19Var2.setOnGallery(new u09(this, a19Var2, (byte) 6));
        this.f.addView(this.J, f2i.c(-1.0f, -1));
    }

    public final void m0(float f, float f2, boolean z) {
        f19 f19Var = this.h;
        if (!z) {
            if (f19Var != null && f19Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            yy3 yy3Var = this.y;
            if (yy3Var == null || yy3Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (f19Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            f19 f19Var2 = new f19(this, getParentActivity(), this.currentAccount, new mq6((Object) this, (byte) 14));
            this.h = f19Var2;
            f19Var2.setOutlineProvider(new g19(this, (byte) 0));
            this.h.setClipToOutline(true);
            yy3 yy3Var2 = new yy3(getParentActivity(), new i88(this, (byte) 11));
            this.y = yy3Var2;
            yy3Var2.b = this.h;
            this.d.setOnPicksChanged(new e19(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, f2i.e(-1, -1, 48));
            i0();
            this.f.post(new e19(this, (byte) 2));
        }
        i0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, f2i.e(-1, -1, 48));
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
        t19 t19Var = this.d.n;
        int i4 = t0 ^ (t19Var != null ? t19Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.M) {
            this.h.setTranslationY(f);
            this.M = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        f19 f19Var3 = this.h;
        v19 v19Var = this.d;
        t19 t19Var2 = v19Var.n;
        int i5 = t19Var2 != null ? t19Var2.b : -16777216;
        if (i5 != v19Var.f2) {
            v19Var.f2 = i5;
            v19Var.g2 = (im2.f(0.13f, -1, v19.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        f19Var3.setHeaderColor(v19Var.g2);
        if (this.h.getVisibility() != 0) {
            f19 f19Var4 = this.h;
            if (f19Var4.N) {
                f19Var4.N = false;
                f19Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.u0) {
            return;
        }
        t0();
    }

    public final void n0() {
        v19 v19Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (v19Var = this.d) == null || v19Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || i21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.I = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new u09(this, T0, (byte) 5));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a19 a19Var = this.J;
        if (a19Var != null) {
            if (z) {
                a19Var.e();
            }
            return false;
        }
        v19 v19Var = this.d;
        if (v19Var != null) {
            float f = v19Var.o1;
            if (f > 0.5f || v19Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        v19Var.p1 = 0.0f;
                    } else if (v19Var.j1 > 0.5f) {
                        v19Var.k1 = 0.0f;
                    }
                }
                return false;
            }
        }
        return super.onBackPressed(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (this.d == null || pm.S1()) {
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
        ofFloat.addUpdateListener(new ds8(this, (byte) 8));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ux((Object) this, z, (Object) runnable, (byte) 9));
        pm.h3(new u09(this, animatorSet, (byte) 4));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.H = bundle3 != null && bundle3.getBoolean("immediate") && yda.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        u0();
        kg4 kg4Var = this.c;
        if (kg4Var != null) {
            rx7 rx7Var = (rx7) kg4Var.a;
            if (rx7Var.b.remove(kg4Var)) {
                rx7Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        a19 a19Var = this.J;
        if (a19Var != null) {
            a19Var.g();
            this.J = null;
        }
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.l();
            this.e = null;
        }
        v19 v19Var = this.d;
        if (v19Var != null) {
            v19Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        a19 a19Var = this.J;
        if (a19Var != null) {
            a19Var.g();
            a19 a19Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(a19Var2);
            }
            if (this.J == a19Var2) {
                this.J = null;
            }
            v19 v19Var = this.d;
            if (v19Var != null) {
                v19Var.setScanHidden(false);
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
                n0();
            }
            this.I = false;
            return;
        }
        if (getParentActivity() == null || i != 34) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            l0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746034, null));
        alertDialog$Builder.j(md6.M0(2131746832, null), new b19(this));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        int i2 = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        e0();
        if (getParentActivity() != null) {
            pm.m3(getParentActivity(), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            this.K = true;
            v19 v19Var = this.d;
            if (v19Var != null) {
                v19Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = i09.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && yda.o() == 2) {
            j = Math.max(0L, Math.round(hqg.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        e19 e19Var = this.L;
        frameLayout.removeCallbacks(e19Var);
        this.f.postDelayed(e19Var, j + 680);
    }

    public final void p0(String str) {
        v19 v19Var;
        if (getParentActivity() == null || (v19Var = this.d) == null || v19Var.getCurrentLink() == null) {
            return;
        }
        Bitmap T0 = this.d.T0();
        Uri D0 = T0 != null ? pm.D0(T0, "qr_tmp.jpg", Bitmap.CompressFormat.JPEG) : null;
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
            getParentActivity().startActivity(Intent.createChooser(intent, md6.M0(2131748812, null)));
        } catch (ActivityNotFoundException e) {
            xc4.g(e, true);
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
        v19 v19Var = this.d;
        int[] iArr2 = this.o0;
        v19Var.getLocationOnScreen(iArr2);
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
        v19 v19Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = v19Var2.D1;
        paint.setColor(v19Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.r0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.r0 = paint2;
        }
        t19 t19Var = this.d.n;
        paint2.setColor(t19Var != null ? t19Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
    }

    public final void t0() {
        f19 f19Var;
        if (this.u0 || (f19Var = this.h) == null) {
            return;
        }
        s09 tabs = f19Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(pm.M(20.0f));
        float[] fArr = hqg.a[0];
        int ceil = (int) Math.ceil(pm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new n78((Object) this, (Object) tabs, (byte) 22);
        tabs.b = new b19(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new g19(this, (byte) 1));
        tabs.setClipToOutline(true);
        if (tabs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tabs.getLayoutParams();
            int M = pm.M(10.0f);
            int M2 = pm.M(2.0f);
            if (marginLayoutParams.leftMargin != M || marginLayoutParams.rightMargin != M || marginLayoutParams.topMargin != M2) {
                marginLayoutParams.leftMargin = M;
                marginLayoutParams.rightMargin = M;
                marginLayoutParams.topMargin = M2;
                tabs.setLayoutParams(marginLayoutParams);
            }
        }
        o09 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new c19(this, grid, tabs);
        grid.i3 = new cy2(this, grid, (byte) 2);
        yy3 yy3Var = this.y;
        if (yy3Var.a0 != grid) {
            yy3Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new un2(yy3Var, (byte) 11));
        }
        int M3 = pm.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, pm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        v0();
        grid.setClipToPadding(false);
        grid.l(new tj1(this, tabs, (byte) 10));
        tabs.bringToFront();
    }

    public final void u0() {
        if (this.a0 >= 0) {
            jq7.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            jq7.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void v0() {
        v19 v19Var;
        o09 o09Var = this.d0;
        if (o09Var == null || (v19Var = this.d) == null) {
            return;
        }
        int M = pm.M(v19Var.M.isEmpty() ? 12.0f : 73.0f);
        if (o09Var.getPaddingBottom() != M) {
            o09Var.setPadding(o09Var.getPaddingLeft(), o09Var.getPaddingTop(), o09Var.getPaddingRight(), M);
        }
    }
}
