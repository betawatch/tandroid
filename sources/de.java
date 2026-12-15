// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class de extends Dialog implements Drawable.Callback, kv7 {
    public static final /* synthetic */ int k1 = 0;
    public final Rect A0;
    public final float B0;
    public f55 C0;
    public final Matrix D0;
    public final BitmapDrawable[] E;
    public rm0 E0;
    public final boolean[] F;
    public boolean F0;
    public final AnimatorSet[] G;
    public boolean G0;
    public byte H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public int J;
    public final fd J0;
    public DialogInterface.OnCancelListener K;
    public final fd K0;
    public de L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public qmc P;
    public final rxb P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public boolean R0;
    public CharSequence S;
    public int S0;
    public String T;
    public int T0;
    public CharSequence U;
    public long U0;
    public int V;
    public boolean V0;
    public View W;
    public FrameLayout W0;
    public boolean X;
    public rf0 X0;
    public int Y;
    public pd Y0;
    public byte Z;
    public int Z0;
    public int a;
    public HashMap a0;
    public int a1;
    public View b;
    public short b0;
    public int b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public tx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public hza f;
    public rxb f0;
    public boolean f1;
    public final byte g0;
    public ce g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final zd j1;
    public boolean k0;
    public db9 l0;
    public CharSequence m0;
    public tx3 n;
    public vd n0;
    public String o0;
    public vd p0;
    public String q0;
    public FrameLayout r;
    public or9 r0;
    public FrameLayout s;
    public String s0;
    public vd t0;
    public ViewGroup u0;
    public bb6 v0;
    public jd w;
    public TextView w0;
    public LinearLayout x;
    public q76 x0;
    public od y;
    public boolean y0;
    public final Drawable z0;

    /* JADX WARN: Multi-variable type inference failed */
    public de(int i, rxb rxbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = vxb.B5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = true;
        this.D0 = new Matrix();
        byte b = 0;
        this.J0 = new fd(this, b);
        this.K0 = new fd(this, 1 == true ? 1 : 0);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.h1 = true;
        this.i1 = true;
        this.j1 = new zd(this, b);
        this.P0 = vxb.a1(rxbVar);
        this.g0 = i;
        int i2 = vxb.b5;
        this.Z0 = i2;
        int f = f(i2);
        this.S0 = f;
        Object[] objArr = bm.B(f) < 0.721f;
        this.R0 = doa.o() >= 2 && (Build.VERSION.SDK_INT < 31 || we6.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.A0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = o40.e(context, R.drawable.popup_fixed_alert4);
            this.z0 = e;
            this.B0 = i == 3 ? 0.55f : objArr != false ? 0.8f : 0.985f;
            e.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.I = i == 3;
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public final void b(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.U0;
        if (currentTimeMillis < j) {
            bm.g3(new fd(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        ce ceVar = this.g1;
        if (ceVar != null) {
            ceVar.b = false;
            bm.r(ceVar.f);
            ceVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        bm.r(this.K0);
        f55 f55Var = this.C0;
        if (f55Var != null) {
            Bitmap bitmap = f55Var.f;
            f55Var.c(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.C0 = null;
        }
        this.E0 = null;
    }

    public final View d(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tx3 tx3Var;
        if (i != ov7.n4 || (tx3Var = this.n) == null) {
            return;
        }
        tx3Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        qmc qmcVar = this.P;
        Object[] objArr = 0;
        if (qmcVar != null) {
            this.P = null;
            qmcVar.a(new fd(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.f1) {
            return;
        }
        this.f1 = true;
        ov7.e().n(this, ov7.n4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        de deVar = this.L;
        if (deVar != null) {
            deVar.dismiss();
        }
        ce ceVar = this.g1;
        if (ceVar != null) {
            de deVar2 = ceVar.j;
            if (ceVar.i && deVar2.Y0 != null && super.isShowing()) {
                Window window = deVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = bm.X(deVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    ceVar.b();
                    ceVar.b = true;
                    ceVar.e++;
                    ceVar.c = false;
                    ceVar.d = Build.VERSION.SDK_INT < 30 || !tta.y(peekDecorView, new c1(ceVar, (byte) 10));
                    AnimatorSet d = ceVar.d(0.9f, 0.0f, ceVar.e());
                    ceVar.a = d;
                    d.addListener(new v5((Object) ceVar, (Object) d, (byte) 3));
                    d.start();
                    fd fdVar = ceVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(deVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    bm.g3(fdVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ce ceVar = this.g1;
        return (ceVar != null && ceVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ce ceVar = this.g1;
        return (ceVar != null && ceVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(bm.R1() ? bm.Q1() ? bm.M(446.0f) : bm.M(496.0f) : bm.M(356.0f), (bm.q.x - bm.M(48.0f)) - (this.T0 << 1));
        Rect rect = this.A0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return vxb.u0(i, this.P0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View g(boolean z) {
        float f;
        float f2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        rm0 rm0Var;
        float f6;
        float f7;
        pd pdVar = new pd(this, getContext());
        this.Y0 = pdVar;
        pdVar.setOrientation(1);
        boolean z3 = this.R0;
        byte b = this.g0;
        byte b2 = 0;
        if ((z3 || b == 3) && b != 2) {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            if (this.R0) {
                this.Y0.setWillNotDraw(false);
            }
        } else {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            this.Y0.setBackground(this.z0);
            pd pdVar2 = this.Y0;
            int M = bm.M(8.0f);
            float M2 = bm.M(20.0f);
            sj sjVar = zrc.a;
            pdVar2.setOutlineProvider(new xrc(M, M2));
            this.Y0.setClipToOutline(true);
        }
        ce ceVar = this.g1;
        if (ceVar != null) {
            ceVar.b();
        }
        ce ydVar = this.V0 ? new yd(this) : new sd(this);
        this.g1 = ydVar;
        View f8 = ydVar.f();
        if (z) {
            this.g1.o(f8);
        }
        Object[] objArr = (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) ? false : true;
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.Y0.addView(this.W, x2f.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            db9 db9Var = new db9(getContext());
            this.l0 = db9Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                db9Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof jz) {
                    jz jzVar = (jz) drawable2;
                    this.l0.addOnAttachStateChangeListener(new id(jzVar, b2));
                    jzVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    db9Var.setImageResource(i);
                } else {
                    db9Var.setAutoRepeat(this.Q0);
                    db9 db9Var2 = this.l0;
                    int i2 = this.Y;
                    byte b3 = this.Z;
                    db9Var2.f(i2, b3, b3, null);
                    if (this.a0 != null) {
                        ab9 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.C();
                        }
                        f2 = 16.0f;
                        this.a1 = this.d0;
                    } else {
                        f2 = 16.0f;
                    }
                    this.l0.d();
                    this.l0.setScaleType(ImageView.ScaleType.CENTER);
                    if (this.X) {
                        int i3 = this.e0;
                        db9 db9Var3 = this.l0;
                        if (i3 >= 0) {
                            xyb.B(db9Var3, vxb.Z(bm.M(10.0f), 0, this.d0), xyb.M(this.e0), this.f0);
                        } else {
                            db9Var3.setBackground(vxb.Z(bm.M(10.0f), 0, this.d0));
                        }
                    } else {
                        this.l0.setBackground(new ae(this.l0, this.d0, bm.M(52.0f) + this.Z, this.e0, this.f0));
                        this.b0 = (short) 92;
                    }
                    z2 = this.X;
                    db9 db9Var4 = this.l0;
                    if (z2) {
                        db9Var4.setTranslationY(0.0f);
                    } else {
                        db9Var4.setTranslationY(bm.M(f2));
                    }
                    this.l0.setPadding(0, 0, 0, 0);
                    this.Y0.addView(this.l0, x2f.t(-1, this.b0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
            }
            z2 = this.X;
            db9 db9Var42 = this.l0;
            if (z2) {
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.Y0.addView(this.l0, x2f.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        if (this.S != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.Y0.addView(frameLayout, x2f.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            hza hzaVar = new hza(null, getContext(), false);
            this.f = hzaVar;
            ov7.i(hzaVar);
            hza hzaVar2 = this.f;
            hzaVar2.s = (byte) 3;
            hzaVar2.setText(this.S);
            hza hzaVar3 = this.f;
            int f9 = f(vxb.d5);
            this.c1 = f9;
            hzaVar3.setTextColor(f9);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(bm.o());
            this.f.setGravity((this.X ? 1 : fi6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            hza hzaVar4 = this.f;
            boolean z4 = this.X;
            frameLayout2.addView(hzaVar4, x2f.d(-2, -2.0f, (z4 ? 1 : fi6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.T;
        zd zdVar = this.j1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            xyb.X(this.h, vxb.D5, zdVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((fi6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.Y0.addView(this.h, x2f.t(-2, -2, (fi6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
        } else {
            f4 = 20.0f;
            f5 = 4.0f;
        }
        if (b == 0) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow).mutate();
            BitmapDrawable[] bitmapDrawableArr = this.E;
            bitmapDrawableArr[0] = bitmapDrawable;
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow_reverse).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            jd jdVar = new jd(this, getContext(), b2);
            this.w = jdVar;
            jdVar.setVerticalScrollBarEnabled(false);
            bm.x3(this.w, f(vxb.u5));
            this.Y0.addView(this.w, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        tx3 tx3Var = new tx3(getContext());
        this.n = tx3Var;
        ov7.i(tx3Var);
        tx3 tx3Var2 = this.n;
        int f10 = f(this.X ? vxb.s6 : vxb.d5);
        this.d1 = f10;
        tx3Var2.setTextColor(f10);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new xl(b2));
        xyb.G(this.n, vxb.e5, zdVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : fi6.a0 ? 5 : 3) | 48);
        rxb rxbVar = this.P0;
        if (b == 2) {
            this.Y0.addView(this.n, x2f.t(-2, -2, (fi6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            bb6 bb6Var = new bb6(getContext());
            this.v0 = bb6Var;
            bb6Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(f(vxb.z5));
            this.v0.setBackColor(f(vxb.A5));
            this.Y0.addView(this.v0, x2f.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(bm.o());
            this.w0.setGravity((fi6.a0 ? 5 : 3) | 48);
            xyb.X(this.w0, vxb.k5, zdVar);
            this.w0.setTextSize(1, 14.0f);
            this.Y0.addView(this.w0, x2f.t(-2, -2, (fi6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = vxb.G5;
            this.Z0 = i4;
            this.S0 = f(i4);
            if (!this.R0) {
                this.r.setBackgroundDrawable(vxb.Y(bm.M(18.0f), this.S0));
            }
            this.Y0.addView(this.r, x2f.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), rxbVar);
            radialProgressView.setSize(bm.M(32.0f));
            radialProgressView.setProgressColor(f(vxb.H5));
            this.r.addView(radialProgressView, x2f.e(86, 86, 17));
        } else {
            tx3 tx3Var3 = this.d;
            if (tx3Var3 != null) {
                this.x.addView(tx3Var3, x2f.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, x2f.t(-2, -2, (this.X ? 1 : fi6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, x2f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        tx3 tx3Var4 = this.n;
        if (isEmpty) {
            tx3Var4.setVisibility(8);
        } else {
            tx3Var4.setText(this.U);
            this.n.setVisibility(0);
        }
        byte b4 = 7;
        if (this.Q != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.Q;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    md mdVar = new md(getContext(), rxbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    mdVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    mdVar.setTag(Integer.valueOf(i5));
                    this.L0.add(mdVar);
                    this.x.addView(mdVar, x2f.o(-1, 50));
                    mdVar.setOnClickListener(new k1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, x2f.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.G0) {
                TextPaint textPaint = new TextPaint();
                ms9.o(textPaint, bm.M(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + bm.M(24.0f) + f3) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += bm.M(f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + bm.M(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += bm.M(f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + bm.M(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += bm.M(f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + bm.M(24.0f) + measureText);
                }
                if (measureText > bm.q.x - bm.M(64.0f)) {
                    if (!this.H0 || this.m0 == null || this.o0 == null || this.q0 == null || this.s0 == null) {
                        this.G0 = true;
                    } else {
                        this.I0 = true;
                    }
                }
            }
            if (this.G0) {
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                this.u0 = linearLayout2;
            } else {
                this.u0 = new kd(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.u0;
            if (textView4 != null) {
                viewGroup.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(f5));
                this.u0.setTranslationY(-bm.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
            }
            this.Y0.addView(this.u0, x2f.o(-1, this.I0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-bm.M(f));
            }
            if (this.m0 != null) {
                ld ldVar = new ld(getContext(), b2);
                ldVar.setMinWidth(bm.M(f6));
                ldVar.setTag(-1);
                ldVar.setTextSize(1, 16.0f);
                xyb.X(ldVar, this.J, zdVar);
                ldVar.setGravity(17);
                ldVar.setTypeface(bm.o());
                ldVar.setText(this.m0);
                f7 = 6.0f;
                ldVar.setBackground(vxb.G0(bm.M(f4), f(this.J)));
                ldVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                boolean z5 = this.G0;
                ViewGroup viewGroup2 = this.u0;
                if (z5) {
                    viewGroup2.addView(ldVar, x2f.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(ldVar, x2f.e(-2, 40, 53));
                }
                ldVar.setOnClickListener(new t(this, ldVar, (byte) 8));
            } else {
                f7 = 6.0f;
            }
            if (this.o0 != null) {
                ld ldVar2 = new ld(getContext(), 1 == true ? 1 : 0);
                ldVar2.setMinWidth(bm.M(f6));
                ldVar2.setTag(-2);
                ldVar2.setTextSize(1, 16.0f);
                xyb.X(ldVar2, this.J, zdVar);
                ldVar2.setGravity(17);
                ldVar2.setTypeface(bm.o());
                ldVar2.setEllipsize(TextUtils.TruncateAt.END);
                ldVar2.setSingleLine(true);
                ldVar2.setText(this.o0.toString());
                ldVar2.setBackground(vxb.G0(bm.M(f4), f(this.J)));
                ldVar2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                boolean z6 = this.G0;
                ViewGroup viewGroup3 = this.u0;
                if (z6) {
                    viewGroup3.addView(ldVar2, 0, x2f.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(ldVar2, x2f.e(-2, 40, 53));
                }
                ldVar2.setOnClickListener(new t(this, ldVar2, (byte) 9));
            }
            if (this.s0 != null) {
                ld ldVar3 = new ld(getContext(), (byte) 2);
                ldVar3.setMinWidth(bm.M(f6));
                ldVar3.setTag(-3);
                ldVar3.setTextSize(1, 16.0f);
                xyb.X(ldVar3, this.J, zdVar);
                ldVar3.setGravity(17);
                ldVar3.setTypeface(bm.o());
                ldVar3.setEllipsize(TextUtils.TruncateAt.END);
                ldVar3.setSingleLine(true);
                ldVar3.setText(this.s0.toString());
                ldVar3.setBackground(vxb.G0(bm.M(f4), f(this.J)));
                ldVar3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                boolean z7 = this.G0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(ldVar3, 1, x2f.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(ldVar3, x2f.e(-2, 40, 51));
                }
                ldVar3.setOnClickListener(new t(this, ldVar3, (byte) 10));
            }
            if (this.q0 != null) {
                ld ldVar4 = new ld(getContext(), (byte) 3);
                ldVar4.setMinWidth(bm.M(f6));
                ldVar4.setTag(-4);
                ldVar4.setTextSize(1, 16.0f);
                xyb.X(ldVar4, this.J, zdVar);
                ldVar4.setGravity(17);
                ldVar4.setTypeface(bm.o());
                ldVar4.setEllipsize(TextUtils.TruncateAt.END);
                ldVar4.setSingleLine(true);
                ldVar4.setText(this.q0.toString());
                ldVar4.setBackground(vxb.G0(bm.M(f4), f(this.J)));
                ldVar4.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                boolean z8 = this.G0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(ldVar4, 0, x2f.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(ldVar4, x2f.e(-2, 40, 53));
                }
                ldVar4.setOnClickListener(new t(this, ldVar4, (byte) 11));
            }
            if (this.G0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = bm.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.g1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.M = bm.q.x;
        this.g1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.y0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.R0) {
            f55 f55Var = this.C0;
            if (f55Var != null) {
                Bitmap bitmap = f55Var.f;
                rm0Var = null;
                f55Var.c(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.C0 = null;
            } else {
                rm0Var = null;
            }
            this.E0 = rm0Var;
            bm.m2(new ah2(this, (byte) 2), f);
        }
        window.setAttributes(layoutParams);
        return f8;
    }

    public final u11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.k0 = false;
        }
        gd gdVar = new gd(d, (byte) 0);
        mg7 mg7Var = new mg7((Object) this, (Object) d, z, (byte) 4);
        u11 u11Var = new u11();
        u11Var.a = gdVar;
        u11Var.c = mg7Var;
        return u11Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, this.j1);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        if (!super.isShowing()) {
            return false;
        }
        ce ceVar = this.g1;
        return ceVar == null || !ceVar.b;
    }

    public final void j(int i, boolean z) {
        boolean[] zArr = this.F;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.G;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.E[i];
        byte b = 1;
        if (bitmapDrawable != null) {
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? ov7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void k(int i) {
        this.Z0 = -1;
        this.S0 = i;
        Drawable drawable = this.z0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
        }
        rm0 rm0Var = this.E0;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    public final void l(boolean z) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.F0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void m(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                md mdVar = (md) arrayList.get(i);
                mdVar.a.setTextColor(i2);
                mdVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            tx3 tx3Var = this.n;
            if (isEmpty) {
                tx3Var.setVisibility(8);
            } else {
                tx3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.h0 = i;
        bb6 bb6Var = this.v0;
        if (bb6Var != null) {
            bb6Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        q76 q76Var = this.x0;
        if (q76Var != null) {
            q76Var.o(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        ov7.e().b(this, ov7.n4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        ce ceVar = this.g1;
        if (ceVar != null) {
            ceVar.k(z);
        }
    }

    public final void p(int i) {
        this.e1 = true;
        hza hzaVar = this.f;
        if (hzaVar != null) {
            hzaVar.setTextColor(i);
        }
        tx3 tx3Var = this.n;
        if (tx3Var != null) {
            tx3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = fi6.M0(2131744392, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131744393, null);
            alertDialog$Builder.j(fi6.M0(2131742767, null), null);
            alertDialog$Builder.g(fi6.M0(2131744401, null), new hd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        fd fdVar = this.K0;
        bm.r(fdVar);
        bm.g3(fdVar, j);
    }

    public final void s() {
        db9 db9Var;
        int u0;
        if (this.e0 < 0 || this.a0 == null || (db9Var = this.l0) == null || db9Var.getAnimatedDrawable() == null || (u0 = vxb.u0(this.e0, this.f0)) == this.a1) {
            return;
        }
        ab9 animatedDrawable = this.l0.getAnimatedDrawable();
        for (Map.Entry entry : this.a0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                entry.setValue(Integer.valueOf(u0));
                animatedDrawable.M(u0, (String) entry.getKey());
            }
        }
        this.a1 = u0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        jd jdVar = this.w;
        if (jdVar != null) {
            jdVar.postDelayed(runnable, j);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.h1 = z;
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.i1 = z;
        if (z) {
            this.h1 = true;
        }
    }

    @Override // android.app.Dialog
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.K = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.S = charSequence;
        hza hzaVar = this.f;
        if (hzaVar != null) {
            hzaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (bm.N1(getContext())) {
            this.f1 = false;
            super.show();
            ce ceVar = this.g1;
            if (ceVar != null) {
                de deVar = ceVar.j;
                if (ceVar.i && deVar.Y0 != null) {
                    boolean z = ceVar.b;
                    ceVar.b = false;
                    byte b = 1;
                    ceVar.e++;
                    bm.r(ceVar.f);
                    ceVar.b();
                    if (!z) {
                        if (ceVar.m()) {
                            deVar.Y0.setScaleX(0.9f);
                            deVar.Y0.setScaleY(0.9f);
                        }
                        View j = ceVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        ceVar.i().setAlpha(0.0f);
                    }
                    Window window = deVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = ceVar.d(1.0f, 1.0f, null);
                        ceVar.a = d;
                        d.start();
                        ceVar.q();
                    } else {
                        ceVar.g = peekDecorView;
                        ceVar.h = new nd(ceVar, b);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(ceVar.h);
                    }
                }
            }
            FrameLayout frameLayout = this.r;
            if (frameLayout != null && this.g0 == 3) {
                frameLayout.setScaleX(0.0f);
                this.r.setScaleY(0.0f);
                this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
            }
            this.U0 = System.currentTimeMillis();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        jd jdVar = this.w;
        if (jdVar != null) {
            jdVar.removeCallbacks(runnable);
        }
    }

    public de(Context context) {
        this(3, null, context);
    }
}
