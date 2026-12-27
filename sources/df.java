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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class df extends Dialog implements Drawable.Callback, a38 {
    public static final /* synthetic */ int n1 = 0;
    public de6 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public ab5 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public eo0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final ge M0;
    public DialogInterface.OnCancelListener N;
    public final ge N0;
    public df O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public qhe S;
    public final krd S0;
    public CharSequence[] T;
    public boolean T0;
    public int[] U;
    public boolean U0;
    public CharSequence V;
    public int V0;
    public String W;
    public int W0;
    public CharSequence X;
    public long X0;
    public int Y;
    public boolean Y0;
    public View Z;
    public FrameLayout Z0;
    public int a;
    public boolean a0;
    public ah0 a1;
    public View b;
    public int b0;
    public qe b1;
    public TextView c;
    public byte c0;
    public int c1;
    public t14 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public x8b f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public krd i0;
    public boolean i1;
    public final byte j0;
    public cf j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final ze m1;
    public t14 n;
    public boolean n0;
    public tj9 o0;
    public CharSequence p0;
    public ve q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public ve s0;
    public String t0;
    public c0a u0;
    public String v0;
    public le w;
    public ve w0;
    public LinearLayout x;
    public ViewGroup x0;
    public pe y;
    public mh6 y0;
    public TextView z0;

    /* JADX WARN: Multi-variable type inference failed */
    public df(int i, krd krdVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.H = new BitmapDrawable[2];
        this.I = new boolean[2];
        this.J = new AnimatorSet[2];
        this.K = (byte) 12;
        this.M = ord.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        byte b = 0;
        this.M0 = new ge(this, b);
        this.N0 = new ge(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new ze(this, b);
        this.S0 = krdVar;
        this.j0 = i;
        int i2 = ord.b5;
        this.c1 = i2;
        int f = f(i2);
        this.V0 = f;
        Object[] objArr = an.B(f) < 0.721f;
        this.U0 = pxa.o() >= 2 && (Build.VERSION.SDK_INT < 31 || il6.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = w50.e(context, R.drawable.popup_fixed_alert4);
            this.C0 = e;
            this.E0 = i == 3 ? 0.55f : objArr != false ? 0.8f : 0.985f;
            e.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.L = i == 3;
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
        long currentTimeMillis = System.currentTimeMillis() - this.X0;
        if (currentTimeMillis < j) {
            an.i3(new ge(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        cf cfVar = this.j1;
        if (cfVar != null) {
            cfVar.b = false;
            an.r(cfVar.f);
            cfVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        an.r(this.N0);
        ab5 ab5Var = this.F0;
        if (ab5Var != null) {
            Bitmap bitmap = ab5Var.f;
            ab5Var.b(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.F0 = null;
        }
        this.H0 = null;
    }

    public final View d(int i) {
        ViewGroup viewGroup = this.x0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t14 t14Var;
        if (i != e38.r4 || (t14Var = this.n) == null) {
            return;
        }
        t14Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        qhe qheVar = this.S;
        Object[] objArr = 0;
        if (qheVar != null) {
            this.S = null;
            qheVar.a(new ge(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        e38.e().n(this, e38.r4);
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        df dfVar = this.O;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        cf cfVar = this.j1;
        if (cfVar != null) {
            df dfVar2 = cfVar.j;
            if (cfVar.i && dfVar2.b1 != null && super.isShowing()) {
                Window window = dfVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = an.X(dfVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    cfVar.b();
                    cfVar.b = true;
                    cfVar.e++;
                    cfVar.c = false;
                    cfVar.d = Build.VERSION.SDK_INT < 30 || !y2b.y(peekDecorView, new b1(cfVar, (byte) 12));
                    AnimatorSet d = cfVar.d(0.9f, 0.0f, cfVar.e());
                    cfVar.a = d;
                    d.addListener(new v5((Object) cfVar, (Object) d, (byte) 3));
                    d.start();
                    ge geVar = cfVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(dfVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    an.i3(geVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        cf cfVar = this.j1;
        return (cfVar != null && cfVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cf cfVar = this.j1;
        return (cfVar != null && cfVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(an.S1() ? an.R1() ? an.M(446.0f) : an.M(496.0f) : an.M(356.0f), (an.q.x - an.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return ord.u0(i, this.S0);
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
        eo0 eo0Var;
        float f6;
        float f7;
        float f8;
        qe qeVar = new qe(this, getContext());
        this.b1 = qeVar;
        qeVar.setOrientation(1);
        boolean z3 = this.U0;
        byte b = this.j0;
        byte b2 = 0;
        if ((z3 || b == 3) && b != 2) {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            if (this.U0) {
                this.b1.setWillNotDraw(false);
            }
        } else {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            this.b1.setBackground(this.C0);
            qe qeVar2 = this.b1;
            int M = an.M(8.0f);
            float M2 = an.M(20.0f);
            sk skVar = joe.a;
            qeVar2.setOutlineProvider(new hoe(M, M2));
            this.b1.setClipToOutline(true);
        }
        cf cfVar = this.j1;
        if (cfVar != null) {
            cfVar.b();
        }
        cf yeVar = this.Y0 ? new ye(this) : new se(this);
        this.j1 = yeVar;
        View f9 = yeVar.f();
        if (z) {
            this.j1.o(f9);
        }
        Object[] objArr = (this.p0 == null && this.r0 == null && this.t0 == null && this.v0 == null) ? false : true;
        if (this.Y == 0 && this.b0 == 0 && this.f0 == null) {
            View view = this.Z;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.b1.addView(this.Z, tzg.t(-1, this.e0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            tj9 tj9Var = new tj9(getContext());
            this.o0 = tj9Var;
            Drawable drawable = this.f0;
            if (drawable != null) {
                tj9Var.setImageDrawable(drawable);
                Drawable drawable2 = this.f0;
                if (drawable2 instanceof o00) {
                    o00 o00Var = (o00) drawable2;
                    this.o0.addOnAttachStateChangeListener(new ke(o00Var, b2));
                    o00Var.a(this.o0);
                }
            } else {
                int i = this.Y;
                if (i != 0) {
                    tj9Var.setImageResource(i);
                } else {
                    tj9Var.setAutoRepeat(this.T0);
                    tj9 tj9Var2 = this.o0;
                    int i2 = this.b0;
                    byte b3 = this.c0;
                    tj9Var2.f(i2, b3, b3, null);
                    if (this.d0 != null) {
                        qj9 animatedDrawable = this.o0.getAnimatedDrawable();
                        for (Map.Entry entry : this.d0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.C();
                        }
                        f2 = 16.0f;
                        this.d1 = this.g0;
                    } else {
                        f2 = 16.0f;
                    }
                    this.o0.d();
                    this.o0.setScaleType(ImageView.ScaleType.CENTER);
                    if (this.a0) {
                        int i3 = this.h0;
                        tj9 tj9Var3 = this.o0;
                        if (i3 >= 0) {
                            qsd.B(tj9Var3, ord.a0(an.M(10.0f), 0, this.g0), qsd.M(this.h0), this.i0);
                        } else {
                            tj9Var3.setBackground(ord.a0(an.M(10.0f), 0, this.g0));
                        }
                    } else {
                        this.o0.setBackground(new af(this.o0, this.g0, an.M(52.0f) + this.c0, this.h0, this.i0));
                        this.e0 = (short) 92;
                    }
                    z2 = this.a0;
                    tj9 tj9Var4 = this.o0;
                    if (z2) {
                        tj9Var4.setTranslationY(0.0f);
                    } else {
                        tj9Var4.setTranslationY(an.M(f2));
                    }
                    this.o0.setPadding(0, 0, 0, 0);
                    this.b1.addView(this.o0, tzg.t(-1, this.e0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.o0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.a0) {
            }
            z2 = this.a0;
            tj9 tj9Var42 = this.o0;
            if (z2) {
            }
            this.o0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.o0, tzg.t(-1, this.e0, 51, 0, 0, 0, 0));
        }
        if (this.V != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.b1.addView(frameLayout, tzg.t(-2, -2, this.a0 ? 1 : 0, 24, 0, 24, 0));
            x8b x8bVar = new x8b(null, getContext(), false);
            this.f = x8bVar;
            e38.i(x8bVar);
            x8b x8bVar2 = this.f;
            x8bVar2.s = (byte) 3;
            x8bVar2.setText(this.V);
            x8b x8bVar3 = this.f;
            int f10 = f(ord.d5);
            this.f1 = f10;
            x8bVar3.setTextColor(f10);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(an.o());
            this.f.setGravity((this.a0 ? 1 : qo6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            x8b x8bVar4 = this.f;
            boolean z4 = this.a0;
            frameLayout2.addView(x8bVar4, tzg.d(-2, -2.0f, (z4 ? 1 : qo6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.W != null ? 2 : this.T != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.W;
        ze zeVar = this.m1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.W);
            qsd.X(this.h, ord.D5, zeVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((qo6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.b1.addView(this.h, tzg.t(-2, -2, (qo6.a0 ? 5 : 3) | 48, 24, 0, 24, this.T != null ? 14 : 10));
        } else {
            f4 = 20.0f;
            f5 = 4.0f;
        }
        if (b == 0) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow).mutate();
            BitmapDrawable[] bitmapDrawableArr = this.H;
            bitmapDrawableArr[0] = bitmapDrawable;
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow_reverse).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            le leVar = new le(this, getContext(), b2);
            this.w = leVar;
            leVar.setVerticalScrollBarEnabled(false);
            an.z3(this.w, f(ord.u5));
            this.b1.addView(this.w, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        t14 t14Var = new t14(getContext());
        this.n = t14Var;
        e38.i(t14Var);
        t14 t14Var2 = this.n;
        int f11 = f(this.a0 ? ord.s6 : ord.d5);
        this.g1 = f11;
        t14Var2.setTextColor(f11);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new wm(b2));
        qsd.G(this.n, ord.e5, zeVar);
        if (!this.l0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.a0 ? 1 : qo6.a0 ? 5 : 3) | 48);
        krd krdVar = this.S0;
        if (b == 2) {
            this.b1.addView(this.n, tzg.t(-2, -2, (qo6.a0 ? 5 : 3) | 48, 24, this.V == null ? 19 : 0, 24, 20));
            mh6 mh6Var = new mh6(getContext());
            this.y0 = mh6Var;
            mh6Var.a(false, this.k0 / 100.0f);
            this.y0.setProgressColor(f(ord.z5));
            this.y0.setBackColor(f(ord.A5));
            this.b1.addView(this.y0, tzg.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.z0 = textView2;
            textView2.setTypeface(an.o());
            this.z0.setGravity((qo6.a0 ? 5 : 3) | 48);
            qsd.X(this.z0, ord.k5, zeVar);
            this.z0.setTextSize(1, 14.0f);
            this.b1.addView(this.z0, tzg.t(-2, -2, (qo6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = ord.G5;
            this.c1 = i4;
            this.V0 = f(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(ord.Z(an.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, tzg.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), krdVar);
            radialProgressView.setSize(an.M(32.0f));
            radialProgressView.setProgressColor(f(ord.H5));
            this.r.addView(radialProgressView, tzg.e(86, 86, 17));
        } else {
            t14 t14Var3 = this.d;
            if (t14Var3 != null) {
                this.x.addView(t14Var3, tzg.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, tzg.t(-2, -2, (this.a0 ? 1 : qo6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.T == null) ? (byte) 0 : this.K));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, tzg.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.X);
        t14 t14Var4 = this.n;
        byte b4 = 8;
        if (isEmpty) {
            t14Var4.setVisibility(8);
        } else {
            t14Var4.setText(this.X);
            this.n.setVisibility(0);
        }
        if (this.T != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.T;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    oe oeVar = new oe(getContext(), krdVar);
                    CharSequence charSequence = this.T[i5];
                    int[] iArr = this.U;
                    oeVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    oeVar.setTag(Integer.valueOf(i5));
                    this.O0.add(oeVar);
                    this.x.addView(oeVar, tzg.o(-1, 50));
                    oeVar.setOnClickListener(new j1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, tzg.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                de9.o(textPaint, an.M(16.0f));
                CharSequence charSequence2 = this.p0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + an.M(24.0f) + f3) : 0;
                if (this.r0 != null) {
                    if (measureText > 0) {
                        measureText += an.M(f);
                    }
                    String str3 = this.r0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + an.M(24.0f) + measureText);
                }
                if (this.t0 != null) {
                    if (measureText > 0) {
                        measureText += an.M(f);
                    }
                    String str4 = this.t0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + an.M(24.0f) + measureText);
                }
                if (this.v0 != null) {
                    if (measureText > 0) {
                        measureText += an.M(f);
                    }
                    String str5 = this.v0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + an.M(24.0f) + measureText);
                }
                if (measureText > an.q.x - an.M(64.0f)) {
                    if (!this.K0 || this.p0 == null || this.r0 == null || this.t0 == null || this.v0 == null) {
                        this.J0 = true;
                    } else {
                        this.L0 = true;
                    }
                }
            }
            if (this.J0) {
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                this.x0 = linearLayout2;
            } else {
                this.x0 = new me(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.x0;
            if (textView4 != null) {
                viewGroup.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(f5));
                this.x0.setTranslationY(-an.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(an.M(f), an.M(f), an.M(f), an.M(f));
            }
            this.b1.addView(this.x0, tzg.o(-1, this.L0 ? 96 : 52));
            if (this.a0) {
                this.x0.setTranslationY(-an.M(f));
            }
            if (this.p0 != null) {
                f7 = 6.0f;
                ne neVar = new ne(getContext(), b2);
                neVar.setMinWidth(an.M(f6));
                neVar.setTag(-1);
                neVar.setTextSize(1, 16.0f);
                qsd.X(neVar, this.M, zeVar);
                neVar.setGravity(17);
                neVar.setTypeface(an.o());
                neVar.setText(this.p0);
                f8 = 12.0f;
                neVar.setBackground(ord.H0(an.M(f4), f(this.M)));
                neVar.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                boolean z5 = this.J0;
                ViewGroup viewGroup2 = this.x0;
                if (z5) {
                    viewGroup2.addView(neVar, tzg.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(neVar, tzg.e(-2, 40, 53));
                }
                neVar.setOnClickListener(new s(this, neVar, b4));
            } else {
                f7 = 6.0f;
                f8 = 12.0f;
            }
            if (this.r0 != null) {
                ne neVar2 = new ne(getContext(), 1 == true ? 1 : 0);
                neVar2.setMinWidth(an.M(f6));
                neVar2.setTag(-2);
                neVar2.setTextSize(1, 16.0f);
                qsd.X(neVar2, this.M, zeVar);
                neVar2.setGravity(17);
                neVar2.setTypeface(an.o());
                neVar2.setEllipsize(TextUtils.TruncateAt.END);
                neVar2.setSingleLine(true);
                neVar2.setText(this.r0.toString());
                neVar2.setBackground(ord.H0(an.M(f4), f(this.M)));
                neVar2.setPadding(an.M(f8), 0, an.M(f8), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.x0;
                if (z6) {
                    viewGroup3.addView(neVar2, 0, tzg.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(neVar2, tzg.e(-2, 40, 53));
                }
                neVar2.setOnClickListener(new s(this, neVar2, (byte) 9));
            }
            if (this.v0 != null) {
                ne neVar3 = new ne(getContext(), (byte) 2);
                neVar3.setMinWidth(an.M(f6));
                neVar3.setTag(-3);
                neVar3.setTextSize(1, 16.0f);
                qsd.X(neVar3, this.M, zeVar);
                neVar3.setGravity(17);
                neVar3.setTypeface(an.o());
                neVar3.setEllipsize(TextUtils.TruncateAt.END);
                neVar3.setSingleLine(true);
                neVar3.setText(this.v0.toString());
                neVar3.setBackground(ord.H0(an.M(f4), f(this.M)));
                neVar3.setPadding(an.M(f8), 0, an.M(f8), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.x0;
                if (z7) {
                    viewGroup4.addView(neVar3, 1, tzg.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(neVar3, tzg.e(-2, 40, 51));
                }
                neVar3.setOnClickListener(new s(this, neVar3, (byte) 10));
            }
            if (this.t0 != null) {
                ne neVar4 = new ne(getContext(), (byte) 3);
                neVar4.setMinWidth(an.M(f6));
                neVar4.setTag(-4);
                neVar4.setTextSize(1, 16.0f);
                qsd.X(neVar4, this.M, zeVar);
                neVar4.setGravity(17);
                neVar4.setTypeface(an.o());
                neVar4.setEllipsize(TextUtils.TruncateAt.END);
                neVar4.setSingleLine(true);
                neVar4.setText(this.t0.toString());
                neVar4.setBackground(ord.H0(an.M(f4), f(this.M)));
                neVar4.setPadding(an.M(f8), 0, an.M(f8), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.x0;
                if (z8) {
                    viewGroup5.addView(neVar4, 0, tzg.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(neVar4, tzg.e(-2, 40, 53));
                }
                neVar4.setOnClickListener(new s(this, neVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.x0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.x0.getChildAt(i6).getLayoutParams()).topMargin = an.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.j1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.P = an.q.x;
        this.j1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.B0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.U0) {
            ab5 ab5Var = this.F0;
            if (ab5Var != null) {
                Bitmap bitmap = ab5Var.f;
                eo0Var = null;
                ab5Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.F0 = null;
            } else {
                eo0Var = null;
            }
            this.H0 = eo0Var;
            an.n2(new ie(this, b2), f);
        }
        window.setAttributes(layoutParams);
        return f9;
    }

    public final f31 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        he heVar = new he(d, (byte) 0);
        pn7 pn7Var = new pn7((Object) this, (Object) d, z, (byte) 4);
        f31 f31Var = new f31();
        f31Var.a = heVar;
        f31Var.c = pn7Var;
        return f31Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, this.m1);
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
        cf cfVar = this.j1;
        return cfVar == null || !cfVar.b;
    }

    public final void j(int i, boolean z) {
        boolean[] zArr = this.I;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.J;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.H[i];
        byte b = 1;
        if (bitmapDrawable != null) {
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? e38.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        eo0 eo0Var = this.H0;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
    }

    public final void l(boolean z) {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.I0) {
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
            ArrayList arrayList = this.O0;
            if (i < arrayList.size()) {
                oe oeVar = (oe) arrayList.get(i);
                oeVar.a.setTextColor(i2);
                oeVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            t14 t14Var = this.n;
            if (isEmpty) {
                t14Var.setVisibility(8);
            } else {
                t14Var.setText(this.X);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.k0 = i;
        mh6 mh6Var = this.y0;
        if (mh6Var != null) {
            mh6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        de6 de6Var = this.A0;
        if (de6Var != null) {
            de6Var.o(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        e38.e().b(this, e38.r4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cf cfVar = this.j1;
        if (cfVar != null) {
            cfVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        x8b x8bVar = this.f;
        if (x8bVar != null) {
            x8bVar.setTextColor(i);
        }
        t14 t14Var = this.n;
        if (t14Var != null) {
            t14Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = qo6.M0(2131744285, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131744286, null);
            alertDialog$Builder.j(qo6.M0(2131742658, null), null);
            alertDialog$Builder.g(qo6.M0(2131744294, null), new je(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ge geVar = this.N0;
        an.r(geVar);
        an.i3(geVar, j);
    }

    public final void s() {
        tj9 tj9Var;
        int u0;
        if (this.h0 < 0 || this.d0 == null || (tj9Var = this.o0) == null || tj9Var.getAnimatedDrawable() == null || (u0 = ord.u0(this.h0, this.i0)) == this.d1) {
            return;
        }
        qj9 animatedDrawable = this.o0.getAnimatedDrawable();
        for (Map.Entry entry : this.d0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                entry.setValue(Integer.valueOf(u0));
                animatedDrawable.M(u0, (String) entry.getKey());
            }
        }
        this.d1 = u0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        le leVar = this.w;
        if (leVar != null) {
            leVar.postDelayed(runnable, j);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.k1 = z;
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.l1 = z;
        if (z) {
            this.k1 = true;
        }
    }

    @Override // android.app.Dialog
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.N = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.V = charSequence;
        x8b x8bVar = this.f;
        if (x8bVar != null) {
            x8bVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (an.O1(getContext())) {
            this.i1 = false;
            super.show();
            cf cfVar = this.j1;
            if (cfVar != null) {
                df dfVar = cfVar.j;
                if (cfVar.i && dfVar.b1 != null) {
                    boolean z = cfVar.b;
                    cfVar.b = false;
                    cfVar.e++;
                    an.r(cfVar.f);
                    cfVar.b();
                    if (!z) {
                        if (cfVar.m()) {
                            dfVar.b1.setScaleX(0.9f);
                            dfVar.b1.setScaleY(0.9f);
                        }
                        View j = cfVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        cfVar.i().setAlpha(0.0f);
                    }
                    Window window = dfVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = cfVar.d(1.0f, 1.0f, null);
                        cfVar.a = d;
                        d.start();
                        cfVar.q();
                    } else {
                        cfVar.g = peekDecorView;
                        cfVar.h = new gc(cfVar, (byte) 2);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(cfVar.h);
                    }
                }
            }
            FrameLayout frameLayout = this.r;
            if (frameLayout != null && this.j0 == 3) {
                frameLayout.setScaleX(0.0f);
                this.r.setScaleY(0.0f);
                this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
            }
            this.X0 = System.currentTimeMillis();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        le leVar = this.w;
        if (leVar != null) {
            leVar.removeCallbacks(runnable);
        }
    }

    public df(Context context) {
        this(3, null, context);
    }
}
