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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ce extends Dialog implements Drawable.Callback, nu7 {
    public static final /* synthetic */ int k1 = 0;
    public final Rect A0;
    public final float B0;
    public r45 C0;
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
    public final ed J0;
    public DialogInterface.OnCancelListener K;
    public final ed K0;
    public ce L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public xkc P;
    public final ewb P0;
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
    public qf0 X0;
    public int Y;
    public od Y0;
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
    public fx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public xxa f;
    public ewb f0;
    public boolean f1;
    public final byte g0;
    public be g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final yd j1;
    public boolean k0;
    public ca9 l0;
    public CharSequence m0;
    public fx3 n;
    public ud n0;
    public String o0;
    public ud p0;
    public String q0;
    public FrameLayout r;
    public kq9 r0;
    public FrameLayout s;
    public String s0;
    public ud t0;
    public ViewGroup u0;
    public fa6 v0;
    public id w;
    public TextView w0;
    public LinearLayout x;
    public u66 x0;
    public nd y;
    public boolean y0;
    public final Drawable z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ce(int i, ewb ewbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = jwb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = true;
        this.D0 = new Matrix();
        byte b = 0;
        this.J0 = new ed(this, b);
        this.K0 = new ed(this, 1 == true ? 1 : 0);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.h1 = true;
        this.i1 = true;
        this.j1 = new yd(this, b);
        this.P0 = jwb.b1(ewbVar);
        this.g0 = i;
        int i2 = jwb.h5;
        this.Z0 = i2;
        int f = f(i2);
        this.S0 = f;
        Object[] objArr = am.B(f) < 0.721f;
        this.R0 = uma.o() >= 2 && (Build.VERSION.SDK_INT < 31 || ae6.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.A0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = j10.e(context, R.drawable.popup_fixed_alert4);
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
            am.g3(new ed(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        be beVar = this.g1;
        if (beVar != null) {
            beVar.b = false;
            am.r(beVar.f);
            beVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        am.r(this.K0);
        r45 r45Var = this.C0;
        if (r45Var != null) {
            Bitmap bitmap = r45Var.d;
            r45Var.b(null);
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

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fx3 fx3Var;
        if (i != ru7.n4 || (fx3Var = this.n) == null) {
            return;
        }
        fx3Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        xkc xkcVar = this.P;
        Object[] objArr = 0;
        if (xkcVar != null) {
            this.P = null;
            xkcVar.a(new ed(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.f1) {
            return;
        }
        this.f1 = true;
        ru7.e().n(this, ru7.n4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        ce ceVar = this.L;
        if (ceVar != null) {
            ceVar.dismiss();
        }
        be beVar = this.g1;
        if (beVar != null) {
            ce ceVar2 = beVar.j;
            if (beVar.i && ceVar2.Y0 != null && super.isShowing()) {
                Window window = ceVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = am.X(ceVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    beVar.b();
                    beVar.b = true;
                    beVar.e++;
                    beVar.c = false;
                    beVar.d = Build.VERSION.SDK_INT < 30 || !ksa.y(peekDecorView, new c1(beVar, (byte) 10));
                    AnimatorSet d = beVar.d(0.9f, 0.0f, beVar.e());
                    beVar.a = d;
                    d.addListener(new v5(beVar, d, (byte) 3));
                    d.start();
                    ed edVar = beVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(ceVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    am.g3(edVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        be beVar = this.g1;
        return (beVar != null && beVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        be beVar = this.g1;
        return (beVar != null && beVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(am.R1() ? am.Q1() ? am.M(446.0f) : am.M(496.0f) : am.M(356.0f), (am.q.x - am.M(48.0f)) - (this.T0 << 1));
        Rect rect = this.A0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return jwb.w0(i, this.P0);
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
        od odVar = new od(this, getContext());
        this.Y0 = odVar;
        odVar.setOrientation(1);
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
            od odVar2 = this.Y0;
            int M = am.M(8.0f);
            float M2 = am.M(20.0f);
            rj rjVar = gqc.a;
            odVar2.setOutlineProvider(new eqc(M, M2));
            this.Y0.setClipToOutline(true);
        }
        be beVar = this.g1;
        if (beVar != null) {
            beVar.b();
        }
        be xdVar = this.V0 ? new xd(this) : new rd(this);
        this.g1 = xdVar;
        View f8 = xdVar.f();
        if (z) {
            this.g1.o(f8);
        }
        Object[] objArr = (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) ? false : true;
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.Y0.addView(this.W, b1f.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            ca9 ca9Var = new ca9(getContext());
            this.l0 = ca9Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                ca9Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof iz) {
                    iz izVar = (iz) drawable2;
                    this.l0.addOnAttachStateChangeListener(new hd(izVar, b2));
                    izVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    ca9Var.setImageResource(i);
                } else {
                    ca9Var.setAutoRepeat(this.Q0);
                    ca9 ca9Var2 = this.l0;
                    int i2 = this.Y;
                    byte b3 = this.Z;
                    ca9Var2.f(i2, b3, b3, null);
                    if (this.a0 != null) {
                        z99 animatedDrawable = this.l0.getAnimatedDrawable();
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
                        ca9 ca9Var3 = this.l0;
                        if (i3 >= 0) {
                            hxb.B(ca9Var3, jwb.c0(am.M(10.0f), 0, this.d0), hxb.M(this.e0), this.f0);
                        } else {
                            ca9Var3.setBackground(jwb.c0(am.M(10.0f), 0, this.d0));
                        }
                    } else {
                        this.l0.setBackground(new zd(this.l0, this.d0, am.M(52.0f) + this.Z, this.e0, this.f0));
                        this.b0 = (short) 92;
                    }
                    z2 = this.X;
                    ca9 ca9Var4 = this.l0;
                    if (z2) {
                        ca9Var4.setTranslationY(0.0f);
                    } else {
                        ca9Var4.setTranslationY(am.M(f2));
                    }
                    this.l0.setPadding(0, 0, 0, 0);
                    this.Y0.addView(this.l0, b1f.t(-1, this.b0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
            }
            z2 = this.X;
            ca9 ca9Var42 = this.l0;
            if (z2) {
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.Y0.addView(this.l0, b1f.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        if (this.S != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.Y0.addView(frameLayout, b1f.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            xxa xxaVar = new xxa(null, getContext(), false);
            this.f = xxaVar;
            ru7.i(xxaVar);
            xxa xxaVar2 = this.f;
            xxaVar2.s = (byte) 3;
            xxaVar2.setText(this.S);
            xxa xxaVar3 = this.f;
            int f9 = f(jwb.j5);
            this.c1 = f9;
            xxaVar3.setTextColor(f9);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(am.o());
            this.f.setGravity((this.X ? 1 : jh6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            xxa xxaVar4 = this.f;
            boolean z4 = this.X;
            frameLayout2.addView(xxaVar4, b1f.d(-2, -2.0f, (z4 ? 1 : jh6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.T;
        yd ydVar = this.j1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            hxb.X(this.h, jwb.J5, ydVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((jh6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.Y0.addView(this.h, b1f.t(-2, -2, (jh6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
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
            id idVar = new id(this, getContext(), b2);
            this.w = idVar;
            idVar.setVerticalScrollBarEnabled(false);
            am.x3(this.w, f(jwb.A5));
            this.Y0.addView(this.w, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        fx3 fx3Var = new fx3(getContext());
        this.n = fx3Var;
        ru7.i(fx3Var);
        fx3 fx3Var2 = this.n;
        int f10 = f(this.X ? jwb.y6 : jwb.j5);
        this.d1 = f10;
        fx3Var2.setTextColor(f10);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new wl(b2));
        hxb.G(this.n, jwb.k5, ydVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : jh6.a0 ? 5 : 3) | 48);
        ewb ewbVar = this.P0;
        if (b == 2) {
            this.Y0.addView(this.n, b1f.t(-2, -2, (jh6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            fa6 fa6Var = new fa6(getContext());
            this.v0 = fa6Var;
            fa6Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(f(jwb.F5));
            this.v0.setBackColor(f(jwb.G5));
            this.Y0.addView(this.v0, b1f.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(am.o());
            this.w0.setGravity((jh6.a0 ? 5 : 3) | 48);
            hxb.X(this.w0, jwb.q5, ydVar);
            this.w0.setTextSize(1, 14.0f);
            this.Y0.addView(this.w0, b1f.t(-2, -2, (jh6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = jwb.M5;
            this.Z0 = i4;
            this.S0 = f(i4);
            if (!this.R0) {
                this.r.setBackgroundDrawable(jwb.b0(am.M(18.0f), this.S0));
            }
            this.Y0.addView(this.r, b1f.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), ewbVar);
            radialProgressView.setSize(am.M(32.0f));
            radialProgressView.setProgressColor(f(jwb.N5));
            this.r.addView(radialProgressView, b1f.e(86, 86, 17));
        } else {
            fx3 fx3Var3 = this.d;
            if (fx3Var3 != null) {
                this.x.addView(fx3Var3, b1f.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, b1f.t(-2, -2, (this.X ? 1 : jh6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, b1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        fx3 fx3Var4 = this.n;
        if (isEmpty) {
            fx3Var4.setVisibility(8);
        } else {
            fx3Var4.setText(this.U);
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
                    ld ldVar = new ld(getContext(), ewbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    ldVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    ldVar.setTag(Integer.valueOf(i5));
                    this.L0.add(ldVar);
                    this.x.addView(ldVar, b1f.o(-1, 50));
                    ldVar.setOnClickListener(new k1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, b1f.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.G0) {
                TextPaint textPaint = new TextPaint();
                gp9.p(textPaint, am.M(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + am.M(24.0f) + f3) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += am.M(f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + am.M(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += am.M(f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + am.M(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += am.M(f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + am.M(24.0f) + measureText);
                }
                if (measureText > am.q.x - am.M(64.0f)) {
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
                this.u0 = new jd(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.u0;
            if (textView4 != null) {
                viewGroup.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(f5));
                this.u0.setTranslationY(-am.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(am.M(f), am.M(f), am.M(f), am.M(f));
            }
            this.Y0.addView(this.u0, b1f.o(-1, this.I0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-am.M(f));
            }
            if (this.m0 != null) {
                kd kdVar = new kd(getContext(), b2);
                kdVar.setMinWidth(am.M(f6));
                kdVar.setTag(-1);
                kdVar.setTextSize(1, 16.0f);
                hxb.X(kdVar, this.J, ydVar);
                kdVar.setGravity(17);
                kdVar.setTypeface(am.o());
                kdVar.setText(this.m0);
                f7 = 6.0f;
                kdVar.setBackground(jwb.I0(am.M(f4), f(this.J)));
                kdVar.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                boolean z5 = this.G0;
                ViewGroup viewGroup2 = this.u0;
                if (z5) {
                    viewGroup2.addView(kdVar, b1f.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(kdVar, b1f.e(-2, 40, 53));
                }
                kdVar.setOnClickListener(new t(this, kdVar, (byte) 8));
            } else {
                f7 = 6.0f;
            }
            if (this.o0 != null) {
                kd kdVar2 = new kd(getContext(), 1 == true ? 1 : 0);
                kdVar2.setMinWidth(am.M(f6));
                kdVar2.setTag(-2);
                kdVar2.setTextSize(1, 16.0f);
                hxb.X(kdVar2, this.J, ydVar);
                kdVar2.setGravity(17);
                kdVar2.setTypeface(am.o());
                kdVar2.setEllipsize(TextUtils.TruncateAt.END);
                kdVar2.setSingleLine(true);
                kdVar2.setText(this.o0.toString());
                kdVar2.setBackground(jwb.I0(am.M(f4), f(this.J)));
                kdVar2.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                boolean z6 = this.G0;
                ViewGroup viewGroup3 = this.u0;
                if (z6) {
                    viewGroup3.addView(kdVar2, 0, b1f.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(kdVar2, b1f.e(-2, 40, 53));
                }
                kdVar2.setOnClickListener(new t(this, kdVar2, (byte) 9));
            }
            if (this.s0 != null) {
                kd kdVar3 = new kd(getContext(), (byte) 2);
                kdVar3.setMinWidth(am.M(f6));
                kdVar3.setTag(-3);
                kdVar3.setTextSize(1, 16.0f);
                hxb.X(kdVar3, this.J, ydVar);
                kdVar3.setGravity(17);
                kdVar3.setTypeface(am.o());
                kdVar3.setEllipsize(TextUtils.TruncateAt.END);
                kdVar3.setSingleLine(true);
                kdVar3.setText(this.s0.toString());
                kdVar3.setBackground(jwb.I0(am.M(f4), f(this.J)));
                kdVar3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                boolean z7 = this.G0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(kdVar3, 1, b1f.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(kdVar3, b1f.e(-2, 40, 51));
                }
                kdVar3.setOnClickListener(new t(this, kdVar3, (byte) 10));
            }
            if (this.q0 != null) {
                kd kdVar4 = new kd(getContext(), (byte) 3);
                kdVar4.setMinWidth(am.M(f6));
                kdVar4.setTag(-4);
                kdVar4.setTextSize(1, 16.0f);
                hxb.X(kdVar4, this.J, ydVar);
                kdVar4.setGravity(17);
                kdVar4.setTypeface(am.o());
                kdVar4.setEllipsize(TextUtils.TruncateAt.END);
                kdVar4.setSingleLine(true);
                kdVar4.setText(this.q0.toString());
                kdVar4.setBackground(jwb.I0(am.M(f4), f(this.J)));
                kdVar4.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                boolean z8 = this.G0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(kdVar4, 0, b1f.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(kdVar4, b1f.e(-2, 40, 53));
                }
                kdVar4.setOnClickListener(new t(this, kdVar4, (byte) 11));
            }
            if (this.G0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = am.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.g1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.M = am.q.x;
        this.g1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.y0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.R0) {
            r45 r45Var = this.C0;
            if (r45Var != null) {
                Bitmap bitmap = r45Var.d;
                rm0Var = null;
                r45Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.C0 = null;
            } else {
                rm0Var = null;
            }
            this.E0 = rm0Var;
            am.m2(new rg2(this, (byte) 2), f);
        }
        window.setAttributes(layoutParams);
        return f8;
    }

    public final u11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.k0 = false;
        }
        fd fdVar = new fd(d, (byte) 0);
        pf7 pf7Var = new pf7((Object) this, (Object) d, z, (byte) 4);
        u11 u11Var = new u11();
        u11Var.a = fdVar;
        u11Var.c = pf7Var;
        return u11Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, this.j1);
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
        be beVar = this.g1;
        return beVar == null || !beVar.b;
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? ru7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            lf4.g(e, true);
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
                ld ldVar = (ld) arrayList.get(i);
                ldVar.a.setTextColor(i2);
                ldVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            fx3 fx3Var = this.n;
            if (isEmpty) {
                fx3Var.setVisibility(8);
            } else {
                fx3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.h0 = i;
        fa6 fa6Var = this.v0;
        if (fa6Var != null) {
            fa6Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        u66 u66Var = this.x0;
        if (u66Var != null) {
            u66Var.p(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        ru7.e().b(this, ru7.n4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        be beVar = this.g1;
        if (beVar != null) {
            beVar.k(z);
        }
    }

    public final void p(int i) {
        this.e1 = true;
        xxa xxaVar = this.f;
        if (xxaVar != null) {
            xxaVar.setTextColor(i);
        }
        fx3 fx3Var = this.n;
        if (fx3Var != null) {
            fx3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = jh6.M0(2131744408, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744409, null);
            alertDialog$Builder.j(jh6.M0(2131742784, null), null);
            alertDialog$Builder.g(jh6.M0(2131744417, null), new gd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ed edVar = this.K0;
        am.r(edVar);
        am.g3(edVar, j);
    }

    public final void s() {
        ca9 ca9Var;
        int w0;
        if (this.e0 < 0 || this.a0 == null || (ca9Var = this.l0) == null || ca9Var.getAnimatedDrawable() == null || (w0 = jwb.w0(this.e0, this.f0)) == this.a1) {
            return;
        }
        z99 animatedDrawable = this.l0.getAnimatedDrawable();
        for (Map.Entry entry : this.a0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                entry.setValue(Integer.valueOf(w0));
                animatedDrawable.M(w0, (String) entry.getKey());
            }
        }
        this.a1 = w0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        id idVar = this.w;
        if (idVar != null) {
            idVar.postDelayed(runnable, j);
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
        xxa xxaVar = this.f;
        if (xxaVar != null) {
            xxaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (am.N1(getContext())) {
            this.f1 = false;
            super.show();
            be beVar = this.g1;
            if (beVar != null) {
                ce ceVar = beVar.j;
                if (beVar.i && ceVar.Y0 != null) {
                    boolean z = beVar.b;
                    beVar.b = false;
                    byte b = 1;
                    beVar.e++;
                    am.r(beVar.f);
                    beVar.b();
                    if (!z) {
                        if (beVar.m()) {
                            ceVar.Y0.setScaleX(0.9f);
                            ceVar.Y0.setScaleY(0.9f);
                        }
                        View j = beVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        beVar.i().setAlpha(0.0f);
                    }
                    Window window = ceVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = beVar.d(1.0f, 1.0f, null);
                        beVar.a = d;
                        d.start();
                        beVar.q();
                    } else {
                        beVar.g = peekDecorView;
                        beVar.h = new md(beVar, b);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(beVar.h);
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
        id idVar = this.w;
        if (idVar != null) {
            idVar.removeCallbacks(runnable);
        }
    }

    public ce(Context context) {
        this(3, null, context);
    }
}
