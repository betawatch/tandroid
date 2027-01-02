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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bf extends Dialog implements Drawable.Callback, fq7 {
    public static final /* synthetic */ int n1 = 0;
    public t26 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public j25 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public zm0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final ee M0;
    public DialogInterface.OnCancelListener N;
    public final ee N0;
    public bf O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public xjf S;
    public final ave S0;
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
    public ag0 a1;
    public View b;
    public int b0;
    public oe b1;
    public TextView c;
    public byte c0;
    public int c1;
    public qv3 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public coa f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public ave i0;
    public boolean i1;
    public final byte j0;
    public af j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final xe m1;
    public qv3 n;
    public boolean n0;
    public p39 o0;
    public CharSequence p0;
    public te q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public te s0;
    public String t0;
    public ui9 u0;
    public String v0;
    public je w;
    public te w0;
    public LinearLayout x;
    public ViewGroup x0;
    public ne y;
    public w56 y0;
    public TextView z0;

    /* JADX WARN: Multi-variable type inference failed */
    public bf(int i, ave aveVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.H = new BitmapDrawable[2];
        this.I = new boolean[2];
        this.J = new AnimatorSet[2];
        this.K = (byte) 12;
        this.M = eve.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        byte b = 0;
        this.M0 = new ee(this, b);
        this.N0 = new ee(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new xe(this, b);
        this.S0 = aveVar;
        this.j0 = i;
        int i2 = eve.b5;
        this.c1 = i2;
        int f = f(i2);
        this.V0 = f;
        Object[] objArr = pm.B(f) < 0.721f;
        this.U0 = yda.o() >= 2 && (Build.VERSION.SDK_INT < 31 || a3i.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = b50.e(context, R.drawable.popup_fixed_alert4);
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
            pm.i3(new ee(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        af afVar = this.j1;
        if (afVar != null) {
            afVar.b = false;
            pm.r(afVar.f);
            afVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        pm.r(this.N0);
        j25 j25Var = this.F0;
        if (j25Var != null) {
            Bitmap bitmap = j25Var.f;
            j25Var.b(null);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qv3 qv3Var;
        if (i != jq7.r4 || (qv3Var = this.n) == null) {
            return;
        }
        qv3Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        xjf xjfVar = this.S;
        Object[] objArr = 0;
        if (xjfVar != null) {
            this.S = null;
            xjfVar.a(new ee(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        jq7.e().n(this, jq7.r4);
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        bf bfVar = this.O;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        af afVar = this.j1;
        if (afVar != null) {
            bf bfVar2 = afVar.j;
            if (afVar.i && bfVar2.b1 != null && super.isShowing()) {
                Window window = bfVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = pm.X(bfVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    afVar.b();
                    afVar.b = true;
                    afVar.e++;
                    afVar.c = false;
                    afVar.d = Build.VERSION.SDK_INT < 30 || !fia.y(peekDecorView, new b1(afVar, (byte) 12));
                    AnimatorSet d = afVar.d(0.9f, 0.0f, afVar.e());
                    afVar.a = d;
                    d.addListener(new w5((Object) afVar, (Object) d, (byte) 3));
                    d.start();
                    ee eeVar = afVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(bfVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    pm.i3(eeVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        af afVar = this.j1;
        return (afVar != null && afVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        af afVar = this.j1;
        return (afVar != null && afVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(pm.S1() ? pm.R1() ? pm.M(446.0f) : pm.M(496.0f) : pm.M(356.0f), (pm.q.x - pm.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return eve.u0(i, this.S0);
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
        zm0 zm0Var;
        float f6;
        float f7;
        float f8;
        oe oeVar = new oe(this, getContext());
        this.b1 = oeVar;
        oeVar.setOrientation(1);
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
            oe oeVar2 = this.b1;
            int M = pm.M(8.0f);
            float M2 = pm.M(20.0f);
            jk jkVar = xqf.a;
            oeVar2.setOutlineProvider(new vqf(M, M2));
            this.b1.setClipToOutline(true);
        }
        af afVar = this.j1;
        if (afVar != null) {
            afVar.b();
        }
        af weVar = this.Y0 ? new we(this) : new qe(this);
        this.j1 = weVar;
        View f9 = weVar.f();
        if (z) {
            this.j1.o(f9);
        }
        Object[] objArr = (this.p0 == null && this.r0 == null && this.t0 == null && this.v0 == null) ? false : true;
        if (this.Y == 0 && this.b0 == 0 && this.f0 == null) {
            View view = this.Z;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.b1.addView(this.Z, f2i.t(-1, this.e0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            p39 p39Var = new p39(getContext());
            this.o0 = p39Var;
            Drawable drawable = this.f0;
            if (drawable != null) {
                p39Var.setImageDrawable(drawable);
                Drawable drawable2 = this.f0;
                if (drawable2 instanceof uz) {
                    uz uzVar = (uz) drawable2;
                    this.o0.addOnAttachStateChangeListener(new ie(uzVar, b2));
                    uzVar.a(this.o0);
                }
            } else {
                int i = this.Y;
                if (i != 0) {
                    p39Var.setImageResource(i);
                } else {
                    p39Var.setAutoRepeat(this.T0);
                    p39 p39Var2 = this.o0;
                    int i2 = this.b0;
                    byte b3 = this.c0;
                    p39Var2.f(i2, b3, b3, null);
                    if (this.d0 != null) {
                        n39 animatedDrawable = this.o0.getAnimatedDrawable();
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
                        p39 p39Var3 = this.o0;
                        if (i3 >= 0) {
                            fwe.B(p39Var3, eve.a0(pm.M(10.0f), 0, this.g0), fwe.M(this.h0), this.i0);
                        } else {
                            p39Var3.setBackground(eve.a0(pm.M(10.0f), 0, this.g0));
                        }
                    } else {
                        this.o0.setBackground(new ye(this.o0, this.g0, pm.M(52.0f) + this.c0, this.h0, this.i0));
                        this.e0 = (short) 92;
                    }
                    z2 = this.a0;
                    p39 p39Var4 = this.o0;
                    if (z2) {
                        p39Var4.setTranslationY(0.0f);
                    } else {
                        p39Var4.setTranslationY(pm.M(f2));
                    }
                    this.o0.setPadding(0, 0, 0, 0);
                    this.b1.addView(this.o0, f2i.t(-1, this.e0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.o0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.a0) {
            }
            z2 = this.a0;
            p39 p39Var42 = this.o0;
            if (z2) {
            }
            this.o0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.o0, f2i.t(-1, this.e0, 51, 0, 0, 0, 0));
        }
        if (this.V != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.b1.addView(frameLayout, f2i.t(-2, -2, this.a0 ? 1 : 0, 24, 0, 24, 0));
            coa coaVar = new coa(null, getContext(), false);
            this.f = coaVar;
            jq7.i(coaVar);
            coa coaVar2 = this.f;
            coaVar2.s = (byte) 3;
            coaVar2.setText(this.V);
            coa coaVar3 = this.f;
            int f10 = f(eve.d5);
            this.f1 = f10;
            coaVar3.setTextColor(f10);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(pm.o());
            this.f.setGravity((this.a0 ? 1 : md6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            coa coaVar4 = this.f;
            boolean z4 = this.a0;
            frameLayout2.addView(coaVar4, f2i.d(-2, -2.0f, (z4 ? 1 : md6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.W != null ? 2 : this.T != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.W;
        xe xeVar = this.m1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.W);
            fwe.X(this.h, eve.D5, xeVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((md6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.b1.addView(this.h, f2i.t(-2, -2, (md6.a0 ? 5 : 3) | 48, 24, 0, 24, this.T != null ? 14 : 10));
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
            je jeVar = new je(this, getContext(), b2);
            this.w = jeVar;
            jeVar.setVerticalScrollBarEnabled(false);
            pm.z3(this.w, f(eve.u5));
            this.b1.addView(this.w, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        qv3 qv3Var = new qv3(getContext());
        this.n = qv3Var;
        jq7.i(qv3Var);
        qv3 qv3Var2 = this.n;
        int f11 = f(this.a0 ? eve.s6 : eve.d5);
        this.g1 = f11;
        qv3Var2.setTextColor(f11);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new lm(b2));
        fwe.G(this.n, eve.e5, xeVar);
        if (!this.l0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.a0 ? 1 : md6.a0 ? 5 : 3) | 48);
        ave aveVar = this.S0;
        if (b == 2) {
            this.b1.addView(this.n, f2i.t(-2, -2, (md6.a0 ? 5 : 3) | 48, 24, this.V == null ? 19 : 0, 24, 20));
            w56 w56Var = new w56(getContext());
            this.y0 = w56Var;
            w56Var.a(false, this.k0 / 100.0f);
            this.y0.setProgressColor(f(eve.z5));
            this.y0.setBackColor(f(eve.A5));
            this.b1.addView(this.y0, f2i.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.z0 = textView2;
            textView2.setTypeface(pm.o());
            this.z0.setGravity((md6.a0 ? 5 : 3) | 48);
            fwe.X(this.z0, eve.k5, xeVar);
            this.z0.setTextSize(1, 14.0f);
            this.b1.addView(this.z0, f2i.t(-2, -2, (md6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = eve.G5;
            this.c1 = i4;
            this.V0 = f(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(eve.Z(pm.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, f2i.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), aveVar);
            radialProgressView.setSize(pm.M(32.0f));
            radialProgressView.setProgressColor(f(eve.H5));
            this.r.addView(radialProgressView, f2i.e(86, 86, 17));
        } else {
            qv3 qv3Var3 = this.d;
            if (qv3Var3 != null) {
                this.x.addView(qv3Var3, f2i.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, f2i.t(-2, -2, (this.a0 ? 1 : md6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.T == null) ? (byte) 0 : this.K));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, f2i.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.X);
        qv3 qv3Var4 = this.n;
        byte b4 = 8;
        if (isEmpty) {
            qv3Var4.setVisibility(8);
        } else {
            qv3Var4.setText(this.X);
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
                    me meVar = new me(getContext(), aveVar);
                    CharSequence charSequence = this.T[i5];
                    int[] iArr = this.U;
                    meVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    meVar.setTag(Integer.valueOf(i5));
                    this.O0.add(meVar);
                    this.x.addView(meVar, f2i.o(-1, 50));
                    meVar.setOnClickListener(new j1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, f2i.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                s98.n(textPaint, pm.M(16.0f));
                CharSequence charSequence2 = this.p0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + pm.M(24.0f) + f3) : 0;
                if (this.r0 != null) {
                    if (measureText > 0) {
                        measureText += pm.M(f);
                    }
                    String str3 = this.r0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + pm.M(24.0f) + measureText);
                }
                if (this.t0 != null) {
                    if (measureText > 0) {
                        measureText += pm.M(f);
                    }
                    String str4 = this.t0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + pm.M(24.0f) + measureText);
                }
                if (this.v0 != null) {
                    if (measureText > 0) {
                        measureText += pm.M(f);
                    }
                    String str5 = this.v0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + pm.M(24.0f) + measureText);
                }
                if (measureText > pm.q.x - pm.M(64.0f)) {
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
                this.x0 = new ke(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.x0;
            if (textView4 != null) {
                viewGroup.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(f5));
                this.x0.setTranslationY(-pm.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
            }
            this.b1.addView(this.x0, f2i.o(-1, this.L0 ? 96 : 52));
            if (this.a0) {
                this.x0.setTranslationY(-pm.M(f));
            }
            if (this.p0 != null) {
                f7 = 6.0f;
                le leVar = new le(getContext(), b2);
                leVar.setMinWidth(pm.M(f6));
                leVar.setTag(-1);
                leVar.setTextSize(1, 16.0f);
                fwe.X(leVar, this.M, xeVar);
                leVar.setGravity(17);
                leVar.setTypeface(pm.o());
                leVar.setText(this.p0);
                f8 = 12.0f;
                leVar.setBackground(eve.H0(pm.M(f4), f(this.M)));
                leVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                boolean z5 = this.J0;
                ViewGroup viewGroup2 = this.x0;
                if (z5) {
                    viewGroup2.addView(leVar, f2i.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(leVar, f2i.e(-2, 40, 53));
                }
                leVar.setOnClickListener(new s(this, leVar, b4));
            } else {
                f7 = 6.0f;
                f8 = 12.0f;
            }
            if (this.r0 != null) {
                le leVar2 = new le(getContext(), 1 == true ? 1 : 0);
                leVar2.setMinWidth(pm.M(f6));
                leVar2.setTag(-2);
                leVar2.setTextSize(1, 16.0f);
                fwe.X(leVar2, this.M, xeVar);
                leVar2.setGravity(17);
                leVar2.setTypeface(pm.o());
                leVar2.setEllipsize(TextUtils.TruncateAt.END);
                leVar2.setSingleLine(true);
                leVar2.setText(this.r0.toString());
                leVar2.setBackground(eve.H0(pm.M(f4), f(this.M)));
                leVar2.setPadding(pm.M(f8), 0, pm.M(f8), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.x0;
                if (z6) {
                    viewGroup3.addView(leVar2, 0, f2i.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(leVar2, f2i.e(-2, 40, 53));
                }
                leVar2.setOnClickListener(new s(this, leVar2, (byte) 9));
            }
            if (this.v0 != null) {
                le leVar3 = new le(getContext(), (byte) 2);
                leVar3.setMinWidth(pm.M(f6));
                leVar3.setTag(-3);
                leVar3.setTextSize(1, 16.0f);
                fwe.X(leVar3, this.M, xeVar);
                leVar3.setGravity(17);
                leVar3.setTypeface(pm.o());
                leVar3.setEllipsize(TextUtils.TruncateAt.END);
                leVar3.setSingleLine(true);
                leVar3.setText(this.v0.toString());
                leVar3.setBackground(eve.H0(pm.M(f4), f(this.M)));
                leVar3.setPadding(pm.M(f8), 0, pm.M(f8), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.x0;
                if (z7) {
                    viewGroup4.addView(leVar3, 1, f2i.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(leVar3, f2i.e(-2, 40, 51));
                }
                leVar3.setOnClickListener(new s(this, leVar3, (byte) 10));
            }
            if (this.t0 != null) {
                le leVar4 = new le(getContext(), (byte) 3);
                leVar4.setMinWidth(pm.M(f6));
                leVar4.setTag(-4);
                leVar4.setTextSize(1, 16.0f);
                fwe.X(leVar4, this.M, xeVar);
                leVar4.setGravity(17);
                leVar4.setTypeface(pm.o());
                leVar4.setEllipsize(TextUtils.TruncateAt.END);
                leVar4.setSingleLine(true);
                leVar4.setText(this.t0.toString());
                leVar4.setBackground(eve.H0(pm.M(f4), f(this.M)));
                leVar4.setPadding(pm.M(f8), 0, pm.M(f8), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.x0;
                if (z8) {
                    viewGroup5.addView(leVar4, 0, f2i.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(leVar4, f2i.e(-2, 40, 53));
                }
                leVar4.setOnClickListener(new s(this, leVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.x0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.x0.getChildAt(i6).getLayoutParams()).topMargin = pm.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.j1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.P = pm.q.x;
        this.j1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.B0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.U0) {
            j25 j25Var = this.F0;
            if (j25Var != null) {
                Bitmap bitmap = j25Var.f;
                zm0Var = null;
                j25Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.F0 = null;
            } else {
                zm0Var = null;
            }
            this.H0 = zm0Var;
            pm.n2(new ge(this, b2), f);
        }
        window.setAttributes(layoutParams);
        return f9;
    }

    public final o11 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        fe feVar = new fe(d, (byte) 0);
        xa7 xa7Var = new xa7((Object) this, (Object) d, z, (byte) 4);
        o11 o11Var = new o11();
        o11Var.a = feVar;
        o11Var.c = xa7Var;
        return o11Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, this.m1);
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
        af afVar = this.j1;
        return afVar == null || !afVar.b;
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? jq7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        zm0 zm0Var = this.H0;
        if (zm0Var != null) {
            zm0Var.updateColors();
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
                me meVar = (me) arrayList.get(i);
                meVar.a.setTextColor(i2);
                meVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            qv3 qv3Var = this.n;
            if (isEmpty) {
                qv3Var.setVisibility(8);
            } else {
                qv3Var.setText(this.X);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.k0 = i;
        w56 w56Var = this.y0;
        if (w56Var != null) {
            w56Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        t26 t26Var = this.A0;
        if (t26Var != null) {
            t26Var.r(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        af afVar = this.j1;
        if (afVar != null) {
            afVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        coa coaVar = this.f;
        if (coaVar != null) {
            coaVar.setTextColor(i);
        }
        qv3 qv3Var = this.n;
        if (qv3Var != null) {
            qv3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = md6.M0(2131744215, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131744216, null);
            alertDialog$Builder.j(md6.M0(2131742559, null), null);
            alertDialog$Builder.g(md6.M0(2131744224, null), new he(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ee eeVar = this.N0;
        pm.r(eeVar);
        pm.i3(eeVar, j);
    }

    public final void s() {
        p39 p39Var;
        int u0;
        if (this.h0 < 0 || this.d0 == null || (p39Var = this.o0) == null || p39Var.getAnimatedDrawable() == null || (u0 = eve.u0(this.h0, this.i0)) == this.d1) {
            return;
        }
        n39 animatedDrawable = this.o0.getAnimatedDrawable();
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
        je jeVar = this.w;
        if (jeVar != null) {
            jeVar.postDelayed(runnable, j);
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
        coa coaVar = this.f;
        if (coaVar != null) {
            coaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (pm.O1(getContext())) {
            this.i1 = false;
            super.show();
            af afVar = this.j1;
            if (afVar != null) {
                bf bfVar = afVar.j;
                if (afVar.i && bfVar.b1 != null) {
                    boolean z = afVar.b;
                    afVar.b = false;
                    afVar.e++;
                    pm.r(afVar.f);
                    afVar.b();
                    if (!z) {
                        if (afVar.m()) {
                            bfVar.b1.setScaleX(0.9f);
                            bfVar.b1.setScaleY(0.9f);
                        }
                        View j = afVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        afVar.i().setAlpha(0.0f);
                    }
                    Window window = bfVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = afVar.d(1.0f, 1.0f, null);
                        afVar.a = d;
                        d.start();
                        afVar.q();
                    } else {
                        afVar.g = peekDecorView;
                        afVar.h = new gc(afVar, (byte) 2);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(afVar.h);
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
        je jeVar = this.w;
        if (jeVar != null) {
            jeVar.removeCallbacks(runnable);
        }
    }

    public bf(Context context) {
        this(3, null, context);
    }
}
