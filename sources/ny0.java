// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ny0 extends Dialog implements sh0 {
    public static final /* synthetic */ int j1 = 0;
    public iy0 A0;
    public AnimatorSet B0;
    public byte C0;
    public ValueAnimator D0;
    public float E0;
    public boolean F0;
    public float G0;
    public FrameLayout H;
    public int H0;
    public boolean I;
    public int I0;
    public o1 J;
    public DialogInterface.OnDismissListener J0;
    public int K;
    public ave K0;
    public boolean L;
    public boolean L0;
    public final boolean M;
    public boolean M0;
    public DialogInterface.OnClickListener N;
    public final ep N0;
    public CharSequence[] O;
    public byte O0;
    public int[] P;
    public boolean P0;
    public ViewGroup Q;
    public ValueAnimator Q0;
    public CharSequence R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public boolean T;
    public boolean T0;
    public int U;
    public boolean U0;
    public int V;
    public byte V0;
    public int W;
    public boolean W0;
    public boolean X;
    public boolean X0;
    public boolean Y;
    public final n15 Y0;
    public byte Z;
    public bka Z0;
    public int a;
    public Integer a0;
    public wh0 a1;
    public ViewGroup b;
    public final sd b0;
    public eka b1;
    public final ey0 c;
    public boolean c0;
    public int c1;
    public boolean d;
    public int d0;
    public int d1;
    public int e;
    public boolean e0;
    public int e1;
    public WindowInsets f;
    public boolean f0;
    public PorterDuffColorFilter f1;
    public boolean g0;
    public int g1;
    public boolean h;
    public boolean h0;
    public long h1;
    public int i0;
    public e i1;
    public boolean j0;
    public final int k0;
    public final short l0;
    public final q33 m0;
    public boolean n;
    public fy0 n0;
    public boolean o0;
    public final byte p0;
    public boolean q0;
    public boolean r;
    public byte r0;
    public boolean s;
    public boolean s0;
    public Drawable t0;
    public int u0;
    public int v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public final ArrayList y0;
    public final ay0 z0;

    public ny0(int i, ave aveVar, Context context, boolean z) {
        super(context, R.style.TransparentDialog);
        this.a = yhf.w0;
        byte b = 1;
        this.M = true;
        sd sdVar = new sd((byte) 1);
        this.b0 = sdVar;
        this.c0 = true;
        int i2 = eve.b5;
        this.d0 = i2;
        this.e0 = true;
        this.f0 = true;
        this.i0 = pm.m;
        this.l0 = (short) 400;
        this.m0 = q33.h;
        this.p0 = (byte) 16;
        this.q0 = true;
        this.r0 = (byte) 51;
        this.s0 = true;
        this.w0 = true;
        this.x0 = true;
        this.y0 = new ArrayList();
        this.z0 = new ay0(this, b);
        this.E0 = 0.0f;
        this.H0 = eve.U6;
        this.M0 = true;
        this.N0 = new ep((int[]) null);
        this.U0 = true;
        this.V0 = (byte) 51;
        this.Y0 = new n15();
        this.c1 = -1;
        this.e1 = i2;
        this.h1 = -1L;
        this.K0 = aveVar;
        if (i == 3) {
            pm.T(getWindow());
            this.h = false;
            this.n = false;
            this.r = false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            getWindow().addFlags(-2147483392);
            if (i != 1) {
                this.p0 = (byte) 48;
            }
        } else {
            getWindow().addFlags(-2147417856);
        }
        this.k0 = ViewConfiguration.get(context).getScaledTouchSlop();
        Rect rect = new Rect();
        my0 my0Var = new my0(b50.e(context, R.drawable.sheet_shadow_round));
        this.t0 = my0Var;
        int u0 = eve.u0(i2, this.K0);
        this.d1 = u0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        my0Var.setColorFilter(porterDuffColorFilter);
        this.t0.getPadding(rect);
        this.v0 = rect.left;
        this.u0 = rect.top;
        ey0 ey0Var = new ey0(this, getContext());
        this.c = ey0Var;
        ey0Var.setClipChildren(false);
        ey0Var.setClipToPadding(false);
        ey0Var.setBackground(sdVar);
        this.o0 = z;
        if (i == 1) {
            ey0Var.setFitsSystemWindows(true);
            ey0Var.setOnApplyWindowInsetsListener(new fx0(this, b));
        }
        if (i3 >= 30) {
            ey0Var.setSystemUiVisibility(1792);
        } else {
            ey0Var.setSystemUiVisibility(1280);
        }
        sdVar.setAlpha(0);
        if (i == 3) {
            jo0 jo0Var = new jo0(this);
            WeakHashMap weakHashMap = eqf.a;
            wpf.i(ey0Var, jo0Var);
        }
    }

    public boolean A() {
        return this.f0;
    }

    public boolean B(MotionEvent motionEvent) {
        return false;
    }

    public void C() {
        e eVar = this.i1;
        if (eVar != null) {
            eVar.removeSheet(this);
            pm.F2(this.c);
        } else {
            try {
                super.dismiss();
            } catch (Exception e) {
                xc4.g(e, false);
            }
        }
    }

    public final void D() {
        G(eve.U6);
    }

    public final void E(int i) {
        this.h = !this.w;
        this.r = true;
        this.s = true;
        this.H0 = -1;
        this.c1 = -1;
        this.I0 = i;
        u0(i);
    }

    public final void G(int i) {
        E(eve.u0(i, this.K0));
        this.c1 = i;
    }

    public final int H() {
        WindowInsets windowInsets;
        int i;
        int i2;
        int i3;
        if (!this.j0 || (windowInsets = this.f) == null) {
            return 0;
        }
        Insets systemGestureInsets = windowInsets.getSystemGestureInsets();
        if (this.d || !this.h || systemGestureInsets == null) {
            return 0;
        }
        i = systemGestureInsets.left;
        if (i == 0) {
            i3 = systemGestureInsets.right;
            if (i3 == 0) {
                return 0;
            }
        }
        i2 = systemGestureInsets.bottom;
        return i2;
    }

    public int I() {
        return (int) (this.U * 1.0f);
    }

    public int J() {
        return 0;
    }

    public int L() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return 0;
        }
        return viewGroup.getMeasuredHeight();
    }

    public final int M() {
        if (this.f != null) {
            return (int) (r1.getSystemWindowInsetLeft() * 1.0f);
        }
        return 0;
    }

    public final bka N() {
        if (this.Z0 == null) {
            n15 n15Var = new n15();
            ey0 ey0Var = this.c;
            n15Var.i(ey0Var);
            wh0 wh0Var = new wh0(n15Var, new jo0(this));
            this.a1 = wh0Var;
            wh0Var.k(ey0Var, null, this.K0);
            this.a1.p = new wc0(this, (byte) 2);
            bka bkaVar = new bka(getContext());
            this.Z0 = bkaVar;
            ey0Var.addView(bkaVar, f2i.c(-1.0f, -1));
        }
        return this.Z0;
    }

    public ArrayList O() {
        return null;
    }

    public final int P(int i) {
        return eve.u0(i, this.K0);
    }

    public boolean Q(float f, float f2) {
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        return f2 < ((float) this.b.getTop()) || f < ((float) this.b.getLeft()) || f > ((float) this.b.getRight());
    }

    public final /* synthetic */ WindowInsets R(WindowInsets windowInsets) {
        n0(windowInsets);
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public final void U(e eVar) {
        if (pm.S1()) {
            return;
        }
        if (eVar == null || !eVar.isSupportEdgeToEdge()) {
            this.i1 = eVar;
            sd sdVar = this.b0;
            if (sdVar != null) {
                ((Paint) sdVar.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            }
        }
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override // sh0
    public final void a(boolean z) {
        dismiss();
    }

    public void a0(float f) {
        ey0 ey0Var = this.c;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
    }

    public final void c0() {
        Window window;
        int i;
        e eVar = this.i1;
        ey0 ey0Var = this.c;
        byte b = 0;
        if (eVar != null) {
            eVar.addSheet(this);
            if (this.i1.getLayoutContainer() == null) {
                return;
            }
            if (((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.i1.getLayoutContainer().getWindowToken(), 2)) {
                pm.i3(new ay0(this, b), 80L);
            } else {
                pm.F2(ey0Var);
                this.i1.getLayoutContainer().addView(ey0Var);
            }
            window = null;
        } else {
            window = getWindow();
            window.setWindowAnimations(R.style.DialogNoAnimation);
            setContentView(ey0Var, new ViewGroup.LayoutParams(-1, -1));
        }
        byte b2 = 1;
        if (this.c0 && eve.v0(null, eve.m8, true) == -1) {
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        if (this.b == null) {
            ke keVar = new ke((byte) 6, getContext(), (Object) this);
            this.b = keVar;
            keVar.setBackgroundDrawable(this.t0);
            this.b.setPadding(this.v0, ((this.w0 ? pm.M(8.0f) : 0) + this.u0) - 1, this.v0, this.x0 ? pm.M(8.0f) : 0);
        }
        this.b.setVisibility(4);
        ey0Var.addView(this.b, 0, f2i.e(-1, -2, 80));
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.H = frameLayout;
            ey0Var.addView(frameLayout, ey0Var.indexOfChild(this.b) + 1, f2i.e(-1, -2, 80));
        }
        if (this.R != null) {
            fy0 fy0Var = new fy0(b, getContext(), this);
            this.n0 = fy0Var;
            fy0Var.setText(this.R);
            boolean z = this.S;
            fy0 fy0Var2 = this.n0;
            if (z) {
                fwe.X(fy0Var2, eve.d5, this.K0);
                this.n0.setTextSize(1, 20.0f);
                this.n0.setTypeface(pm.o());
                this.n0.setPadding(pm.M(21.0f), pm.M(this.T ? 14.0f : 6.0f), pm.M(21.0f), pm.M(8.0f));
            } else {
                fwe.X(fy0Var2, eve.k5, this.K0);
                this.n0.setTextSize(1, 16.0f);
                this.n0.setPadding(pm.M(16.0f), pm.M(this.T ? 8.0f : 0.0f), pm.M(16.0f), pm.M(8.0f));
            }
            boolean z2 = this.T;
            fy0 fy0Var3 = this.n0;
            if (z2) {
                fy0Var3.setSingleLine(false);
                this.n0.setMaxLines(5);
                this.n0.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                fy0Var3.setLines(1);
                this.n0.setSingleLine(true);
                this.n0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            this.n0.setGravity(16);
            this.b.addView(this.n0, f2i.c(this.T ? -2.0f : 48.0f, -1));
            this.n0.setOnTouchListener(new s8((byte) 18));
            i = 48;
        } else {
            i = 0;
        }
        ViewGroup viewGroup = this.Q;
        if (viewGroup != null) {
            if (viewGroup.getParent() != null) {
                ((ViewGroup) this.Q.getParent()).removeView(this.Q);
            }
            boolean z3 = this.U0;
            ViewGroup viewGroup2 = this.b;
            if (z3) {
                viewGroup2.addView(this.Q, f2i.d(-1, -2.0f, this.V0, 0.0f, i, 0.0f, 0.0f));
            } else {
                viewGroup2.setClipToPadding(false);
                this.b.setClipChildren(false);
                ey0Var.setClipToPadding(false);
                ey0Var.setClipChildren(false);
                float f = i;
                this.b.addView(this.Q, f2i.d(-1, -2.0f, this.V0, 0.0f, f, 0.0f, 0.0f));
                ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).topMargin = pm.M(f) + (-this.u0);
            }
        } else if (this.O != null) {
            int i2 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.O;
                if (i2 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i2] != null) {
                    hy0 hy0Var = new hy0(this.Z, this.K0, getContext());
                    CharSequence charSequence = this.O[i2];
                    int[] iArr = this.P;
                    hy0Var.a(charSequence, iArr != null ? iArr[i2] : 0, null, this.S);
                    this.b.addView(hy0Var, f2i.d(-1, 48.0f, 51, 0.0f, i, 0.0f, 0.0f));
                    i += 48;
                    hy0Var.setTag(Integer.valueOf(i2));
                    hy0Var.setOnClickListener(new ni(this, b2));
                    this.y0.add(hy0Var);
                }
                i2++;
            }
        }
        if (this.i1 != null || window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i3 = attributes.flags & (-3);
        attributes.flags = i3;
        if (this.o0) {
            attributes.softInputMode = this.p0;
        } else {
            i3 |= 131072;
            attributes.flags = i3;
        }
        if (this.Y) {
            attributes.flags = i3 | (-2147416832);
            ey0Var.setSystemUiVisibility(1284);
        }
        attributes.height = -1;
        pm.m(attributes);
        window.setAttributes(attributes);
    }

    @Override // sh0
    public final View d() {
        return this.c;
    }

    public boolean d0(View view) {
        return false;
    }

    @Override // android.app.Dialog, android.content.DialogInterface, sh0
    public void dismiss() {
        long j;
        iy0 iy0Var = this.A0;
        if ((iy0Var == null || iy0Var.b()) && !this.L) {
            byte b = 1;
            this.L = true;
            bka bkaVar = this.Z0;
            if (bkaVar != null) {
                bkaVar.a(false);
            }
            DialogInterface.OnDismissListener onDismissListener = this.J0;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.B0 = null;
            }
            this.C0 = (byte) 0;
            h0();
            byte b2 = 2;
            if (this.P0) {
                pm.h3(new ay0(this, b2));
                j = 0;
            } else {
                pm.x1(this.c);
                this.C0 = (byte) 2;
                ValueAnimator valueAnimator = this.D0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new by0(this, b2));
                this.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    if (this.W0) {
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.TRANSLATION_X, pm.M(48.0f));
                        ofFloat2.addUpdateListener(new by0(this, (byte) 3));
                        arrayList.add(ofFloat2);
                        arrayList.add(ObjectAnimator.ofFloat(this.b, (Property<ViewGroup, Float>) View.ALPHA, 0.0f));
                    } else {
                        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(pm.n, I())) + pm.M(10.0f) + L() + this.e);
                        ofFloat3.addUpdateListener(new by0(this, (byte) 4));
                        arrayList.add(ofFloat3);
                    }
                }
                arrayList.add(ObjectAnimator.ofInt(this.b0, hp.d, 0));
                arrayList.add(this.D0);
                y(arrayList, false);
                this.B0.playTogether(arrayList);
                boolean z = this.W0;
                AnimatorSet animatorSet2 = this.B0;
                if (z) {
                    animatorSet2.setDuration(200L);
                    this.B0.setInterpolator(q33.f);
                    j = 0;
                } else {
                    j = 250;
                    animatorSet2.setDuration(250L);
                    this.B0.setInterpolator(q33.g);
                }
                this.B0.addListener(new gy0(this, b));
                jq7.e().k(jq7.l1, 512);
                this.B0.start();
            }
            w31 w31Var = w31.x;
            if (w31Var != null && w31Var.m && w31Var.s) {
                if (j > 0) {
                    w31Var.c((long) (j * 0.6f), rd7.g1().getBoolean("view_animations", true));
                } else {
                    w31Var.b();
                }
            }
            v0(false);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.L) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // sh0
    public final int e(int i) {
        float f;
        ViewGroup viewGroup;
        if (!w() || (viewGroup = this.b) == null) {
            f = 0.0f;
        } else if (this.W0) {
            f = viewGroup.getAlpha();
        } else {
            f = Utilities.l(1.0f - (this.b.getTranslationY() / ((pm.M(10.0f) + (L() + this.e)) + (this.s ? Math.max(0, Math.min(pm.n, I())) : 0))));
        }
        return im2.f(f, i, this.I0);
    }

    public boolean e0(View view) {
        return false;
    }

    @Override // sh0
    public boolean g() {
        return this.c0;
    }

    public boolean g0() {
        return false;
    }

    @Override // sh0
    public final boolean i() {
        return false;
    }

    public d41 j() {
        return new d41(this.H, this.K0);
    }

    public void k0(float f) {
        ey0 ey0Var = this.c;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
    }

    public void m(Runnable runnable) {
        this.J0 = new hg(runnable, (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m0() {
        if (!(this instanceof xue) || this.X0) {
            return;
        }
        this.X0 = true;
        try {
            try {
                ((xue) this).updateColors();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } finally {
            this.X0 = false;
        }
    }

    public final void n0(WindowInsets windowInsets) {
        if (windowInsets == null) {
            return;
        }
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if ((systemWindowInsetTop != 0 || pm.E) && this.i0 != systemWindowInsetTop) {
            this.i0 = systemWindowInsetTop;
        }
        this.f = windowInsets;
        this.c.requestLayout();
        i0();
    }

    public void o0(boolean z) {
        this.s0 = z;
        if (z) {
            return;
        }
        this.b.setTranslationY(0.0f);
        b0();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        bka bkaVar = this.Z0;
        if (bkaVar != null && bkaVar.L) {
            bkaVar.a(true);
        } else if (this.i1 == null) {
            super.onBackPressed();
        } else {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c0();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
    }

    @Override // sh0
    public final void p() {
        onBackPressed();
    }

    public final void p0(int i) {
        this.t0.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
        if (this.d1 != i) {
            this.d1 = i;
            ey0 ey0Var = this.c;
            if (ey0Var != null) {
                ey0Var.invalidate(0, ey0Var.getMeasuredHeight() - ey0Var.x, ey0Var.getMeasuredWidth(), ey0Var.getMeasuredHeight());
            }
        }
    }

    public final void q0(int i) {
        p0(eve.u0(i, this.K0));
        Drawable drawable = this.t0;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.d1, PorterDuff.Mode.MULTIPLY);
        this.f1 = porterDuffColorFilter;
        drawable.setColorFilter(porterDuffColorFilter);
        this.e1 = i;
    }

    public final void r0(boolean z) {
        this.j0 = z;
        this.h = z;
    }

    @Override // sh0
    public final boolean s() {
        return !this.L;
    }

    public final void s0(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.o0) {
            attributes.softInputMode = this.p0;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        this.R = charSequence;
        this.S = false;
    }

    @Override // android.app.Dialog
    public void show() {
        if (pm.O1(getContext())) {
            if (this.i1 != null) {
                c0();
            } else {
                super.show();
            }
            v0(true);
            if (this.o0) {
                getWindow().setSoftInputMode(this.p0);
            }
            this.L = false;
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.B0 = null;
            }
            this.C0 = (byte) 0;
            ViewGroup viewGroup = this.b;
            Point point = pm.q;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(point.x + (this.v0 << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
            boolean z = this.g0;
            sd sdVar = this.b0;
            if (z) {
                sdVar.setAlpha(this.q0 ? this.r0 : 0);
                this.b.setTranslationY(0.0f);
                b0();
                return;
            }
            sdVar.setAlpha(0);
            this.K = 2;
            this.b.setTranslationY((pm.m * 1.0f) + r0.getMeasuredHeight() + (this.s ? Math.max(0, Math.min(pm.n, I())) : 0));
            b0();
            long j = this.T0 ? 0L : 150L;
            if (this.y) {
                j = 500;
            }
            o1 o1Var = new o1(this, (byte) 11);
            this.J = o1Var;
            pm.i3(o1Var, j);
        }
    }

    @Override // sh0
    public boolean t(Dialog dialog) {
        return false;
    }

    public final void t0(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.y0;
            if (i < arrayList.size()) {
                hy0 hy0Var = (hy0) arrayList.get(i);
                hy0Var.a.setTextColor(i2);
                hy0Var.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public void u0(int i) {
        this.g1 = i;
        ey0 ey0Var = this.c;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
            pm.o3(ey0Var, pm.B(e(eve.u0(eve.U6, this.K0))) >= 0.721f);
        } else {
            pm.t3(this, this.g1, true, null);
            pm.n3(this, ((double) pm.B(this.g1)) > 0.721d);
        }
    }

    public final void v0(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            if (this.O0 > 0) {
                if (z) {
                    jq7.e().k(jq7.l1, Integer.valueOf(this.O0));
                } else {
                    jq7.e().k(jq7.m1, Integer.valueOf(this.O0));
                }
            }
        }
    }

    @Override // sh0
    public final boolean w() {
        ey0 ey0Var = this.c;
        return ey0Var != null && ey0Var.isAttachedToWindow();
    }

    public final void w0(boolean z) {
        this.c0 = z;
        int v0 = eve.v0(null, eve.m8, true);
        ey0 ey0Var = this.c;
        int systemUiVisibility = ey0Var.getSystemUiVisibility();
        ey0Var.setSystemUiVisibility((this.c0 && v0 == -1) ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
        }
    }

    public final void x0(View view, uv5 uv5Var, boolean z) {
        if (!(uv5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) || !view.isAttachedToWindow() || view.getWidth() <= 0 || !this.c.isAttachedToWindow()) {
            uv5Var.c0();
            return;
        }
        bka N = N();
        if (N.L) {
            return;
        }
        eka ekaVar = this.b1;
        if (ekaVar == null) {
            ekaVar = new eka(N, this.a1, this.K0);
            this.b1 = ekaVar;
        }
        eka ekaVar2 = ekaVar;
        if (!ekaVar.f) {
            ekaVar.e = view;
        }
        if (!ekaVar2.f) {
            ekaVar2.n = z;
        }
        uv5Var.p = new cy0(N, (byte) 0);
        N.h(ekaVar2, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) uv5Var.H);
    }

    public final void y0() {
        int u0;
        Drawable drawable;
        int u02;
        int i = this.e1;
        ey0 ey0Var = this.c;
        if (i >= 0 && (drawable = this.t0) != null && this.f1 != null && drawable.getColorFilter() == this.f1 && (u02 = eve.u0(this.e1, this.K0)) != this.d1) {
            Drawable drawable2 = this.t0;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            this.f1 = porterDuffColorFilter;
            drawable2.setColorFilter(porterDuffColorFilter);
            this.d1 = u02;
            if (ey0Var != null) {
                ey0Var.invalidate();
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        int i2 = this.c1;
        if (i2 < 0 || this.H0 >= 0 || this.g1 != this.I0 || (u0 = eve.u0(i2, this.K0)) == this.I0) {
            return;
        }
        this.I0 = u0;
        this.g1 = u0;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
        boolean z = ((double) pm.B(u0)) > 0.721d;
        if (this.i1 != null) {
            pm.o3(ey0Var, z);
        } else {
            pm.t3(this, u0, false, null);
            pm.n3(this, z);
        }
    }

    public boolean z() {
        return this.e0;
    }

    public void X() {
    }

    public void Y() {
    }

    public void b0() {
    }

    public void h0() {
    }

    public void i0() {
    }

    public void j0() {
    }

    public void l0() {
    }

    public void S(Canvas canvas) {
    }

    public mbg V(mbg mbgVar) {
        return mbgVar;
    }

    public void W(Configuration configuration) {
    }

    @Override // sh0
    public final void b(boolean z) {
    }

    @Override // sh0
    public final void h(int i) {
    }

    public void x(HashSet hashSet) {
    }

    public void y(ArrayList arrayList, boolean z) {
    }

    public ny0(Context context, boolean z) {
        this(1, (ave) null, context, z);
    }

    public ny0(ave aveVar, Context context, boolean z, boolean z2) {
        this(z2 ? 2 : 1, aveVar, context, z);
    }
}
