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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class mz extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final if4 u0 = new if4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final ez K;
    public final fz L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public lwc V;
    public lz W;
    public boolean X;
    public final dz Y;
    public boolean Z;
    public final f6c a;
    public float a0;
    public final jz b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public m32 d;
    public float d0;
    public final b95 e;
    public int e0;
    public final ba f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final dz h0;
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
    public d42 x;
    public AnimatorSet y;

    public mz(Context context, f6c f6cVar) {
        super(context, R.style.TransparentDialog);
        this.e = new b95();
        byte b = 0;
        ba baVar = new ba(new dz(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = i83.h;
        ez ezVar = new ez(this, new dz(this, (byte) 1), b);
        this.K = ezVar;
        this.M = true;
        this.N = true;
        this.W = lz.j;
        this.Y = new dz(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new dz(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = f6cVar;
        Window window = getWindow();
        cm.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = y40.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.b5, f6cVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        jz jzVar = new jz(this, context);
        this.b = jzVar;
        this.c = new View(context);
        jzVar.setClipChildren(false);
        jzVar.setClipToPadding(false);
        if (i >= 30) {
            jzVar.setSystemUiVisibility(1792);
        } else {
            jzVar.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 22);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(jzVar, l0Var);
        fz fzVar = new fz(this, jzVar);
        this.L = fzVar;
        ezVar.H = fzVar;
        ezVar.I = jzVar;
        fzVar.d.add(ezVar);
        ezVar.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            pj4.g(e, false);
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
        w41 w41Var;
        d42 d42Var;
        final w62 w62Var;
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
        if (this.N && (w62Var = (d42Var = (d42) this).F1) != null && d42Var.K1 == w62Var) {
            final us0 us0Var = new us0(d42Var, (byte) 5);
            int i = w62Var.M;
            efd efdVar = w62Var.j0;
            d42 d42Var2 = w62Var.d;
            AnimatorSet animatorSet = null;
            if (!w62Var.c0 && (wallettransaction = w62Var.d1) != null && w62Var.e1 == null && w62Var.f1 == null) {
                if (w62Var.g1) {
                    vbd vbdVar = new vbd();
                    vbdVar.setCurrentAccount(i);
                    e eVar = d42Var2.n1;
                    if (eVar != null && eVar.presentFragment(vbdVar, false, true)) {
                        rfd rfdVar = new rfd(d42Var2.b, d42Var2.d, efdVar.getDiamondView(), vbdVar, w62Var.d1, new Runnable() { // from class: o62
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                us0 us0Var2 = us0Var;
                                w62 w62Var2 = w62Var;
                                switch (b3) {
                                    case 0:
                                        if (!w62Var2.c0) {
                                            us0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!w62Var2.c0) {
                                            us0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, d42Var2);
                        w62Var.f1 = rfdVar;
                        animatorSet = rfdVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    add diamondView = efdVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = d42Var2.n1;
                        if (eVar2 instanceof zw1) {
                            zw1 zw1Var = (zw1) eVar2;
                            if (zw1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (zw1Var.a() == w62Var.N.id && zw1Var.j4 == 0 && zw1Var.getFragmentView() != null && zw1Var.getFragmentView().isAttachedToWindow()) {
                                    pcd pcdVar = new pcd(d42Var2.b, d42Var2.d, efdVar.getDiamondView(), zw1Var, w62Var.d1, new Runnable() { // from class: o62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            us0 us0Var2 = us0Var;
                                            w62 w62Var2 = w62Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!w62Var2.c0) {
                                                        us0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!w62Var2.c0) {
                                                        us0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, d42Var2);
                                    w62Var.e1 = pcdVar;
                                    animatorSet = pcdVar.m;
                                }
                                if (animatorSet != null) {
                                    d42Var.y = animatorSet;
                                    d42Var.H = (byte) 2;
                                    j2 = j;
                                    w41Var = w41.x;
                                    if (w41Var == null && w41Var.m && w41Var.s) {
                                        if (j2 > j) {
                                            w41Var.c((long) (j2 * 0.6f), ep7.e1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            w41Var.b();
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
        m32 m32Var = this.d;
        if (m32Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(m32Var, (Property<m32, Float>) View.TRANSLATION_Y, cm.M(10.0f) + (m32Var != null ? m32Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, uo.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(i83.g);
        this.y.addListener(new g0(this, (byte) 14));
        v18.e().k(v18.l1, 512);
        this.y.start();
        w41Var = w41.x;
        if (w41Var == null) {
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
            jz jzVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(jzVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = jzVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.e0 >= 0) {
                            this.g0 = true;
                            dz dzVar = this.h0;
                            cm.r(dzVar);
                            cm.g3(dzVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || cm.n0) {
            return;
        }
        Paint paint = this.l0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        cm.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(cod codVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        znd zndVar = codVar.a;
        int i = zndVar.f(8).d;
        u16 g = zndVar.g(2);
        u16 f = zndVar.f(519);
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
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new hz(this, this.f0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                pj4.g(e, true);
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
        fz fzVar = this.L;
        return fzVar != null && fzVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.j0, this.k0) >= cm.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        m32 m32Var = this.d;
        if (m32Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = m32Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            d42 d42Var = (d42) this;
            d42Var.S();
            if (f2 >= y + d42Var.i3.u) {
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
        jz jzVar = this.b;
        setContentView(jzVar, layoutParams);
        if (j6c.v0(null, j6c.m8, true) == -1) {
            jzVar.setSystemUiVisibility(jzVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        jzVar.addView(this.d, 0, zdf.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        jzVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        cm.m(attributes);
        attributes.preferredRefreshRate = cm.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        d42 d42Var;
        r32 r32Var;
        r32 r32Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((r32Var = (d42Var = (d42) this).K1) == null || r32Var.b()) && ((r32Var2 = d42Var.L1) == null || r32Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        w(false, true);
        long j = z ? 2500L : 400L;
        dz dzVar = this.h0;
        cm.r(dzVar);
        cm.g3(dzVar, j);
        if (d42Var.d == null) {
            return true;
        }
        r32 r32Var3 = d42Var.K1;
        if (r32Var3 == null || r32Var3.getImeMode() != 1) {
            d42Var.h1(false);
            return true;
        }
        d42Var.y3 = true;
        d42Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.W = lz.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        fz fzVar = this.L;
        if (fzVar != null) {
            fzVar.c = 0;
        }
        this.X = false;
        dz dzVar = this.Y;
        jz jzVar = this.b;
        jzVar.removeCallbacks(dzVar);
        ez ezVar = this.K;
        cm.r(ezVar.y);
        ezVar.s = (byte) 1;
        ezVar.w = 0;
        ezVar.x = 0;
        ezVar.K = 0;
        ezVar.J = 0;
        ezVar.r = null;
        ezVar.k(null, false);
        ((d42) this).Q0();
        if (jzVar.isAttachedToWindow()) {
            jzVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (cm.N1(getContext())) {
            super.show();
            x();
            s();
            this.Q = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            o1 o1Var = this.R;
            if (o1Var != null) {
                cm.r(o1Var);
            }
            this.T = 2;
            o1 o1Var2 = new o1(this, (byte) 3);
            this.R = o1Var2;
            cm.g3(o1Var2, 150L);
        }
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            w(true, false);
            d42 d42Var = (d42) this;
            if (d42Var.d == null) {
                return;
            }
            r32 r32Var = d42Var.K1;
            if (r32Var == null || r32Var.getImeMode() != 1) {
                d42Var.h1(true);
            } else {
                d42Var.y3 = true;
                d42Var.d.requestLayout();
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
            dz dzVar = this.h0;
            cm.r(dzVar);
            cm.g3(dzVar, 400L);
        }
        cm.H3(view);
    }

    public final void w(boolean z, boolean z2) {
        float f;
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
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = cm.a;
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
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f2, f4, j, j2, interpolator) { // from class: cz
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
                mz mzVar = mz.this;
                if (mzVar.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f5 = this.c;
                float min2 = Math.min(f5, min);
                fArr2[0] = min2;
                mzVar.b0 = this.g.getInterpolation(dff.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f5) {
                    mzVar.c0 = null;
                    mzVar.Z = false;
                    timeAnimator3.cancel();
                }
                mzVar.q();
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
