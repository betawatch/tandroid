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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t49 extends e {
    public boolean H;
    public boolean I;
    public l49 J;
    public boolean K;
    public final p49 L;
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
    public fx6 c;
    public int c0;
    public h59 d;
    public y39 d0;
    public x49 e;
    public int e0;
    public FrameLayout f;
    public int f0;
    public int g0;
    public r49 h;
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
    public final kq9 s0;
    public final RectF t0;
    public boolean u0;
    public Boolean v0;
    public float w;
    public float x;
    public n04 y;

    public t49(Bundle bundle) {
        super(bundle);
        this.L = new p49(this, (byte) 0);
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
        this.s0 = new kq9();
        this.t0 = new RectF();
        this.hasOwnBackground = true;
    }

    public static void f0(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f0(viewGroup.getChildAt(i));
            }
        }
    }

    public static void k0(e eVar) {
        nb1.q0(eVar.getParentActivity(), 1, new pe(eVar.getCurrentAccount(), (Object) eVar, (byte) 14));
    }

    public static LinearGradient q0(boolean z) {
        int[] iArr = new int[9];
        float[] fArr = new float[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            float B = loa.B(f, 2.0f, 3.0f, f * f);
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
        l49 l49Var = this.J;
        if (l49Var != null) {
            l49Var.g();
            this.J = null;
        }
        x49 x49Var = this.e;
        if (x49Var != null) {
            x49Var.l();
            this.e = null;
        }
        super.clearViews();
        h59 h59Var = this.d;
        if (h59Var != null) {
            h59Var.O0();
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

    /* JADX WARN: Code restructure failed: missing block: B:138:0x01b0, code lost:
    
        if (r3 != 1) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        boolean z;
        v49 v49Var;
        long j;
        ArrayList v;
        char c;
        boolean startsWith;
        v49 v49Var2;
        qvc qvcVar;
        int i = this.currentAccount;
        p39[] p39VarArr = p39.f;
        byte b = 0;
        if (p39VarArr[i] == null) {
            p39VarArr[i] = new p39(i, (byte) 0);
        }
        p39 p39Var = p39VarArr[i];
        tvc tvcVar = (tvc) p39Var.d;
        k41.a(tvcVar != null ? tvcVar.backdrops : null);
        tvc tvcVar2 = (tvc) p39Var.d;
        yy8 yy8Var = new yy8(this, p39Var, tvcVar2 != null ? tvcVar2.backdrops : null, (byte) 3);
        if (p39Var.b) {
            yy8Var.run();
        } else {
            ((ArrayList) p39Var.e).add(yy8Var);
            if (!p39Var.a) {
                p39Var.a = true;
                dce dceVar = new dce();
                tvc tvcVar3 = (tvc) p39Var.d;
                dceVar.hash = tvcVar3 != null ? tvcVar3.hash : 0;
                ConnectionsManager.getInstance(p39Var.c).sendRequestTyped(dceVar, new mc(b), new un8(p39Var, (byte) 8));
            }
        }
        Activity parentActivity = getParentActivity();
        h08 h08Var = parentActivity instanceof LaunchActivity ? ((LaunchActivity) parentActivity).z1 : null;
        if (h08Var != null && this.c == null) {
            fx6 fx6Var = new fx6((Object) h08Var, (byte) 5);
            h08Var.b.add(fx6Var);
            h08Var.a();
            this.c = fx6Var;
        }
        int i2 = this.currentAccount;
        long j2 = this.a;
        long j3 = this.b;
        gg7 w1 = gg7.w1(i2);
        String k = c50.k(new StringBuilder("https://"), w1.S2, "/");
        if (j2 != 0 || j3 == 0) {
            if (j2 == zhf.h(i2).e()) {
                str = "";
                z = true;
            } else {
                str = "";
                z = false;
            }
            s8d b2 = w1.b2(Long.valueOf(j2));
            String p = b2 != null ? iif.p(b2) : null;
            if (p != null) {
                j = 0;
                v49Var = new v49(k.concat(p), p, true, false, z, j2, z);
            } else if (z) {
                if (b2 != null && b2.phone != null && (v = uv2.r(i2).v(6)) != null) {
                    int size = v.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = v.get(i3);
                        i3++;
                        ypc ypcVar = (ypc) obj;
                        if (!(ypcVar instanceof zpc)) {
                            if (ypcVar instanceof gqc) {
                                break;
                            }
                            if (ypcVar instanceof dqc) {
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
                        ArrayList v2 = uv2.r(i2).v(7);
                        if (v2 != null && !v2.isEmpty()) {
                            int size2 = v2.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj2 = v2.get(i4);
                                i4++;
                                ypc ypcVar2 = (ypc) obj2;
                                if (!(ypcVar2 instanceof zpc)) {
                                    if ((ypcVar2 instanceof gqc) || (ypcVar2 instanceof dqc)) {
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
                            str2 = c50.i("+", str2);
                        }
                        String str3 = str2;
                        j = 0;
                        v49Var = new v49(c50.i(k, str3), str3, false, false, true, j2, true);
                    }
                    if (c != 0) {
                    }
                    startsWith = b2.phone.startsWith("+");
                    String str22 = b2.phone;
                    if (!startsWith) {
                    }
                    String str32 = str22;
                    j = 0;
                    v49Var = new v49(c50.i(k, str32), str32, false, false, true, j2, true);
                }
                pxb pxbVar = w1.V4;
                pxb pxbVar2 = (pxbVar == null || ((long) pxbVar.expires) <= System.currentTimeMillis() / 1000) ? null : w1.V4;
                String str4 = pxbVar2 != null ? pxbVar2.url : null;
                j = 0;
                v49Var = new v49(str4, b2 != null ? iif.r(b2) : str, false, true, true, j2, true);
            } else {
                j = 0;
                v49Var = new v49(k, b2 != null ? iif.r(b2) : str, false, false, false, j2, false);
            }
            v49Var2 = v49Var;
        } else {
            iqb O0 = w1.O0(Long.valueOf(j3));
            String K = gd2.K(false, O0);
            if (K != null) {
                v49Var2 = new v49(k.concat(K), K, true, false, false, -j3, gd2.w(1, O0));
                j = 0;
            } else {
                String str5 = O0 != null ? O0.title : "";
                j = 0;
                v49Var2 = new v49(k, str5, false, false, false, -j3, false);
            }
        }
        this.f = new FrameLayout(context);
        h59 h59Var = new h59(context, this.currentAccount, v49Var2.a, v49Var2.b, v49Var2.c, new ej4(this, (byte) 29));
        this.d = h59Var;
        this.f.addView(h59Var, g2i.c(-1.0f, -1));
        this.d.setImmediateOnOpen(this.H);
        this.d.setRevealOpening(true);
        if (this.K) {
            this.d.setReveal(1.0f);
            this.f.postDelayed(this.L, 680L);
        } else {
            boolean S1 = pm.S1();
            h59 h59Var2 = this.d;
            if (S1) {
                h59Var2.setReveal(1.0f);
                h59Var2.b5 = false;
            } else {
                h59Var2.setReveal(0.0f);
            }
        }
        this.fragmentView = this.f;
        x49 x49Var = this.e;
        if (x49Var != null) {
            x49Var.l();
        }
        int i5 = this.currentAccount;
        h59 h59Var3 = this.d;
        x49 x49Var2 = new x49(i5, h59Var3, v49Var2);
        this.e = x49Var2;
        boolean z2 = v49Var2.d;
        h59Var3.setTimerOnly(z2);
        h59Var3.setTemporaryLink(z2);
        LongSparseArray h = x49.h(i5);
        long j4 = v49Var2.f;
        w49 w49Var = (w49) h.get(j4);
        if (w49Var != null) {
            qvcVar = w49Var.a;
        } else {
            gg7 w12 = gg7.w1(i5);
            if (j4 > j) {
                t8d c2 = w12.c2(j4);
                if (c2 != null) {
                    qvcVar = c2.share_theme;
                    if (qvcVar == null) {
                        qvcVar = new wvc();
                    }
                }
                qvcVar = null;
            } else {
                lqb P0 = w12.P0(-j4);
                if (P0 != null) {
                    qvcVar = P0.share_theme;
                    if (qvcVar == null) {
                        qvcVar = new wvc();
                    }
                }
                qvcVar = null;
            }
        }
        if (qvcVar != null) {
            h59Var3.setInstantTheme(true);
            x49Var2.a(qvcVar);
            h59Var3.setInstantTheme(false);
        }
        boolean z3 = v49Var2.g;
        h59Var3.setThemeEditable(z3);
        if (z3) {
            h59Var3.setGiftsOwner(j4);
        }
        if (v49Var2.e) {
            ws7.f(i5).b(x49Var2, ws7.m0);
            if (z2) {
                gg7 w13 = gg7.w1(i5);
                pxb pxbVar3 = w13.V4;
                pxb pxbVar4 = (pxbVar3 == null || ((long) pxbVar3.expires) <= System.currentTimeMillis() / 1000) ? null : w13.V4;
                x49Var2.r = pxbVar4;
                if (pxbVar4 == null) {
                    x49Var2.m();
                } else {
                    h59Var3.setLinkExpires(pxbVar4.expires);
                }
            }
            x49Var2.r();
            x49Var2.g();
            x49Var2.p();
        } else {
            h59Var3.setFeeStars(j);
            x49Var2.g();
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

    public final void i0(AnimatorSet animatorSet) {
        t0();
        boolean z = !this.H;
        int i = this.currentAccount;
        this.c0 = i;
        this.a0 = ws7.f(i).p(null, -1, z);
        this.b0 = ws7.e().p(null, -1, z);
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
        h59 h59Var;
        if (this.h == null || (h59Var = this.d) == null || h59Var.getWidth() == 0) {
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

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        d25 d25Var = new d25(getParentActivity(), this.currentAccount, getUserConfig().e(), null, null);
        if (!d25Var.m2) {
            d25Var.m2 = true;
            t1b t1bVar = d25Var.p2;
            if (t1bVar != null && (t1bVar.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) d25Var.p2.getParent();
                int indexOfChild = viewGroup.indexOfChild(d25Var.p2);
                viewGroup.removeView(d25Var.p2);
                t1b t1bVar2 = new t1b(d25Var.getContext(), ws7.Y3, 2);
                d25Var.p2 = t1bVar2;
                viewGroup.addView(t1bVar2, indexOfChild, g2i.c(-1.0f, -1));
            }
            aa6 aa6Var = d25Var.q2;
            if (aa6Var != null) {
                String M0 = rf6.M0(2131750166, null);
                kk kkVar = d25Var.d2;
                kkVar.setText(M0);
                kkVar.setBreakStrategy(2);
                aa6Var.setVisibility(8);
            }
            d25Var.S1.O(false);
        }
        d25Var.show();
    }

    public final void m0() {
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
        byte b = 6;
        l49 l49Var = new l49(getParentActivity(), rectF, rectF2, new je8(this, b));
        this.J = l49Var;
        l49Var.setButtonLabel(rf6.M0(2131746001, null));
        l49 l49Var2 = this.J;
        l49Var2.setOnGallery(new e49(this, l49Var2, b));
        this.f.addView(this.J, g2i.c(-1.0f, -1));
    }

    public final void n0(float f, float f2, boolean z) {
        r49 r49Var = this.h;
        if (!z) {
            if (r49Var != null && r49Var.getVisibility() == 0) {
                this.h.setVisibility(4);
            }
            n04 n04Var = this.y;
            if (n04Var == null || n04Var.getVisibility() != 0) {
                return;
            }
            this.y.setVisibility(4);
            return;
        }
        if (r49Var == null) {
            if (getParentActivity() == null) {
                return;
            }
            r49 r49Var2 = new r49(this, getParentActivity(), this.currentAccount, new q49(this));
            this.h = r49Var2;
            r49Var2.setOutlineProvider(new s49(this, (byte) 0));
            this.h.setClipToOutline(true);
            n04 n04Var2 = new n04(getParentActivity(), new g88(this, (byte) 10));
            this.y = n04Var2;
            n04Var2.b = this.h;
            this.d.setOnPicksChanged(new p49(this, (byte) 1));
            this.y.setOutlineProvider(this.h.getOutlineProvider());
            this.y.setClipToOutline(true);
            this.f.addView(this.h, g2i.e(-1, -1, 48));
            j0();
            this.f.post(new p49(this, (byte) 2));
        }
        j0();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int i = layoutParams.height;
        int i2 = layoutParams.leftMargin;
        int i3 = layoutParams.rightMargin;
        if (this.y.getParent() == null) {
            this.f.addView(this.y, g2i.e(-1, -1, 48));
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
        f59 f59Var = this.d.n;
        int i4 = t0 ^ (f59Var != null ? f59Var.h : 872415231);
        if (this.h.getTranslationY() != f || i4 != this.M) {
            this.h.setTranslationY(f);
            this.M = i4;
            this.h.getTabs().invalidate();
        }
        this.h.invalidateOutline();
        this.h.setAlpha(f2);
        r49 r49Var3 = this.h;
        h59 h59Var = this.d;
        f59 f59Var2 = h59Var.n;
        int i5 = f59Var2 != null ? f59Var2.b : -16777216;
        if (i5 != h59Var.f2) {
            h59Var.f2 = i5;
            h59Var.g2 = (en2.f(0.13f, -1, h59.D0(0.75f, 1.3f, 0.16f, i5)) & 16777215) | (-1728053248);
        }
        r49Var3.setHeaderColor(h59Var.g2);
        if (this.h.getVisibility() != 0) {
            r49 r49Var4 = this.h;
            if (r49Var4.N) {
                r49Var4.N = false;
                r49Var4.e();
            }
            this.h.setVisibility(0);
        }
        if (this.u0) {
            return;
        }
        s0();
    }

    public final void o0() {
        h59 h59Var;
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || (h59Var = this.d) == null || h59Var.getCurrentLink() == null) {
            return;
        }
        if ((Build.VERSION.SDK_INT <= 28 || n21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            this.I = true;
            parentActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
        } else {
            Bitmap T0 = this.d.T0();
            if (T0 != null) {
                Utilities.e.b(new e49(this, T0, (byte) 5));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l49 l49Var = this.J;
        if (l49Var != null) {
            if (z) {
                l49Var.e();
            }
            return false;
        }
        h59 h59Var = this.d;
        if (h59Var != null) {
            float f = h59Var.o1;
            if (f > 0.5f || h59Var.j1 > 0.5f) {
                if (z) {
                    if (f > 0.5f) {
                        h59Var.p1 = 0.0f;
                    } else if (h59Var.j1 > 0.5f) {
                        h59Var.k1 = 0.0f;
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
        ofFloat.addUpdateListener(new gv8(this, (byte) 8));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(z ? 860L : 200L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ux((Object) this, z, (Object) runnable, (byte) 9));
        pm.h3(new e49(this, animatorSet, (byte) 4));
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Bundle bundle = this.arguments;
        this.a = bundle != null ? bundle.getLong("user_id") : 0L;
        Bundle bundle2 = this.arguments;
        this.b = bundle2 != null ? bundle2.getLong("chat_id") : 0L;
        Bundle bundle3 = this.arguments;
        this.H = bundle3 != null && bundle3.getBoolean("immediate") && oia.o() == 2;
        if (this.a == 0 && this.b == 0) {
            this.a = getUserConfig().e();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t0();
        fx6 fx6Var = this.c;
        if (fx6Var != null) {
            h08 h08Var = (h08) fx6Var.b;
            if (h08Var.b.remove(fx6Var)) {
                h08Var.a();
            }
            this.c = null;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.removeCallbacks(this.L);
        }
        l49 l49Var = this.J;
        if (l49Var != null) {
            l49Var.g();
            this.J = null;
        }
        x49 x49Var = this.e;
        if (x49Var != null) {
            x49Var.l();
            this.e = null;
        }
        h59 h59Var = this.d;
        if (h59Var != null) {
            h59Var.O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        l49 l49Var = this.J;
        if (l49Var != null) {
            l49Var.g();
            l49 l49Var2 = this.J;
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.removeView(l49Var2);
            }
            if (this.J == l49Var2) {
                this.J = null;
            }
            h59 h59Var = this.d;
            if (h59Var != null) {
                h59Var.setScanHidden(false);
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
        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
        alertDialog$Builder.j(rf6.M0(2131746832, null), new m49(this));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        int i2 = ave.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ave.v0(null, i2, false), null);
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
            h59 h59Var = this.d;
            if (h59Var != null) {
                h59Var.setReveal(1.0f);
            }
        }
        if (!z || z2 || this.f == null) {
            return;
        }
        float f = r39.S;
        long j = 0;
        if (Build.VERSION.SDK_INT >= 29 && oia.o() == 2) {
            j = Math.max(0L, Math.round(oqg.b[51]) - 860);
        }
        FrameLayout frameLayout = this.f;
        p49 p49Var = this.L;
        frameLayout.removeCallbacks(p49Var);
        this.f.postDelayed(p49Var, j + 680);
    }

    public final void p0(String str) {
        h59 h59Var;
        if (getParentActivity() == null || (h59Var = this.d) == null || h59Var.getCurrentLink() == null) {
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
            getParentActivity().startActivity(Intent.createChooser(intent, rf6.M0(2131748812, null)));
        } catch (ActivityNotFoundException e) {
            qe4.g(e, true);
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
        h59 h59Var = this.d;
        int[] iArr2 = this.o0;
        h59Var.getLocationOnScreen(iArr2);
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
        h59 h59Var2 = this.d;
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        Paint paint = h59Var2.D1;
        paint.setColor(h59Var2.t0());
        canvas.drawRect(rectF2, paint);
        canvas.restore();
        Paint paint2 = this.r0;
        if (paint2 == null) {
            paint2 = new Paint(1);
            this.r0 = paint2;
        }
        f59 f59Var = this.d.n;
        paint2.setColor(f59Var != null ? f59Var.h : 872415231);
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.r0);
    }

    public final void s0() {
        r49 r49Var;
        if (this.u0 || (r49Var = this.h) == null) {
            return;
        }
        c49 tabs = r49Var.getTabs();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(pm.M(20.0f));
        float[] fArr = oqg.a[0];
        int ceil = (int) Math.ceil(pm.O(Math.max(0.0f, -fArr[8]) + fArr[4]));
        int i = ceil - 3;
        this.e0 = Math.max(0, i);
        this.f0 = Math.max(0, i);
        this.g0 = Math.max(0, ceil - 4);
        tabs.a = new ga8((Object) this, (Object) tabs, (byte) 22);
        tabs.b = new m49(this);
        int paddingLeft = tabs.getPaddingLeft();
        int paddingTop = tabs.getPaddingTop();
        int paddingRight = tabs.getPaddingRight();
        int paddingBottom = tabs.getPaddingBottom();
        int i2 = this.e0;
        tabs.setBackground(new InsetDrawable((Drawable) gradientDrawable, i2, this.f0, i2, this.g0));
        tabs.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        tabs.setOutlineProvider(new s49(this, (byte) 1));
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
        y39 grid = this.h.getGrid();
        this.u0 = true;
        grid.j3 = new n49(this, grid, tabs);
        grid.i3 = new cz2(this, grid, (byte) 2);
        n04 n04Var = this.y;
        if (n04Var.a0 != grid) {
            n04Var.a0 = grid;
            grid.setVerticalScrollBarEnabled(false);
            grid.l(new qo2(n04Var, (byte) 11));
        }
        int M3 = pm.M(44.0f);
        this.d0 = grid;
        grid.setPadding(grid.getPaddingLeft(), M3, pm.M(5.0f) + grid.getPaddingRight(), grid.getPaddingBottom());
        u0();
        grid.setClipToPadding(false);
        grid.l(new ak1(this, tabs, (byte) 10));
        tabs.bringToFront();
    }

    public final void t0() {
        if (this.a0 >= 0) {
            ws7.f(this.c0).j(this.a0);
        }
        if (this.b0 >= 0) {
            ws7.e().j(this.b0);
        }
        this.b0 = -1;
        this.a0 = -1;
    }

    public final void u0() {
        h59 h59Var;
        y39 y39Var = this.d0;
        if (y39Var == null || (h59Var = this.d) == null) {
            return;
        }
        int M = pm.M(h59Var.M.isEmpty() ? 12.0f : 73.0f);
        if (y39Var.getPaddingBottom() != M) {
            y39Var.setPadding(y39Var.getPaddingLeft(), y39Var.getPaddingTop(), y39Var.getPaddingRight(), M);
        }
    }
}
