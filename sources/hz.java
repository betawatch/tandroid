// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class hz extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final vb4 r0 = new vb4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final zy H;
    public final az I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public pnc S;
    public gz T;
    public boolean U;
    public final yy V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final cyb a;
    public float a0;
    public final ez b;
    public int b0;
    public final View c;
    public int c0;
    public k22 d;
    public boolean d0;
    public final o45 e;
    public final yy e0;
    public final ba f;
    public boolean f0;
    public int g0;
    public final boolean h;
    public int h0;
    public final Paint i0;
    public final Rect j0;
    public float k0;
    public float l0;
    public VelocityTracker m0;
    public final byte n;
    public int n0;
    public boolean o0;
    public final int[] p0;
    public final Drawable r;
    public final int s;
    public final int w;
    public b32 x;
    public AnimatorSet y;

    public hz(Context context, cyb cybVar) {
        super(context, R.style.TransparentDialog);
        this.e = new o45();
        byte b = 0;
        ba baVar = new ba(new yy(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.F = f73.h;
        zy zyVar = new zy(this, new yy(this, (byte) 1), b);
        this.H = zyVar;
        this.J = true;
        this.K = true;
        this.T = gz.j;
        this.V = new yy(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new yy(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = cybVar;
        Window window = getWindow();
        bm.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.b5, cybVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        ez ezVar = new ez(this, context);
        this.b = ezVar;
        this.c = new View(context);
        ezVar.setClipChildren(false);
        ezVar.setClipToPadding(false);
        if (i >= 30) {
            ezVar.setSystemUiVisibility(1792);
        } else {
            ezVar.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 22);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(ezVar, m0Var);
        az azVar = new az(this, ezVar);
        this.I = azVar;
        zyVar.E = azVar;
        zyVar.F = ezVar;
        azVar.d.add(zyVar);
        zyVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            cg4.g(e, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    @Override // android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dismiss() {
        long j;
        long j2;
        e41 e41Var;
        b32 b32Var;
        final u52 u52Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.N) {
            return;
        }
        final byte b = 1;
        this.N = true;
        final byte b2 = 0;
        this.P = false;
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.K && (u52Var = (b32Var = (b32) this).C1) != null && b32Var.H1 == u52Var) {
            final es0 es0Var = new es0(b32Var, (byte) 5);
            int i = u52Var.J;
            w4d w4dVar = u52Var.g0;
            b32 b32Var2 = u52Var.d;
            AnimatorSet animatorSet = null;
            if (!u52Var.W && (wallettransaction = u52Var.a1) != null && u52Var.b1 == null && u52Var.c1 == null) {
                if (u52Var.d1) {
                    m1d m1dVar = new m1d();
                    m1dVar.setCurrentAccount(i);
                    e eVar = b32Var2.k1;
                    if (eVar != null && eVar.presentFragment(m1dVar, false, true)) {
                        j5d j5dVar = new j5d(b32Var2.b, b32Var2.d, w4dVar.getDiamondView(), m1dVar, u52Var.a1, new Runnable() { // from class: m52
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                es0 es0Var2 = es0Var;
                                u52 u52Var2 = u52Var;
                                switch (b3) {
                                    case 0:
                                        if (!u52Var2.W) {
                                            es0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!u52Var2.W) {
                                            es0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, b32Var2);
                        u52Var.c1 = j5dVar;
                        animatorSet = j5dVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    t2d diamondView = w4dVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = b32Var2.k1;
                        if (eVar2 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar2;
                            if (gw1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (gw1Var.a() == u52Var.K.id && gw1Var.g4 == 0 && gw1Var.getFragmentView() != null && gw1Var.getFragmentView().isAttachedToWindow()) {
                                    g2d g2dVar = new g2d(b32Var2.b, b32Var2.d, w4dVar.getDiamondView(), gw1Var, u52Var.a1, new Runnable() { // from class: m52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            es0 es0Var2 = es0Var;
                                            u52 u52Var2 = u52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!u52Var2.W) {
                                                        es0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!u52Var2.W) {
                                                        es0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, b32Var2);
                                    u52Var.b1 = g2dVar;
                                    animatorSet = g2dVar.m;
                                }
                                if (animatorSet != null) {
                                    b32Var.y = animatorSet;
                                    b32Var.E = (byte) 2;
                                    j2 = j;
                                    e41Var = e41.x;
                                    if (e41Var == null && e41Var.m && e41Var.s) {
                                        if (j2 > j) {
                                            e41Var.c((long) (j2 * 0.6f), oj7.e1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            e41Var.b();
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            j = 0;
            if (animatorSet != null) {
            }
        } else {
            j = 0;
        }
        View view = this.b;
        if (view.findFocus() != null) {
            view = view.findFocus();
        }
        j(view);
        this.E = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        k22 k22Var = this.d;
        if (k22Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(k22Var, (Property<k22, Float>) View.TRANSLATION_Y, bm.M(10.0f) + (k22Var != null ? k22Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, to.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(f73.g);
        this.y.addListener(new h0(this, (byte) 14));
        uv7.e().k(uv7.l1, 512);
        this.y.start();
        e41Var = e41.x;
        if (e41Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.n0 = motionEvent.getPointerId(0);
            this.o0 = false;
            VelocityTracker velocityTracker = this.m0;
            if (velocityTracker == null) {
                this.m0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.o0 = true;
        } else if (actionMasked == 5) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.n0) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.m0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.b0 >= 0 && motionEvent.getActionMasked() == 1) {
            ez ezVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(ezVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = ezVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.b0 >= 0) {
                            this.d0 = true;
                            yy yyVar = this.e0;
                            bm.r(yyVar);
                            bm.g3(yyVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || bm.n0) {
            return;
        }
        Paint paint = this.i0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        bm.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(rdd rddVar) {
        if (!this.L) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        odd oddVar = rddVar.a;
        int i = oddVar.f(8).d;
        xw5 g = oddVar.g(2);
        xw5 f = oddVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.T.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new cz(this, this.c0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.W) {
            return true;
        }
        if (!this.L) {
            return false;
        }
        if (this.U) {
            return true;
        }
        az azVar = this.I;
        return azVar != null && azVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.g0, this.h0) >= bm.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        k22 k22Var = this.d;
        if (k22Var == null) {
            return false;
        }
        if (!this.N && (this.O != null || this.P || this.E == 1)) {
            return false;
        }
        int left = k22Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            b32 b32Var = (b32) this;
            b32Var.T();
            if (f2 >= y + b32Var.f3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.g0 > this.h0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ez ezVar = this.b;
        setContentView(ezVar, layoutParams);
        if (gyb.v0(null, gyb.m8, true) == -1) {
            ezVar.setSystemUiVisibility(ezVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        ezVar.addView(this.d, 0, l3f.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        ezVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        bm.m(attributes);
        attributes.preferredRefreshRate = bm.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        b32 b32Var;
        p22 p22Var;
        p22 p22Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || !(((p22Var = (b32Var = (b32) this).H1) == null || p22Var.b()) && ((p22Var2 = b32Var.I1) == null || p22Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        x(false, true);
        long j = z ? 2500L : 400L;
        yy yyVar = this.e0;
        bm.r(yyVar);
        bm.g3(yyVar, j);
        if (b32Var.d == null) {
            return true;
        }
        p22 p22Var3 = b32Var.H1;
        if (p22Var3 == null || p22Var3.getImeMode() != 1) {
            b32Var.h1(false);
            return true;
        }
        b32Var.v3 = true;
        b32Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.T = gz.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        az azVar = this.I;
        if (azVar != null) {
            azVar.c = 0;
        }
        this.U = false;
        yy yyVar = this.V;
        ez ezVar = this.b;
        ezVar.removeCallbacks(yyVar);
        zy zyVar = this.H;
        bm.r(zyVar.y);
        zyVar.s = (byte) 1;
        zyVar.w = 0;
        zyVar.x = 0;
        zyVar.H = 0;
        zyVar.G = 0;
        zyVar.r = null;
        zyVar.k(null, false);
        ((b32) this).Q0();
        if (ezVar.isAttachedToWindow()) {
            ezVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (bm.N1(getContext())) {
            super.show();
            y();
            s();
            this.N = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            p1 p1Var = this.O;
            if (p1Var != null) {
                bm.r(p1Var);
            }
            this.Q = 2;
            p1 p1Var2 = new p1(this, (byte) 3);
            this.O = p1Var2;
            bm.g3(p1Var2, 150L);
        }
    }

    public final void t() {
        if (this.b0 >= 0) {
            f();
            x(true, false);
            b32 b32Var = (b32) this;
            if (b32Var.d == null) {
                return;
            }
            p22 p22Var = b32Var.H1;
            if (p22Var == null || p22Var.getImeMode() != 1) {
                b32Var.h1(true);
            } else {
                b32Var.v3 = true;
                b32Var.d.requestLayout();
            }
        }
    }

    public final void v(boolean z, boolean z2) {
        boolean z3 = this.L;
        boolean z4 = false;
        if (z3 == z) {
            if (this.M == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.L = z;
        if (z && z2) {
            z4 = true;
        }
        this.M = z4;
        y();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void w(View view) {
        if (view == null) {
            return;
        }
        if (this.b0 >= 0) {
            this.d0 = true;
            yy yyVar = this.e0;
            bm.r(yyVar);
            bm.g3(yyVar, 400L);
        }
        bm.H3(view);
    }

    public final void x(boolean z, boolean z2) {
        float f;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        this.W = true;
        this.X = this.a0;
        this.Y = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? q0 : r0;
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = bm.a;
            try {
                f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
            } catch (Exception unused) {
                f = 1.0f;
            }
        }
        final float f2 = (j + j2) * (f > 0.0f ? f : 1.0f);
        float f3 = f > 0.0f ? f * 34.0f : f2;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f4 = f3;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f2, f4, j, j2, interpolator) { // from class: xy
            public final /* synthetic */ float[] b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;
            public final /* synthetic */ byte e;
            public final /* synthetic */ short f;
            public final /* synthetic */ Interpolator g;

            /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
            /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
            {
                this.e = (int) j;
                this.f = (int) j2;
                this.g = interpolator;
            }

            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator3, long j3, long j4) {
                long j5 = this.e;
                long j6 = this.f;
                hz hzVar = hz.this;
                if (hzVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f5 = this.c;
                float min2 = Math.min(f5, min);
                fArr2[0] = min2;
                hzVar.Y = this.g.getInterpolation(q4f.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f5) {
                    hzVar.Z = null;
                    hzVar.W = false;
                    timeAnimator3.cancel();
                }
                hzVar.q();
            }
        });
        this.Z = timeAnimator2;
        timeAnimator2.start();
    }

    public final void y() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.L) ? 48 : 16;
            boolean z = this.L;
            if (z && this.M) {
                i |= 4;
            }
            int i2 = attributes.flags;
            int i3 = z ? (-131073) & i2 : 131072 | i2;
            if (attributes.softInputMode == i && i2 == i3) {
                return;
            }
            attributes.softInputMode = i;
            attributes.flags = i3;
            window.setAttributes(attributes);
        }
    }

    public void p() {
    }
}
