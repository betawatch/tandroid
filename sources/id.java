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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class id extends Dialog implements Drawable.Callback, hq7 {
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
    public id L;
    public boolean L0;
    public int M;
    public final uc M0;
    public DialogInterface.OnClickListener N;
    public final uc N0;
    public DialogInterface.OnDismissListener O;
    public final ArrayList O0;
    public ngc P;
    public float P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public float R0;
    public CharSequence S;
    public final trb S0;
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
    public ie0 a1;
    public View b;
    public short b0;
    public dd b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public gv3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public int e1;
    public nta f;
    public trb f0;
    public int f1;
    public final byte g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final gd j1;
    public boolean k0;
    public s59 l0;
    public CharSequence m0;
    public gv3 n;
    public fd n0;
    public String o0;
    public fd p0;
    public String q0;
    public FrameLayout r;
    public mm9 r0;
    public FrameLayout s;
    public String s0;
    public fd t0;
    public ViewGroup u0;
    public u66 v0;
    public yc w;
    public TextView w0;
    public LinearLayout x;
    public l36 x0;
    public cd y;
    public final int[] y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public id(int i, trb trbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = xrb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        byte b = 0;
        this.M0 = new uc(this, b);
        this.N0 = new uc(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.j1 = new gd(this, b);
        this.S0 = trbVar;
        this.g0 = i;
        int i2 = xrb.h5;
        this.c1 = i2;
        int e = e(i2);
        this.V0 = e;
        Object[] objArr = hl.B(e) < 0.721f;
        this.U0 = qia.o() >= 2 && oa6.e(256) && objArr == true;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.U0) {
            Drawable e2 = b00.e(context, R.drawable.popup_fixed_alert4);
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
            hl.e3(new uc(this, (byte) 0), currentTimeMillis - j);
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
        int min = Math.min(hl.P1() ? hl.O1() ? hl.M(446.0f) : hl.M(496.0f) : hl.M(356.0f), (hl.q.x - hl.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gv3 gv3Var;
        if (i != lq7.l4 || (gv3Var = this.n) == null) {
            return;
        }
        gv3Var.invalidate();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Bitmap bitmap;
        ngc ngcVar = this.P;
        if (ngcVar != null) {
            this.P = null;
            ngcVar.a(new uc(this, (byte) 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        lq7.e().n(this, lq7.l4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        id idVar = this.L;
        if (idVar != null) {
            idVar.dismiss();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        hl.r(this.N0);
        if (this.F0 == null || (bitmap = this.D0) == null) {
            return;
        }
        bitmap.recycle();
        this.F0 = null;
        this.G0 = null;
        this.D0 = null;
    }

    public int e(int i) {
        return xrb.v0(i, this.S0);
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
        dd ddVar = new dd(this, getContext());
        this.b1 = ddVar;
        ddVar.setOrientation(1);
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
            dd ddVar2 = this.b1;
            int M = hl.M(8.0f);
            float M2 = hl.M(20.0f);
            yi yiVar = xlc.a;
            ddVar2.setOutlineProvider(new vlc(M, M2));
            this.b1.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.b1;
        boolean z3 = this.Y0;
        trb trbVar = this.S0;
        if (z3) {
            if (this.Z0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.Z0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wc
                    public final /* synthetic */ id b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        id idVar = this.b;
                        switch (b4) {
                            case 0:
                                idVar.dismiss();
                                break;
                            case 1:
                                new y2b(idVar.getContext(), idVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = idVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(idVar, ((Integer) view.getTag()).intValue());
                                }
                                idVar.dismiss();
                                break;
                        }
                    }
                });
            }
            if (this.a1 == null) {
                ie0 ie0Var = new ie0(wec.t0, trbVar, getContext());
                this.a1 = ie0Var;
                c3f.a(ie0Var);
                ie0 ie0Var2 = this.a1;
                final char c = 1 == true ? 1 : 0;
                ie0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wc
                    public final /* synthetic */ id b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = c;
                        id idVar = this.b;
                        switch (b4) {
                            case 0:
                                idVar.dismiss();
                                break;
                            case 1:
                                new y2b(idVar.getContext(), idVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = idVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(idVar, ((Integer) view.getTag()).intValue());
                                }
                                idVar.dismiss();
                                break;
                        }
                    }
                });
            }
            hl.C2(this.b1);
            hl.C2(this.a1);
            this.Z0.addView(this.b1, rwe.e(-2, -2, 17));
            this.Z0.addView(this.a1, rwe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.Z0;
        }
        if (z) {
            if (this.Y0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = lq7.D1;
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
                this.b1.addView(this.W, rwe.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            s59 s59Var = new s59(getContext());
            this.l0 = s59Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                s59Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof yx) {
                    yx yxVar = (yx) drawable2;
                    this.l0.addOnAttachStateChangeListener(new xc(yxVar, b3));
                    yxVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    s59Var.setImageResource(i);
                } else {
                    s59Var.setAutoRepeat(this.T0);
                    s59 s59Var2 = this.l0;
                    int i2 = this.Y;
                    byte b4 = this.Z;
                    s59Var2.f(i2, b4, b4, null);
                    if (this.a0 != null) {
                        p59 animatedDrawable = this.l0.getAnimatedDrawable();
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
                this.l0.setBackground(new hd(this.l0, this.d0, hl.M(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i3 = this.e0;
                s59 s59Var3 = this.l0;
                if (i3 >= 0) {
                    vsb.B(s59Var3, xrb.c0(hl.M(10.0f), 0, this.d0), vsb.M(this.e0), this.f0);
                } else {
                    s59Var3.setBackground(xrb.c0(hl.M(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            s59 s59Var4 = this.l0;
            if (z4) {
                s59Var4.setTranslationY(hl.M(16.0f));
            } else {
                s59Var4.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.l0, rwe.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        byte b5 = 10;
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.b1.addView(frameLayout2, rwe.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            nta ntaVar = new nta(null, getContext(), false);
            this.f = ntaVar;
            lq7.i(ntaVar);
            nta ntaVar2 = this.f;
            ntaVar2.s = (byte) 3;
            ntaVar2.setText(this.S);
            nta ntaVar3 = this.f;
            int e = e(xrb.j5);
            this.f1 = e;
            ntaVar3.setTextColor(e);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(hl.o());
            this.f.setGravity((this.X ? 1 : xd6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout3 = this.s;
            nta ntaVar4 = this.f;
            boolean z5 = this.X;
            frameLayout3.addView(ntaVar4, rwe.d(-2, -2.0f, (z5 ? 1 : xd6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z5 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f2 = 4.0f;
        }
        String str2 = this.T;
        gd gdVar = this.j1;
        if (str2 != null) {
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            vsb.X(this.h, xrb.J5, gdVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((xd6.a0 ? 5 : 3) | 48);
            f3 = 20.0f;
            this.b1.addView(this.h, rwe.t(-2, -2, (xd6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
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
            yc ycVar = new yc(this, getContext(), b3);
            this.w = ycVar;
            ycVar.setVerticalScrollBarEnabled(false);
            hl.v3(this.w, e(xrb.A5));
            this.b1.addView(this.w, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        gv3 gv3Var = new gv3(getContext());
        this.n = gv3Var;
        lq7.i(gv3Var);
        gv3 gv3Var2 = this.n;
        int e2 = e(this.X ? xrb.y6 : xrb.j5);
        this.g1 = e2;
        gv3Var2.setTextColor(e2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new dl(b3));
        vsb.G(this.n, xrb.k5, gdVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : xd6.a0 ? 5 : 3) | 48);
        if (b == 2) {
            this.b1.addView(this.n, rwe.t(-2, -2, (xd6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            u66 u66Var = new u66(getContext());
            this.v0 = u66Var;
            u66Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(e(xrb.F5));
            this.v0.setBackColor(e(xrb.G5));
            this.b1.addView(this.v0, rwe.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(hl.o());
            this.w0.setGravity((xd6.a0 ? 5 : 3) | 48);
            vsb.X(this.w0, xrb.q5, gdVar);
            this.w0.setTextSize(1, 14.0f);
            this.b1.addView(this.w0, rwe.t(-2, -2, (xd6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = xrb.M5;
            this.c1 = i4;
            this.V0 = e(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(xrb.b0(hl.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, rwe.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), trbVar);
            radialProgressView.setSize(hl.M(32.0f));
            radialProgressView.setProgressColor(e(xrb.N5));
            this.r.addView(radialProgressView, rwe.e(86, 86, 17));
        } else {
            gv3 gv3Var3 = this.d;
            if (gv3Var3 != null) {
                this.x.addView(gv3Var3, rwe.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, rwe.t(-2, -2, (this.X ? 1 : xd6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, rwe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        gv3 gv3Var4 = this.n;
        byte b6 = 8;
        if (isEmpty) {
            gv3Var4.setVisibility(8);
        } else {
            gv3Var4.setText(this.U);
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
                    bd bdVar = new bd(getContext(), trbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    bdVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    bdVar.setTag(Integer.valueOf(i5));
                    this.O0.add(bdVar);
                    this.x.addView(bdVar, rwe.o(-1, 50));
                    final byte b7 = 2;
                    bdVar.setOnClickListener(new View.OnClickListener(this) { // from class: wc
                        public final /* synthetic */ id b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b7;
                            id idVar = this.b;
                            switch (b42) {
                                case 0:
                                    idVar.dismiss();
                                    break;
                                case 1:
                                    new y2b(idVar.getContext(), idVar.S0).show();
                                    break;
                                default:
                                    DialogInterface.OnClickListener onClickListener = idVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(idVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    idVar.dismiss();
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
            this.x.addView(this.b, rwe.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                jl9.o(textPaint, hl.M(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + hl.M(24.0f) + f4) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += hl.M(8.0f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + hl.M(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += hl.M(8.0f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + hl.M(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += hl.M(8.0f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + hl.M(24.0f) + measureText);
                }
                if (measureText > hl.q.x - hl.M(64.0f)) {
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
                this.u0 = new zc(b3, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView4 != null) {
                viewGroup2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(f2));
                this.u0.setTranslationY(-hl.M(6.0f));
            } else {
                viewGroup2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
            }
            this.b1.addView(this.u0, rwe.o(-1, this.L0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-hl.M(8.0f));
            }
            if (this.m0 != null) {
                f5 = 64.0f;
                ad adVar = new ad(getContext(), b3);
                adVar.setMinWidth(hl.M(64.0f));
                adVar.setTag(-1);
                adVar.setTextSize(1, 16.0f);
                vsb.X(adVar, this.J, gdVar);
                adVar.setGravity(17);
                adVar.setTypeface(hl.o());
                adVar.setText(this.m0);
                f6 = 6.0f;
                adVar.setBackground(xrb.H0(hl.M(f3), e(this.J)));
                adVar.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.u0;
                f7 = 12.0f;
                if (z6) {
                    viewGroup3.addView(adVar, rwe.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(adVar, rwe.e(-2, 40, 53));
                }
                adVar.setOnClickListener(new t(this, adVar, b6));
            } else {
                f5 = 64.0f;
                f6 = 6.0f;
                f7 = 12.0f;
            }
            if (this.o0 != null) {
                ad adVar2 = new ad(getContext(), 1 == true ? 1 : 0);
                adVar2.setMinWidth(hl.M(f5));
                adVar2.setTag(-2);
                adVar2.setTextSize(1, 16.0f);
                vsb.X(adVar2, this.J, gdVar);
                adVar2.setGravity(17);
                adVar2.setTypeface(hl.o());
                adVar2.setEllipsize(TextUtils.TruncateAt.END);
                adVar2.setSingleLine(true);
                adVar2.setText(this.o0.toString());
                adVar2.setBackground(xrb.H0(hl.M(f3), e(this.J)));
                adVar2.setPadding(hl.M(f7), 0, hl.M(f7), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(adVar2, 0, rwe.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(adVar2, rwe.e(-2, 40, 53));
                }
                adVar2.setOnClickListener(new t(this, adVar2, (byte) 9));
            }
            if (this.s0 != null) {
                ad adVar3 = new ad(getContext(), (byte) 2);
                adVar3.setMinWidth(hl.M(f5));
                adVar3.setTag(-3);
                adVar3.setTextSize(1, 16.0f);
                vsb.X(adVar3, this.J, gdVar);
                adVar3.setGravity(17);
                adVar3.setTypeface(hl.o());
                adVar3.setEllipsize(TextUtils.TruncateAt.END);
                adVar3.setSingleLine(true);
                adVar3.setText(this.s0.toString());
                adVar3.setBackground(xrb.H0(hl.M(f3), e(this.J)));
                adVar3.setPadding(hl.M(f7), 0, hl.M(f7), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(adVar3, 1, rwe.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(adVar3, rwe.e(-2, 40, 51));
                }
                adVar3.setOnClickListener(new t(this, adVar3, b5));
            }
            if (this.q0 != null) {
                ad adVar4 = new ad(getContext(), b2);
                adVar4.setMinWidth(hl.M(f5));
                adVar4.setTag(-4);
                adVar4.setTextSize(1, 16.0f);
                vsb.X(adVar4, this.J, gdVar);
                adVar4.setGravity(17);
                adVar4.setTypeface(hl.o());
                adVar4.setEllipsize(TextUtils.TruncateAt.END);
                adVar4.setSingleLine(true);
                adVar4.setText(this.q0.toString());
                adVar4.setBackground(xrb.H0(hl.M(f3), e(this.J)));
                adVar4.setPadding(hl.M(f7), 0, hl.M(f7), 0);
                boolean z9 = this.J0;
                ViewGroup viewGroup6 = this.u0;
                if (z9) {
                    viewGroup6.addView(adVar4, 0, rwe.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(adVar4, rwe.e(-2, 40, 53));
                }
                adVar4.setOnClickListener(new t(this, adVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = hl.M(f6);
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
            this.M = hl.q.x;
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
            this.M = hl.q.x;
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
            hl.k2(new df2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    public final m01 g(int i, boolean z, boolean z2) {
        View c = c(i);
        if (z2) {
            this.k0 = false;
        }
        vc vcVar = new vc(c, (byte) 0);
        jc7 jc7Var = new jc7((Object) this, (Object) c, z, (byte) 4);
        m01 m01Var = new m01();
        m01Var.a = vcVar;
        m01Var.c = jc7Var;
        return m01Var;
    }

    public final void h() {
        TextView textView = (TextView) c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, this.j1);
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? lq7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new y7(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            ed4.g(e, true);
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
                bd bdVar = (bd) arrayList.get(i);
                bdVar.a.setTextColor(i2);
                bdVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void m(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            gv3 gv3Var = this.n;
            if (isEmpty) {
                gv3Var.setVisibility(8);
            } else {
                gv3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void n(int i) {
        this.h0 = i;
        u66 u66Var = this.v0;
        if (u66Var != null) {
            u66Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void o(int i) {
        this.h1 = true;
        nta ntaVar = this.f;
        if (ntaVar != null) {
            ntaVar.setTextColor(i);
        }
        gv3 gv3Var = this.n;
        if (gv3Var != null) {
            gv3Var.setTextColor(i);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        l36 l36Var = this.x0;
        if (l36Var != null) {
            l36Var.u(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f(true);
        lq7.e().b(this, lq7.l4);
    }

    public final void p() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = xd6.M0(2131744481, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744482, null);
            alertDialog$Builder.j(xd6.M0(2131742857, null), null);
            alertDialog$Builder.g(xd6.M0(2131744490, null), new m0(this, (byte) 8));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void q(long j) {
        uc ucVar = this.N0;
        hl.r(ucVar);
        hl.e3(ucVar, j);
    }

    public final void r() {
        s59 s59Var;
        int v0;
        if (this.e0 < 0 || this.a0 == null || (s59Var = this.l0) == null || s59Var.getAnimatedDrawable() == null || (v0 = xrb.v0(this.e0, this.f0)) == this.d1) {
            return;
        }
        p59 animatedDrawable = this.l0.getAnimatedDrawable();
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
        yc ycVar = this.w;
        if (ycVar != null) {
            ycVar.postDelayed(runnable, j);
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
        nta ntaVar = this.f;
        if (ntaVar != null) {
            ntaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (hl.L1(getContext())) {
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
        yc ycVar = this.w;
        if (ycVar != null) {
            ycVar.removeCallbacks(runnable);
        }
    }

    public id(Context context) {
        this(3, null, context);
    }
}
