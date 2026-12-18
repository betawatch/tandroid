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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ee extends Dialog implements Drawable.Callback, r18 {
    public static final /* synthetic */ int n1 = 0;
    public bd6 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public x95 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public hn0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final fd M0;
    public DialogInterface.OnCancelListener N;
    public final fd N0;
    public ee O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public yvc S;
    public final f6c S0;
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
    public cg0 a1;
    public View b;
    public int b0;
    public qd b1;
    public TextView c;
    public byte c0;
    public int c1;
    public r04 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public h7b f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public f6c i0;
    public boolean i1;
    public final byte j0;
    public de j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final ae m1;
    public r04 n;
    public boolean n0;
    public ei9 o0;
    public CharSequence p0;
    public wd q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public wd s0;
    public String t0;
    public sy9 u0;
    public String v0;
    public kd w;
    public wd w0;
    public LinearLayout x;
    public ViewGroup x0;
    public pd y;
    public kg6 y0;
    public TextView z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ee(int i, f6c f6cVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.H = new BitmapDrawable[2];
        this.I = new boolean[2];
        this.J = new AnimatorSet[2];
        this.K = (byte) 12;
        this.M = j6c.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        byte b = 0;
        this.M0 = new fd(this, b);
        this.N0 = new fd(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new ae(this, b);
        this.S0 = j6c.a1(f6cVar);
        this.j0 = i;
        int i2 = j6c.b5;
        this.c1 = i2;
        int f = f(i2);
        this.V0 = f;
        Object[] objArr = cm.B(f) < 0.721f;
        this.U0 = hwa.o() >= 2 && (Build.VERSION.SDK_INT < 31 || fk6.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = y40.e(context, R.drawable.popup_fixed_alert4);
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
            cm.g3(new fd(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        de deVar = this.j1;
        if (deVar != null) {
            deVar.b = false;
            cm.r(deVar.f);
            deVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        cm.r(this.N0);
        x95 x95Var = this.F0;
        if (x95Var != null) {
            Bitmap bitmap = x95Var.f;
            x95Var.c(null);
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r04 r04Var;
        if (i != v18.n4 || (r04Var = this.n) == null) {
            return;
        }
        r04Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        yvc yvcVar = this.S;
        Object[] objArr = 0;
        if (yvcVar != null) {
            this.S = null;
            yvcVar.a(new fd(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        v18.e().n(this, v18.n4);
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        ee eeVar = this.O;
        if (eeVar != null) {
            eeVar.dismiss();
        }
        de deVar = this.j1;
        if (deVar != null) {
            ee eeVar2 = deVar.j;
            if (deVar.i && eeVar2.b1 != null && super.isShowing()) {
                Window window = eeVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = cm.X(eeVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    deVar.b();
                    deVar.b = true;
                    deVar.e++;
                    deVar.c = false;
                    deVar.d = Build.VERSION.SDK_INT < 30 || !s1b.y(peekDecorView, new b1(deVar, (byte) 10));
                    AnimatorSet d = deVar.d(0.9f, 0.0f, deVar.e());
                    deVar.a = d;
                    d.addListener(new v5((Object) deVar, (Object) d, (byte) 3));
                    d.start();
                    fd fdVar = deVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(eeVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    cm.g3(fdVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        de deVar = this.j1;
        return (deVar != null && deVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        de deVar = this.j1;
        return (deVar != null && deVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(cm.R1() ? cm.Q1() ? cm.M(446.0f) : cm.M(496.0f) : cm.M(356.0f), (cm.q.x - cm.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return j6c.u0(i, this.S0);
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
        hn0 hn0Var;
        float f6;
        float f7;
        qd qdVar = new qd(this, getContext());
        this.b1 = qdVar;
        qdVar.setOrientation(1);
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
            qd qdVar2 = this.b1;
            int M = cm.M(8.0f);
            float M2 = cm.M(20.0f);
            tj tjVar = t2d.a;
            qdVar2.setOutlineProvider(new r2d(M, M2));
            this.b1.setClipToOutline(true);
        }
        de deVar = this.j1;
        if (deVar != null) {
            deVar.b();
        }
        de zdVar = this.Y0 ? new zd(this) : new td(this);
        this.j1 = zdVar;
        View f8 = zdVar.f();
        if (z) {
            this.j1.o(f8);
        }
        Object[] objArr = (this.p0 == null && this.r0 == null && this.t0 == null && this.v0 == null) ? false : true;
        if (this.Y == 0 && this.b0 == 0 && this.f0 == null) {
            View view = this.Z;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.b1.addView(this.Z, zdf.t(-1, this.e0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            ei9 ei9Var = new ei9(getContext());
            this.o0 = ei9Var;
            Drawable drawable = this.f0;
            if (drawable != null) {
                ei9Var.setImageDrawable(drawable);
                Drawable drawable2 = this.f0;
                if (drawable2 instanceof oz) {
                    oz ozVar = (oz) drawable2;
                    this.o0.addOnAttachStateChangeListener(new jd(ozVar, b2));
                    ozVar.a(this.o0);
                }
            } else {
                int i = this.Y;
                if (i != 0) {
                    ei9Var.setImageResource(i);
                } else {
                    ei9Var.setAutoRepeat(this.T0);
                    ei9 ei9Var2 = this.o0;
                    int i2 = this.b0;
                    byte b3 = this.c0;
                    ei9Var2.f(i2, b3, b3, null);
                    if (this.d0 != null) {
                        bi9 animatedDrawable = this.o0.getAnimatedDrawable();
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
                        ei9 ei9Var3 = this.o0;
                        if (i3 >= 0) {
                            m7c.B(ei9Var3, j6c.Z(cm.M(10.0f), 0, this.g0), m7c.M(this.h0), this.i0);
                        } else {
                            ei9Var3.setBackground(j6c.Z(cm.M(10.0f), 0, this.g0));
                        }
                    } else {
                        this.o0.setBackground(new be(this.o0, this.g0, cm.M(52.0f) + this.c0, this.h0, this.i0));
                        this.e0 = (short) 92;
                    }
                    z2 = this.a0;
                    ei9 ei9Var4 = this.o0;
                    if (z2) {
                        ei9Var4.setTranslationY(0.0f);
                    } else {
                        ei9Var4.setTranslationY(cm.M(f2));
                    }
                    this.o0.setPadding(0, 0, 0, 0);
                    this.b1.addView(this.o0, zdf.t(-1, this.e0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.o0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.a0) {
            }
            z2 = this.a0;
            ei9 ei9Var42 = this.o0;
            if (z2) {
            }
            this.o0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.o0, zdf.t(-1, this.e0, 51, 0, 0, 0, 0));
        }
        if (this.V != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.b1.addView(frameLayout, zdf.t(-2, -2, this.a0 ? 1 : 0, 24, 0, 24, 0));
            h7b h7bVar = new h7b(null, getContext(), false);
            this.f = h7bVar;
            v18.i(h7bVar);
            h7b h7bVar2 = this.f;
            h7bVar2.s = (byte) 3;
            h7bVar2.setText(this.V);
            h7b h7bVar3 = this.f;
            int f9 = f(j6c.d5);
            this.f1 = f9;
            h7bVar3.setTextColor(f9);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(cm.o());
            this.f.setGravity((this.a0 ? 1 : on6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            h7b h7bVar4 = this.f;
            boolean z4 = this.a0;
            frameLayout2.addView(h7bVar4, zdf.d(-2, -2.0f, (z4 ? 1 : on6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.W != null ? 2 : this.T != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.W;
        ae aeVar = this.m1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.W);
            m7c.X(this.h, j6c.D5, aeVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((on6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.b1.addView(this.h, zdf.t(-2, -2, (on6.a0 ? 5 : 3) | 48, 24, 0, 24, this.T != null ? 14 : 10));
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
            kd kdVar = new kd(this, getContext(), b2);
            this.w = kdVar;
            kdVar.setVerticalScrollBarEnabled(false);
            cm.x3(this.w, f(j6c.u5));
            this.b1.addView(this.w, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        r04 r04Var = new r04(getContext());
        this.n = r04Var;
        v18.i(r04Var);
        r04 r04Var2 = this.n;
        int f10 = f(this.a0 ? j6c.s6 : j6c.d5);
        this.g1 = f10;
        r04Var2.setTextColor(f10);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new yl(b2));
        m7c.G(this.n, j6c.e5, aeVar);
        if (!this.l0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.a0 ? 1 : on6.a0 ? 5 : 3) | 48);
        f6c f6cVar = this.S0;
        if (b == 2) {
            this.b1.addView(this.n, zdf.t(-2, -2, (on6.a0 ? 5 : 3) | 48, 24, this.V == null ? 19 : 0, 24, 20));
            kg6 kg6Var = new kg6(getContext());
            this.y0 = kg6Var;
            kg6Var.a(false, this.k0 / 100.0f);
            this.y0.setProgressColor(f(j6c.z5));
            this.y0.setBackColor(f(j6c.A5));
            this.b1.addView(this.y0, zdf.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.z0 = textView2;
            textView2.setTypeface(cm.o());
            this.z0.setGravity((on6.a0 ? 5 : 3) | 48);
            m7c.X(this.z0, j6c.k5, aeVar);
            this.z0.setTextSize(1, 14.0f);
            this.b1.addView(this.z0, zdf.t(-2, -2, (on6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = j6c.G5;
            this.c1 = i4;
            this.V0 = f(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(j6c.Y(cm.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, zdf.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), f6cVar);
            radialProgressView.setSize(cm.M(32.0f));
            radialProgressView.setProgressColor(f(j6c.H5));
            this.r.addView(radialProgressView, zdf.e(86, 86, 17));
        } else {
            r04 r04Var3 = this.d;
            if (r04Var3 != null) {
                this.x.addView(r04Var3, zdf.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, zdf.t(-2, -2, (this.a0 ? 1 : on6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.T == null) ? (byte) 0 : this.K));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, zdf.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.X);
        r04 r04Var4 = this.n;
        if (isEmpty) {
            r04Var4.setVisibility(8);
        } else {
            r04Var4.setText(this.X);
            this.n.setVisibility(0);
        }
        byte b4 = 7;
        if (this.T != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.T;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    nd ndVar = new nd(getContext(), f6cVar);
                    CharSequence charSequence = this.T[i5];
                    int[] iArr = this.U;
                    ndVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    ndVar.setTag(Integer.valueOf(i5));
                    this.O0.add(ndVar);
                    this.x.addView(ndVar, zdf.o(-1, 50));
                    ndVar.setOnClickListener(new j1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, zdf.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                le9.p(textPaint, cm.M(16.0f));
                CharSequence charSequence2 = this.p0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + cm.M(24.0f) + f3) : 0;
                if (this.r0 != null) {
                    if (measureText > 0) {
                        measureText += cm.M(f);
                    }
                    String str3 = this.r0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + cm.M(24.0f) + measureText);
                }
                if (this.t0 != null) {
                    if (measureText > 0) {
                        measureText += cm.M(f);
                    }
                    String str4 = this.t0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + cm.M(24.0f) + measureText);
                }
                if (this.v0 != null) {
                    if (measureText > 0) {
                        measureText += cm.M(f);
                    }
                    String str5 = this.v0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + cm.M(24.0f) + measureText);
                }
                if (measureText > cm.q.x - cm.M(64.0f)) {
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
                this.x0 = new ld(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.x0;
            if (textView4 != null) {
                viewGroup.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(f5));
                this.x0.setTranslationY(-cm.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(cm.M(f), cm.M(f), cm.M(f), cm.M(f));
            }
            this.b1.addView(this.x0, zdf.o(-1, this.L0 ? 96 : 52));
            if (this.a0) {
                this.x0.setTranslationY(-cm.M(f));
            }
            if (this.p0 != null) {
                md mdVar = new md(getContext(), b2);
                mdVar.setMinWidth(cm.M(f6));
                mdVar.setTag(-1);
                mdVar.setTextSize(1, 16.0f);
                m7c.X(mdVar, this.M, aeVar);
                mdVar.setGravity(17);
                mdVar.setTypeface(cm.o());
                mdVar.setText(this.p0);
                f7 = 6.0f;
                mdVar.setBackground(j6c.G0(cm.M(f4), f(this.M)));
                mdVar.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                boolean z5 = this.J0;
                ViewGroup viewGroup2 = this.x0;
                if (z5) {
                    viewGroup2.addView(mdVar, zdf.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(mdVar, zdf.e(-2, 40, 53));
                }
                mdVar.setOnClickListener(new s(this, mdVar, (byte) 8));
            } else {
                f7 = 6.0f;
            }
            if (this.r0 != null) {
                md mdVar2 = new md(getContext(), 1 == true ? 1 : 0);
                mdVar2.setMinWidth(cm.M(f6));
                mdVar2.setTag(-2);
                mdVar2.setTextSize(1, 16.0f);
                m7c.X(mdVar2, this.M, aeVar);
                mdVar2.setGravity(17);
                mdVar2.setTypeface(cm.o());
                mdVar2.setEllipsize(TextUtils.TruncateAt.END);
                mdVar2.setSingleLine(true);
                mdVar2.setText(this.r0.toString());
                mdVar2.setBackground(j6c.G0(cm.M(f4), f(this.M)));
                mdVar2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.x0;
                if (z6) {
                    viewGroup3.addView(mdVar2, 0, zdf.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(mdVar2, zdf.e(-2, 40, 53));
                }
                mdVar2.setOnClickListener(new s(this, mdVar2, (byte) 9));
            }
            if (this.v0 != null) {
                md mdVar3 = new md(getContext(), (byte) 2);
                mdVar3.setMinWidth(cm.M(f6));
                mdVar3.setTag(-3);
                mdVar3.setTextSize(1, 16.0f);
                m7c.X(mdVar3, this.M, aeVar);
                mdVar3.setGravity(17);
                mdVar3.setTypeface(cm.o());
                mdVar3.setEllipsize(TextUtils.TruncateAt.END);
                mdVar3.setSingleLine(true);
                mdVar3.setText(this.v0.toString());
                mdVar3.setBackground(j6c.G0(cm.M(f4), f(this.M)));
                mdVar3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.x0;
                if (z7) {
                    viewGroup4.addView(mdVar3, 1, zdf.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(mdVar3, zdf.e(-2, 40, 51));
                }
                mdVar3.setOnClickListener(new s(this, mdVar3, (byte) 10));
            }
            if (this.t0 != null) {
                md mdVar4 = new md(getContext(), (byte) 3);
                mdVar4.setMinWidth(cm.M(f6));
                mdVar4.setTag(-4);
                mdVar4.setTextSize(1, 16.0f);
                m7c.X(mdVar4, this.M, aeVar);
                mdVar4.setGravity(17);
                mdVar4.setTypeface(cm.o());
                mdVar4.setEllipsize(TextUtils.TruncateAt.END);
                mdVar4.setSingleLine(true);
                mdVar4.setText(this.t0.toString());
                mdVar4.setBackground(j6c.G0(cm.M(f4), f(this.M)));
                mdVar4.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.x0;
                if (z8) {
                    viewGroup5.addView(mdVar4, 0, zdf.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(mdVar4, zdf.e(-2, 40, 53));
                }
                mdVar4.setOnClickListener(new s(this, mdVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.x0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.x0.getChildAt(i6).getLayoutParams()).topMargin = cm.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.j1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.P = cm.q.x;
        this.j1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.B0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.U0) {
            x95 x95Var = this.F0;
            if (x95Var != null) {
                Bitmap bitmap = x95Var.f;
                hn0Var = null;
                x95Var.c(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.F0 = null;
            } else {
                hn0Var = null;
            }
            this.H0 = hn0Var;
            cm.m2(new hd(this, b2), f);
        }
        window.setAttributes(layoutParams);
        return f8;
    }

    public final k21 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        gd gdVar = new gd(d, (byte) 0);
        hm7 hm7Var = new hm7((Object) this, (Object) d, z, (byte) 4);
        k21 k21Var = new k21();
        k21Var.a = gdVar;
        k21Var.c = hm7Var;
        return k21Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, this.m1);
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
        de deVar = this.j1;
        return deVar == null || !deVar.b;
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? v18.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        hn0 hn0Var = this.H0;
        if (hn0Var != null) {
            hn0Var.updateColors();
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
                nd ndVar = (nd) arrayList.get(i);
                ndVar.a.setTextColor(i2);
                ndVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            r04 r04Var = this.n;
            if (isEmpty) {
                r04Var.setVisibility(8);
            } else {
                r04Var.setText(this.X);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.k0 = i;
        kg6 kg6Var = this.y0;
        if (kg6Var != null) {
            kg6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        bd6 bd6Var = this.A0;
        if (bd6Var != null) {
            bd6Var.p(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        v18.e().b(this, v18.n4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        de deVar = this.j1;
        if (deVar != null) {
            deVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        h7b h7bVar = this.f;
        if (h7bVar != null) {
            h7bVar.setTextColor(i);
        }
        r04 r04Var = this.n;
        if (r04Var != null) {
            r04Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = on6.M0(2131744356, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744357, null);
            alertDialog$Builder.j(on6.M0(2131742731, null), null);
            alertDialog$Builder.g(on6.M0(2131744365, null), new id(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        fd fdVar = this.N0;
        cm.r(fdVar);
        cm.g3(fdVar, j);
    }

    public final void s() {
        ei9 ei9Var;
        int u0;
        if (this.h0 < 0 || this.d0 == null || (ei9Var = this.o0) == null || ei9Var.getAnimatedDrawable() == null || (u0 = j6c.u0(this.h0, this.i0)) == this.d1) {
            return;
        }
        bi9 animatedDrawable = this.o0.getAnimatedDrawable();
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
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.postDelayed(runnable, j);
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
        h7b h7bVar = this.f;
        if (h7bVar != null) {
            h7bVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (cm.N1(getContext())) {
            this.i1 = false;
            super.show();
            de deVar = this.j1;
            if (deVar != null) {
                ee eeVar = deVar.j;
                if (deVar.i && eeVar.b1 != null) {
                    boolean z = deVar.b;
                    deVar.b = false;
                    byte b = 1;
                    deVar.e++;
                    cm.r(deVar.f);
                    deVar.b();
                    if (!z) {
                        if (deVar.m()) {
                            eeVar.b1.setScaleX(0.9f);
                            eeVar.b1.setScaleY(0.9f);
                        }
                        View j = deVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        deVar.i().setAlpha(0.0f);
                    }
                    Window window = eeVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = deVar.d(1.0f, 1.0f, null);
                        deVar.a = d;
                        d.start();
                        deVar.q();
                    } else {
                        deVar.g = peekDecorView;
                        deVar.h = new od(deVar, b);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(deVar.h);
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
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.removeCallbacks(runnable);
        }
    }

    public ee(Context context) {
        this(3, null, context);
    }
}
