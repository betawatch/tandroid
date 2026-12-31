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
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class tz extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final pa4 u0 = new pa4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final kz K;
    public final lz L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public lkf V;
    public sz W;
    public boolean X;
    public final jz Y;
    public boolean Z;
    public final wue a;
    public float a0;
    public final qz b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public c12 d;
    public float d0;
    public final j35 e;
    public int e0;
    public final ba f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final jz h0;
    public boolean i0;
    public int j0;
    public int k0;
    public final Paint l0;
    public final Rect m0;
    public final byte n;
    public float n0;
    public float o0;
    public VelocityTracker p0;
    public int q0;
    public final Drawable r;
    public boolean r0;
    public final int s;
    public final int[] s0;
    public final int w;
    public s12 x;
    public AnimatorSet y;

    public tz(Context context, wue wueVar) {
        super(context, R.style.TransparentDialog);
        this.e = new j35();
        byte b = 0;
        ba baVar = new ba(new jz(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = t43.h;
        kz kzVar = new kz(this, new jz(this, (byte) 1), b);
        this.K = kzVar;
        this.M = true;
        this.N = true;
        this.W = sz.j;
        this.Y = new jz(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new jz(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = wueVar;
        Window window = getWindow();
        pm.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = c50.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.b5, wueVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        qz qzVar = new qz(this, context);
        this.b = qzVar;
        this.c = new View(context);
        qzVar.setClipChildren(false);
        qzVar.setClipToPadding(false);
        if (i >= 30) {
            qzVar.setSystemUiVisibility(1792);
        } else {
            qzVar.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 24);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(qzVar, l0Var);
        lz lzVar = new lz(this, qzVar);
        this.L = lzVar;
        kzVar.H = lzVar;
        kzVar.I = qzVar;
        lzVar.d.add(kzVar);
        kzVar.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            qe4.g(e, false);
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
        c41 c41Var;
        s12 s12Var;
        final j42 j42Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.Q) {
            return;
        }
        final byte b = 1;
        this.Q = true;
        final byte b2 = 0;
        this.S = false;
        DialogInterface.OnDismissListener onDismissListener = this.U;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.N && (j42Var = (s12Var = (s12) this).F1) != null && s12Var.K1 == j42Var) {
            final is0 is0Var = new is0(s12Var, (byte) 5);
            int i = j42Var.M;
            d3g d3gVar = j42Var.j0;
            s12 s12Var2 = j42Var.d;
            AnimatorSet animatorSet = null;
            if (!j42Var.c0 && (wallettransaction = j42Var.d1) != null && j42Var.e1 == null && j42Var.f1 == null) {
                if (j42Var.g1) {
                    wzf wzfVar = new wzf();
                    wzfVar.setCurrentAccount(i);
                    e eVar = s12Var2.n1;
                    if (eVar != null && eVar.presentFragment(wzfVar, false, true)) {
                        q3g q3gVar = new q3g(s12Var2.b, s12Var2.d, d3gVar.getDiamondView(), wzfVar, j42Var.d1, new Runnable() { // from class: d42
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                is0 is0Var2 = is0Var;
                                j42 j42Var2 = j42Var;
                                switch (b3) {
                                    case 0:
                                        if (!j42Var2.c0) {
                                            is0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!j42Var2.c0) {
                                            is0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, s12Var2);
                        j42Var.f1 = q3gVar;
                        animatorSet = q3gVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    b1g diamondView = d3gVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = s12Var2.n1;
                        if (eVar2 instanceof wu1) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (wu1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (wu1Var.a() == j42Var.N.id && wu1Var.k4 == 0 && wu1Var.getFragmentView() != null && wu1Var.getFragmentView().isAttachedToWindow()) {
                                    q0g q0gVar = new q0g(s12Var2.b, s12Var2.d, d3gVar.getDiamondView(), wu1Var, j42Var.d1, new Runnable() { // from class: d42
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            is0 is0Var2 = is0Var;
                                            j42 j42Var2 = j42Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!j42Var2.c0) {
                                                        is0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!j42Var2.c0) {
                                                        is0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, s12Var2);
                                    j42Var.e1 = q0gVar;
                                    animatorSet = q0gVar.m;
                                }
                                if (animatorSet != null) {
                                    s12Var.y = animatorSet;
                                    s12Var.H = (byte) 2;
                                    j2 = j;
                                    c41Var = c41.x;
                                    if (c41Var == null && c41Var.m && c41Var.s) {
                                        if (j2 > j) {
                                            c41Var.c((long) (j2 * 0.6f), gg7.g1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            c41Var.b();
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
        this.H = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        c12 c12Var = this.d;
        if (c12Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(c12Var, (Property<c12, Float>) View.TRANSLATION_Y, pm.M(10.0f) + (c12Var != null ? c12Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, hp.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(t43.g);
        this.y.addListener(new g0(this, (byte) 15));
        ws7.e().k(ws7.l1, 512);
        this.y.start();
        c41Var = c41.x;
        if (c41Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.n0 = motionEvent.getRawX();
            this.o0 = motionEvent.getRawY();
            this.q0 = motionEvent.getPointerId(0);
            this.r0 = false;
            VelocityTracker velocityTracker = this.p0;
            if (velocityTracker == null) {
                this.p0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.r0 = true;
        } else if (actionMasked == 5) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.q0) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.p0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.e0 >= 0 && motionEvent.getActionMasked() == 1) {
            qz qzVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(qzVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = qzVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.e0 >= 0) {
                            this.g0 = true;
                            jz jzVar = this.h0;
                            pm.r(jzVar);
                            pm.i3(jzVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || pm.n0) {
            return;
        }
        Paint paint = this.l0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        pm.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(qbg qbgVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        nbg nbgVar = qbgVar.a;
        int i = nbgVar.f(8).d;
        ut5 g = nbgVar.g(2);
        ut5 f = nbgVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.W.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new oz(this, this.f0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.Z) {
            return true;
        }
        if (!this.O) {
            return false;
        }
        if (this.X) {
            return true;
        }
        lz lzVar = this.L;
        return lzVar != null && lzVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.j0, this.k0) >= pm.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        c12 c12Var = this.d;
        if (c12Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = c12Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            s12 s12Var = (s12) this;
            s12Var.S();
            if (f2 >= y + s12Var.i3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.j0 > this.k0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        qz qzVar = this.b;
        setContentView(qzVar, layoutParams);
        if (ave.v0(null, ave.m8, true) == -1) {
            qzVar.setSystemUiVisibility(qzVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        qzVar.addView(this.d, 0, g2i.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        qzVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        pm.m(attributes);
        attributes.preferredRefreshRate = pm.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        s12 s12Var;
        g12 g12Var;
        g12 g12Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((g12Var = (s12Var = (s12) this).K1) == null || g12Var.b()) && ((g12Var2 = s12Var.L1) == null || g12Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        w(false, true);
        long j = z ? 2500L : 400L;
        jz jzVar = this.h0;
        pm.r(jzVar);
        pm.i3(jzVar, j);
        if (s12Var.d == null) {
            return true;
        }
        g12 g12Var3 = s12Var.K1;
        if (g12Var3 == null || g12Var3.getImeMode() != 1) {
            s12Var.h1(false);
            return true;
        }
        s12Var.y3 = true;
        s12Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.W = sz.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        lz lzVar = this.L;
        if (lzVar != null) {
            lzVar.c = 0;
        }
        this.X = false;
        jz jzVar = this.Y;
        qz qzVar = this.b;
        qzVar.removeCallbacks(jzVar);
        kz kzVar = this.K;
        pm.r(kzVar.y);
        kzVar.s = (byte) 1;
        kzVar.w = 0;
        kzVar.x = 0;
        kzVar.K = 0;
        kzVar.J = 0;
        kzVar.r = null;
        kzVar.k(null, false);
        ((s12) this).Q0();
        if (qzVar.isAttachedToWindow()) {
            qzVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (pm.O1(getContext())) {
            super.show();
            x();
            s();
            this.Q = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            o1 o1Var = this.R;
            if (o1Var != null) {
                pm.r(o1Var);
            }
            this.T = 2;
            o1 o1Var2 = new o1(this, (byte) 3);
            this.R = o1Var2;
            pm.i3(o1Var2, 150L);
        }
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            w(true, false);
            s12 s12Var = (s12) this;
            if (s12Var.d == null) {
                return;
            }
            g12 g12Var = s12Var.K1;
            if (g12Var == null || g12Var.getImeMode() != 1) {
                s12Var.h1(true);
            } else {
                s12Var.y3 = true;
                s12Var.d.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3 = this.O;
        boolean z4 = false;
        if (z3 == z) {
            if (this.P == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.O = z;
        if (z && z2) {
            z4 = true;
        }
        this.P = z4;
        x();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.e0 >= 0) {
            this.g0 = true;
            jz jzVar = this.h0;
            pm.r(jzVar);
            pm.i3(jzVar, 400L);
        }
        pm.J3(view);
    }

    public final void w(boolean z, boolean z2) {
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        this.Z = true;
        this.a0 = this.d0;
        this.b0 = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? t0 : u0;
        float durationScale = Build.VERSION.SDK_INT >= 33 ? ValueAnimator.getDurationScale() : pm.x0();
        final float f = (j + j2) * (durationScale > 0.0f ? durationScale : 1.0f);
        float f2 = durationScale > 0.0f ? durationScale * 34.0f : f;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f3 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f, f3, j, j2, interpolator) { // from class: iz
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
                tz tzVar = tz.this;
                if (tzVar.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f4 = this.c;
                float min2 = Math.min(f4, min);
                fArr2[0] = min2;
                tzVar.b0 = this.g.getInterpolation(o3i.a((((min2 / f4) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f4) {
                    tzVar.c0 = null;
                    tzVar.Z = false;
                    timeAnimator3.cancel();
                }
                tzVar.q();
            }
        });
        this.c0 = timeAnimator2;
        timeAnimator2.start();
    }

    public final void x() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.O) ? 48 : 16;
            boolean z = this.O;
            if (z && this.P) {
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
