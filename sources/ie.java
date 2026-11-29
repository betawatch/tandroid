// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ie extends Dialog implements Drawable.Callback, kp7 {
    public static final /* synthetic */ int k1 = 0;
    public final Drawable A0;
    public final Rect B0;
    public final float C0;
    public Bitmap D0;
    public final BitmapDrawable[] E;
    public Matrix E0;
    public final boolean[] F;
    public BitmapShader F0;
    public final AnimatorSet[] G;
    public Paint G0;
    public byte H;
    public Paint H0;
    public boolean I;
    public boolean I0;
    public int J;
    public boolean J0;
    public DialogInterface.OnCancelListener K;
    public boolean K0;
    public ie L;
    public boolean L0;
    public int M;
    public final ud M0;
    public DialogInterface.OnClickListener N;
    public final ud N0;
    public DialogInterface.OnDismissListener O;
    public final ArrayList O0;
    public rfc P;
    public float P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public float R0;
    public CharSequence S;
    public final wqb S0;
    public String T;
    public boolean T0;
    public CharSequence U;
    public boolean U0;
    public int V;
    public int V0;
    public View W;
    public int W0;
    public boolean X;
    public long X0;
    public int Y;
    public boolean Y0;
    public byte Z;
    public FrameLayout Z0;
    public int a;
    public HashMap a0;
    public if0 a1;
    public View b;
    public short b0;
    public de b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public zv3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public int e1;
    public osa f;
    public wqb f0;
    public int f1;
    public final byte g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final ge j1;
    public boolean k0;
    public t49 l0;
    public CharSequence m0;
    public zv3 n;
    public fe n0;
    public String o0;
    public fe p0;
    public String q0;
    public FrameLayout r;
    public pl9 r0;
    public FrameLayout s;
    public String s0;
    public fe t0;
    public ViewGroup u0;
    public l66 v0;
    public yd w;
    public TextView w0;
    public LinearLayout x;
    public d36 x0;
    public ce y;
    public final int[] y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ie(int i, wqb wqbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = brb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        byte b = 0;
        this.M0 = new ud(this, b);
        this.N0 = new ud(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.j1 = new ge(this, b);
        this.S0 = wqbVar;
        this.g0 = i;
        int i2 = brb.h5;
        this.c1 = i2;
        int e = e(i2);
        this.V0 = e;
        Object[] objArr = hm.B(e) < 0.721f;
        this.U0 = rha.o() >= 2 && ga6.e(256) && objArr == true;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.U0) {
            Drawable e2 = b10.e(context, R.drawable.popup_fixed_alert4);
            this.A0 = e2;
            this.C0 = i == 3 ? 0.55f : objArr != false ? 0.8f : 0.985f;
            e2.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
            e2.getPadding(rect);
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
        long currentTimeMillis = System.currentTimeMillis() - this.X0;
        if (currentTimeMillis < j) {
            hm.d3(new ud(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final View c(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    public final int d() {
        int min = Math.min(hm.O1() ? hm.N1() ? hm.L(446.0f) : hm.L(496.0f) : hm.L(356.0f), (hm.q.x - hm.L(48.0f)) - (this.W0 << 1));
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zv3 zv3Var;
        if (i != op7.l4 || (zv3Var = this.n) == null) {
            return;
        }
        zv3Var.invalidate();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Bitmap bitmap;
        rfc rfcVar = this.P;
        if (rfcVar != null) {
            this.P = null;
            rfcVar.a(new ud(this, (byte) 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        op7.e().n(this, op7.l4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        ie ieVar = this.L;
        if (ieVar != null) {
            ieVar.dismiss();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        hm.r(this.N0);
        if (this.F0 == null || (bitmap = this.D0) == null) {
            return;
        }
        bitmap.recycle();
        this.F0 = null;
        this.G0 = null;
        this.D0 = null;
    }

    public int e(int i) {
        return brb.v0(i, this.S0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewGroup f(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        de deVar = new de(this, getContext());
        this.b1 = deVar;
        deVar.setOrientation(1);
        boolean z2 = this.U0;
        byte b = this.g0;
        byte b2 = 3;
        final byte b3 = 0;
        if ((z2 || b == 3) && b != 2) {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            if (this.U0) {
                this.b1.setWillNotDraw(false);
            }
        } else {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            this.b1.setBackground(this.A0);
            de deVar2 = this.b1;
            int L = hm.L(8.0f);
            float L2 = hm.L(20.0f);
            yj yjVar = blc.a;
            deVar2.setOutlineProvider(new zkc(L, L2));
            this.b1.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.b1;
        boolean z3 = this.Y0;
        wqb wqbVar = this.S0;
        if (z3) {
            if (this.Z0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.Z0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wd
                    public final /* synthetic */ ie b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        ie ieVar = this.b;
                        switch (b4) {
                            case 0:
                                ieVar.dismiss();
                                break;
                            case 1:
                                new y1b(ieVar.getContext(), ieVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = ieVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(ieVar, ((Integer) view.getTag()).intValue());
                                }
                                ieVar.dismiss();
                                break;
                        }
                    }
                });
            }
            if (this.a1 == null) {
                if0 if0Var = new if0(aec.t0, wqbVar, getContext());
                this.a1 = if0Var;
                s1f.a(if0Var);
                if0 if0Var2 = this.a1;
                final char c = 1 == true ? 1 : 0;
                if0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wd
                    public final /* synthetic */ ie b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = c;
                        ie ieVar = this.b;
                        switch (b4) {
                            case 0:
                                ieVar.dismiss();
                                break;
                            case 1:
                                new y1b(ieVar.getContext(), ieVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = ieVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(ieVar, ((Integer) view.getTag()).intValue());
                                }
                                ieVar.dismiss();
                                break;
                        }
                    }
                });
            }
            hm.B2(this.b1);
            hm.B2(this.a1);
            this.Z0.addView(this.b1, dve.e(-2, -2, 17));
            this.Z0.addView(this.a1, dve.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.Z0;
        }
        if (z) {
            if (this.Y0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = op7.D1;
                setContentView(viewGroup, layoutParams);
            } else if (this.a > 0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                setContentView(viewGroup, layoutParams2);
            } else {
                setContentView(viewGroup);
            }
        }
        Object[] objArr = (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) ? false : true;
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 16.0f;
                this.b1.addView(this.W, dve.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            t49 t49Var = new t49(getContext());
            this.l0 = t49Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                t49Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof zy) {
                    zy zyVar = (zy) drawable2;
                    this.l0.addOnAttachStateChangeListener(new xd(zyVar, b3));
                    zyVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    t49Var.setImageResource(i);
                } else {
                    t49Var.setAutoRepeat(this.T0);
                    t49 t49Var2 = this.l0;
                    int i2 = this.Y;
                    byte b4 = this.Z;
                    t49Var2.f(i2, b4, b4, null);
                    if (this.a0 != null) {
                        q49 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.B();
                        }
                        this.d1 = this.d0;
                    }
                    this.l0.d();
                }
            }
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
                this.l0.setBackground(new he(this.l0, this.d0, hm.L(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i3 = this.e0;
                t49 t49Var3 = this.l0;
                if (i3 >= 0) {
                    asb.B(t49Var3, brb.c0(hm.L(10.0f), 0, this.d0), asb.M(this.e0), this.f0);
                } else {
                    t49Var3.setBackground(brb.c0(hm.L(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            t49 t49Var4 = this.l0;
            if (z4) {
                t49Var4.setTranslationY(hm.L(16.0f));
            } else {
                t49Var4.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.l0, dve.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        byte b5 = 10;
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.b1.addView(frameLayout2, dve.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            osa osaVar = new osa(null, getContext(), false);
            this.f = osaVar;
            op7.i(osaVar);
            osa osaVar2 = this.f;
            osaVar2.s = (byte) 3;
            osaVar2.setText(this.S);
            osa osaVar3 = this.f;
            int e = e(brb.j5);
            this.f1 = e;
            osaVar3.setTextColor(e);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(hm.o());
            this.f.setGravity((this.X ? 1 : nd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout3 = this.s;
            osa osaVar4 = this.f;
            boolean z5 = this.X;
            frameLayout3.addView(osaVar4, dve.d(-2, -2.0f, (z5 ? 1 : nd6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z5 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f2 = 4.0f;
        }
        String str2 = this.T;
        ge geVar = this.j1;
        if (str2 != null) {
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            asb.X(this.h, brb.J5, geVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((nd6.a0 ? 5 : 3) | 48);
            f3 = 20.0f;
            this.b1.addView(this.h, dve.t(-2, -2, (nd6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
        } else {
            f3 = 20.0f;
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
            yd ydVar = new yd(this, getContext(), b3);
            this.w = ydVar;
            ydVar.setVerticalScrollBarEnabled(false);
            hm.u3(this.w, e(brb.A5));
            this.b1.addView(this.w, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        zv3 zv3Var = new zv3(getContext());
        this.n = zv3Var;
        op7.i(zv3Var);
        zv3 zv3Var2 = this.n;
        int e2 = e(this.X ? brb.y6 : brb.j5);
        this.g1 = e2;
        zv3Var2.setTextColor(e2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new dm(b3));
        asb.G(this.n, brb.k5, geVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : nd6.a0 ? 5 : 3) | 48);
        if (b == 2) {
            this.b1.addView(this.n, dve.t(-2, -2, (nd6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            l66 l66Var = new l66(getContext());
            this.v0 = l66Var;
            l66Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(e(brb.F5));
            this.v0.setBackColor(e(brb.G5));
            this.b1.addView(this.v0, dve.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(hm.o());
            this.w0.setGravity((nd6.a0 ? 5 : 3) | 48);
            asb.X(this.w0, brb.q5, geVar);
            this.w0.setTextSize(1, 14.0f);
            this.b1.addView(this.w0, dve.t(-2, -2, (nd6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = brb.M5;
            this.c1 = i4;
            this.V0 = e(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(brb.b0(hm.L(18.0f), this.V0));
            }
            this.b1.addView(this.r, dve.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), wqbVar);
            radialProgressView.setSize(hm.L(32.0f));
            radialProgressView.setProgressColor(e(brb.N5));
            this.r.addView(radialProgressView, dve.e(86, 86, 17));
        } else {
            zv3 zv3Var3 = this.d;
            if (zv3Var3 != null) {
                this.x.addView(zv3Var3, dve.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, dve.t(-2, -2, (this.X ? 1 : nd6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, dve.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        zv3 zv3Var4 = this.n;
        byte b6 = 8;
        if (isEmpty) {
            zv3Var4.setVisibility(8);
        } else {
            zv3Var4.setText(this.U);
            this.n.setVisibility(0);
        }
        if (this.Q != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.Q;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    be beVar = new be(getContext(), wqbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    beVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    beVar.setTag(Integer.valueOf(i5));
                    this.O0.add(beVar);
                    this.x.addView(beVar, dve.o(-1, 50));
                    final byte b7 = 2;
                    beVar.setOnClickListener(new View.OnClickListener(this) { // from class: wd
                        public final /* synthetic */ ie b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b7;
                            ie ieVar = this.b;
                            switch (b42) {
                                case 0:
                                    ieVar.dismiss();
                                    break;
                                case 1:
                                    new y1b(ieVar.getContext(), ieVar.S0).show();
                                    break;
                                default:
                                    DialogInterface.OnClickListener onClickListener = ieVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(ieVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    ieVar.dismiss();
                                    break;
                            }
                        }
                    });
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, dve.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                mk9.p(textPaint, hm.L(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + hm.L(24.0f) + f4) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += hm.L(8.0f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + hm.L(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += hm.L(8.0f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + hm.L(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += hm.L(8.0f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + hm.L(24.0f) + measureText);
                }
                if (measureText > hm.q.x - hm.L(64.0f)) {
                    if (!this.K0 || this.m0 == null || this.o0 == null || this.q0 == null || this.s0 == null) {
                        this.J0 = true;
                    } else {
                        this.L0 = true;
                    }
                }
            }
            if (this.J0) {
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                this.u0 = linearLayout2;
            } else {
                this.u0 = new zd(b3, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView4 != null) {
                viewGroup2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(f2));
                this.u0.setTranslationY(-hm.L(6.0f));
            } else {
                viewGroup2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            }
            this.b1.addView(this.u0, dve.o(-1, this.L0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-hm.L(8.0f));
            }
            if (this.m0 != null) {
                f5 = 64.0f;
                ae aeVar = new ae(getContext(), b3);
                aeVar.setMinWidth(hm.L(64.0f));
                aeVar.setTag(-1);
                aeVar.setTextSize(1, 16.0f);
                asb.X(aeVar, this.J, geVar);
                aeVar.setGravity(17);
                aeVar.setTypeface(hm.o());
                aeVar.setText(this.m0);
                f6 = 6.0f;
                aeVar.setBackground(brb.H0(hm.L(f3), e(this.J)));
                aeVar.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.u0;
                f7 = 12.0f;
                if (z6) {
                    viewGroup3.addView(aeVar, dve.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(aeVar, dve.e(-2, 40, 53));
                }
                aeVar.setOnClickListener(new t(this, aeVar, b6));
            } else {
                f5 = 64.0f;
                f6 = 6.0f;
                f7 = 12.0f;
            }
            if (this.o0 != null) {
                ae aeVar2 = new ae(getContext(), 1 == true ? 1 : 0);
                aeVar2.setMinWidth(hm.L(f5));
                aeVar2.setTag(-2);
                aeVar2.setTextSize(1, 16.0f);
                asb.X(aeVar2, this.J, geVar);
                aeVar2.setGravity(17);
                aeVar2.setTypeface(hm.o());
                aeVar2.setEllipsize(TextUtils.TruncateAt.END);
                aeVar2.setSingleLine(true);
                aeVar2.setText(this.o0.toString());
                aeVar2.setBackground(brb.H0(hm.L(f3), e(this.J)));
                aeVar2.setPadding(hm.L(f7), 0, hm.L(f7), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(aeVar2, 0, dve.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(aeVar2, dve.e(-2, 40, 53));
                }
                aeVar2.setOnClickListener(new t(this, aeVar2, (byte) 9));
            }
            if (this.s0 != null) {
                ae aeVar3 = new ae(getContext(), (byte) 2);
                aeVar3.setMinWidth(hm.L(f5));
                aeVar3.setTag(-3);
                aeVar3.setTextSize(1, 16.0f);
                asb.X(aeVar3, this.J, geVar);
                aeVar3.setGravity(17);
                aeVar3.setTypeface(hm.o());
                aeVar3.setEllipsize(TextUtils.TruncateAt.END);
                aeVar3.setSingleLine(true);
                aeVar3.setText(this.s0.toString());
                aeVar3.setBackground(brb.H0(hm.L(f3), e(this.J)));
                aeVar3.setPadding(hm.L(f7), 0, hm.L(f7), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(aeVar3, 1, dve.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(aeVar3, dve.e(-2, 40, 51));
                }
                aeVar3.setOnClickListener(new t(this, aeVar3, b5));
            }
            if (this.q0 != null) {
                ae aeVar4 = new ae(getContext(), b2);
                aeVar4.setMinWidth(hm.L(f5));
                aeVar4.setTag(-4);
                aeVar4.setTextSize(1, 16.0f);
                asb.X(aeVar4, this.J, geVar);
                aeVar4.setGravity(17);
                aeVar4.setTypeface(hm.o());
                aeVar4.setEllipsize(TextUtils.TruncateAt.END);
                aeVar4.setSingleLine(true);
                aeVar4.setText(this.q0.toString());
                aeVar4.setBackground(brb.H0(hm.L(f3), e(this.J)));
                aeVar4.setPadding(hm.L(f7), 0, hm.L(f7), 0);
                boolean z9 = this.J0;
                ViewGroup viewGroup6 = this.u0;
                if (z9) {
                    viewGroup6.addView(aeVar4, 0, dve.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(aeVar4, dve.e(-2, 40, 53));
                }
                aeVar4.setOnClickListener(new t(this, aeVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = hm.L(f6);
                }
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
        layoutParams3.copyFrom(window.getAttributes());
        if (this.Y0) {
            layoutParams3.width = -1;
            layoutParams3.height = -1;
            layoutParams3.flags |= 1024;
            this.M = hm.q.x;
            this.b1.getLayoutParams().width = d();
            window.setWindowAnimations(R.style.DialogNoAnimation);
        } else if (b == 3) {
            layoutParams3.width = -1;
        } else {
            if (this.Q0) {
                layoutParams3.dimAmount = this.R0;
                layoutParams3.flags |= 2;
            } else {
                layoutParams3.dimAmount = f4;
                layoutParams3.flags ^= 2;
            }
            this.M = hm.q.x;
            layoutParams3.width = d();
        }
        View view3 = this.b;
        if (view3 != null && this.z0 && a(view3)) {
            layoutParams3.flags &= -131073;
            layoutParams3.softInputMode = 16;
        } else {
            layoutParams3.flags |= 131072;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams3.layoutInDisplayCutoutMode = 0;
        }
        if (this.U0) {
            hm.j2(new zf2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    public final l11 g(int i, boolean z, boolean z2) {
        View c = c(i);
        if (z2) {
            this.k0 = false;
        }
        vd vdVar = new vd(c, (byte) 0);
        ec7 ec7Var = new ec7((Object) this, (Object) c, z, (byte) 4);
        l11 l11Var = new l11();
        l11Var.a = vdVar;
        l11Var.c = ec7Var;
        return l11Var;
    }

    public final void h() {
        TextView textView = (TextView) c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, this.j1);
        }
    }

    public final void i(int i, boolean z) {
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? op7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new y7(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    public final void j(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.A0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void k(boolean z) {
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

    public final void l(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.O0;
            if (i < arrayList.size()) {
                be beVar = (be) arrayList.get(i);
                beVar.a.setTextColor(i2);
                beVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void m(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            zv3 zv3Var = this.n;
            if (isEmpty) {
                zv3Var.setVisibility(8);
            } else {
                zv3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void n(int i) {
        this.h0 = i;
        l66 l66Var = this.v0;
        if (l66Var != null) {
            l66Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void o(int i) {
        this.h1 = true;
        osa osaVar = this.f;
        if (osaVar != null) {
            osaVar.setTextColor(i);
        }
        zv3 zv3Var = this.n;
        if (zv3Var != null) {
            zv3Var.setTextColor(i);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        d36 d36Var = this.x0;
        if (d36Var != null) {
            d36Var.v(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f(true);
        op7.e().b(this, op7.l4);
    }

    public final void p() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = nd6.M0(2131744457, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131744458, null);
            alertDialog$Builder.j(nd6.M0(2131742833, null), null);
            alertDialog$Builder.g(nd6.M0(2131744466, null), new m0(this, (byte) 10));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void q(long j) {
        ud udVar = this.N0;
        hm.r(udVar);
        hm.d3(udVar, j);
    }

    public final void r() {
        t49 t49Var;
        int v0;
        if (this.e0 < 0 || this.a0 == null || (t49Var = this.l0) == null || t49Var.getAnimatedDrawable() == null || (v0 = brb.v0(this.e0, this.f0)) == this.d1) {
            return;
        }
        q49 animatedDrawable = this.l0.getAnimatedDrawable();
        for (Map.Entry entry : this.a0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                entry.setValue(Integer.valueOf(v0));
                animatedDrawable.L(v0, (String) entry.getKey());
            }
        }
        this.d1 = v0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        yd ydVar = this.w;
        if (ydVar != null) {
            ydVar.postDelayed(runnable, j);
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
        osa osaVar = this.f;
        if (osaVar != null) {
            osaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (hm.K1(getContext())) {
            this.i1 = false;
            super.show();
            FrameLayout frameLayout = this.r;
            if (frameLayout != null && this.g0 == 3) {
                frameLayout.setScaleX(0.0f);
                this.r.setScaleY(0.0f);
                this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
            }
            this.X0 = System.currentTimeMillis();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        yd ydVar = this.w;
        if (ydVar != null) {
            ydVar.removeCallbacks(runnable);
        }
    }

    public ie(Context context) {
        this(3, null, context);
    }
}
