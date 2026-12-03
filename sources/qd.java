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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class qd extends Dialog implements Drawable.Callback, as7 {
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
    public qd L;
    public boolean L0;
    public int M;
    public final cd M0;
    public DialogInterface.OnClickListener N;
    public final cd N0;
    public DialogInterface.OnDismissListener O;
    public final ArrayList O0;
    public qic P;
    public float P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public float R0;
    public CharSequence S;
    public final stb S0;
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
    public gf0 a1;
    public View b;
    public short b0;
    public ld b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public yw3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public int e1;
    public lva f;
    public stb f0;
    public int f1;
    public final byte g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final od j1;
    public boolean k0;
    public o79 l0;
    public CharSequence m0;
    public yw3 n;
    public nd n0;
    public String o0;
    public nd p0;
    public String q0;
    public FrameLayout r;
    public fo9 r0;
    public FrameLayout s;
    public String s0;
    public nd t0;
    public ViewGroup u0;
    public m86 v0;
    public gd w;
    public TextView w0;
    public LinearLayout x;
    public e56 x0;
    public kd y;
    public final int[] y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public qd(int i, stb stbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = wtb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        byte b = 0;
        this.M0 = new cd(this, b);
        this.N0 = new cd(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.j1 = new od(this, b);
        this.S0 = stbVar;
        this.g0 = i;
        int i2 = wtb.h5;
        this.c1 = i2;
        int e = e(i2);
        this.V0 = e;
        Object[] objArr = pl.B(e) < 0.721f;
        this.U0 = mka.o() >= 2 && hc6.e(256) && objArr == true;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.U0) {
            Drawable e2 = a10.e(context, R.drawable.popup_fixed_alert4);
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
            pl.f3(new cd(this, (byte) 0), currentTimeMillis - j);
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
        int min = Math.min(pl.Q1() ? pl.P1() ? pl.M(446.0f) : pl.M(496.0f) : pl.M(356.0f), (pl.q.x - pl.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yw3 yw3Var;
        if (i != es7.l4 || (yw3Var = this.n) == null) {
            return;
        }
        yw3Var.invalidate();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Bitmap bitmap;
        qic qicVar = this.P;
        if (qicVar != null) {
            this.P = null;
            qicVar.a(new cd(this, (byte) 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        es7.e().n(this, es7.l4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        qd qdVar = this.L;
        if (qdVar != null) {
            qdVar.dismiss();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        pl.r(this.N0);
        if (this.F0 == null || (bitmap = this.D0) == null) {
            return;
        }
        bitmap.recycle();
        this.F0 = null;
        this.G0 = null;
        this.D0 = null;
    }

    public int e(int i) {
        return wtb.v0(i, this.S0);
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
        ld ldVar = new ld(this, getContext());
        this.b1 = ldVar;
        ldVar.setOrientation(1);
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
            ld ldVar2 = this.b1;
            int M = pl.M(8.0f);
            float M2 = pl.M(20.0f);
            gj gjVar = aoc.a;
            ldVar2.setOutlineProvider(new ync(M, M2));
            this.b1.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.b1;
        boolean z3 = this.Y0;
        stb stbVar = this.S0;
        if (z3) {
            if (this.Z0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.Z0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ed
                    public final /* synthetic */ qd b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        qd qdVar = this.b;
                        switch (b4) {
                            case 0:
                                qdVar.dismiss();
                                break;
                            case 1:
                                new w4b(qdVar.getContext(), qdVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = qdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(qdVar, ((Integer) view.getTag()).intValue());
                                }
                                qdVar.dismiss();
                                break;
                        }
                    }
                });
            }
            if (this.a1 == null) {
                gf0 gf0Var = new gf0(ygc.t0, stbVar, getContext());
                this.a1 = gf0Var;
                d5f.a(gf0Var);
                gf0 gf0Var2 = this.a1;
                final char c = 1 == true ? 1 : 0;
                gf0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ed
                    public final /* synthetic */ qd b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = c;
                        qd qdVar = this.b;
                        switch (b4) {
                            case 0:
                                qdVar.dismiss();
                                break;
                            case 1:
                                new w4b(qdVar.getContext(), qdVar.S0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = qdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(qdVar, ((Integer) view.getTag()).intValue());
                                }
                                qdVar.dismiss();
                                break;
                        }
                    }
                });
            }
            pl.D2(this.b1);
            pl.D2(this.a1);
            this.Z0.addView(this.b1, sye.e(-2, -2, 17));
            this.Z0.addView(this.a1, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.Z0;
        }
        if (z) {
            if (this.Y0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = es7.D1;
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
                this.b1.addView(this.W, sye.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            o79 o79Var = new o79(getContext());
            this.l0 = o79Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                o79Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof zy) {
                    zy zyVar = (zy) drawable2;
                    this.l0.addOnAttachStateChangeListener(new fd(zyVar, b3));
                    zyVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    o79Var.setImageResource(i);
                } else {
                    o79Var.setAutoRepeat(this.T0);
                    o79 o79Var2 = this.l0;
                    int i2 = this.Y;
                    byte b4 = this.Z;
                    o79Var2.f(i2, b4, b4, null);
                    if (this.a0 != null) {
                        l79 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.C();
                        }
                        this.d1 = this.d0;
                    }
                    this.l0.d();
                }
            }
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
                this.l0.setBackground(new pd(this.l0, this.d0, pl.M(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i3 = this.e0;
                o79 o79Var3 = this.l0;
                if (i3 >= 0) {
                    uub.B(o79Var3, wtb.c0(pl.M(10.0f), 0, this.d0), uub.M(this.e0), this.f0);
                } else {
                    o79Var3.setBackground(wtb.c0(pl.M(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            o79 o79Var4 = this.l0;
            if (z4) {
                o79Var4.setTranslationY(pl.M(16.0f));
            } else {
                o79Var4.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.l0, sye.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        byte b5 = 10;
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.b1.addView(frameLayout2, sye.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            lva lvaVar = new lva(null, getContext(), false);
            this.f = lvaVar;
            es7.i(lvaVar);
            lva lvaVar2 = this.f;
            lvaVar2.s = (byte) 3;
            lvaVar2.setText(this.S);
            lva lvaVar3 = this.f;
            int e = e(wtb.j5);
            this.f1 = e;
            lvaVar3.setTextColor(e);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(pl.o());
            this.f.setGravity((this.X ? 1 : qf6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout3 = this.s;
            lva lvaVar4 = this.f;
            boolean z5 = this.X;
            frameLayout3.addView(lvaVar4, sye.d(-2, -2.0f, (z5 ? 1 : qf6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z5 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f2 = 4.0f;
        }
        String str2 = this.T;
        od odVar = this.j1;
        if (str2 != null) {
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            uub.X(this.h, wtb.J5, odVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((qf6.a0 ? 5 : 3) | 48);
            f3 = 20.0f;
            this.b1.addView(this.h, sye.t(-2, -2, (qf6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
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
            gd gdVar = new gd(this, getContext(), b3);
            this.w = gdVar;
            gdVar.setVerticalScrollBarEnabled(false);
            pl.w3(this.w, e(wtb.A5));
            this.b1.addView(this.w, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        yw3 yw3Var = new yw3(getContext());
        this.n = yw3Var;
        es7.i(yw3Var);
        yw3 yw3Var2 = this.n;
        int e2 = e(this.X ? wtb.y6 : wtb.j5);
        this.g1 = e2;
        yw3Var2.setTextColor(e2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new ll(b3));
        uub.G(this.n, wtb.k5, odVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : qf6.a0 ? 5 : 3) | 48);
        if (b == 2) {
            this.b1.addView(this.n, sye.t(-2, -2, (qf6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            m86 m86Var = new m86(getContext());
            this.v0 = m86Var;
            m86Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(e(wtb.F5));
            this.v0.setBackColor(e(wtb.G5));
            this.b1.addView(this.v0, sye.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(pl.o());
            this.w0.setGravity((qf6.a0 ? 5 : 3) | 48);
            uub.X(this.w0, wtb.q5, odVar);
            this.w0.setTextSize(1, 14.0f);
            this.b1.addView(this.w0, sye.t(-2, -2, (qf6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = wtb.M5;
            this.c1 = i4;
            this.V0 = e(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(wtb.b0(pl.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, sye.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), stbVar);
            radialProgressView.setSize(pl.M(32.0f));
            radialProgressView.setProgressColor(e(wtb.N5));
            this.r.addView(radialProgressView, sye.e(86, 86, 17));
        } else {
            yw3 yw3Var3 = this.d;
            if (yw3Var3 != null) {
                this.x.addView(yw3Var3, sye.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, sye.t(-2, -2, (this.X ? 1 : qf6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        yw3 yw3Var4 = this.n;
        byte b6 = 8;
        if (isEmpty) {
            yw3Var4.setVisibility(8);
        } else {
            yw3Var4.setText(this.U);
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
                    jd jdVar = new jd(getContext(), stbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    jdVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    jdVar.setTag(Integer.valueOf(i5));
                    this.O0.add(jdVar);
                    this.x.addView(jdVar, sye.o(-1, 50));
                    final byte b7 = 2;
                    jdVar.setOnClickListener(new View.OnClickListener(this) { // from class: ed
                        public final /* synthetic */ qd b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b7;
                            qd qdVar = this.b;
                            switch (b42) {
                                case 0:
                                    qdVar.dismiss();
                                    break;
                                case 1:
                                    new w4b(qdVar.getContext(), qdVar.S0).show();
                                    break;
                                default:
                                    DialogInterface.OnClickListener onClickListener = qdVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(qdVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    qdVar.dismiss();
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
            this.x.addView(this.b, sye.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                ep9.o(textPaint, pl.M(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + pl.M(24.0f) + f4) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += pl.M(8.0f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + pl.M(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += pl.M(8.0f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + pl.M(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += pl.M(8.0f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + pl.M(24.0f) + measureText);
                }
                if (measureText > pl.q.x - pl.M(64.0f)) {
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
                this.u0 = new hd(b3, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView4 != null) {
                viewGroup2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(f2));
                this.u0.setTranslationY(-pl.M(6.0f));
            } else {
                viewGroup2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            }
            this.b1.addView(this.u0, sye.o(-1, this.L0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-pl.M(8.0f));
            }
            if (this.m0 != null) {
                f5 = 64.0f;
                id idVar = new id(getContext(), b3);
                idVar.setMinWidth(pl.M(64.0f));
                idVar.setTag(-1);
                idVar.setTextSize(1, 16.0f);
                uub.X(idVar, this.J, odVar);
                idVar.setGravity(17);
                idVar.setTypeface(pl.o());
                idVar.setText(this.m0);
                f6 = 6.0f;
                idVar.setBackground(wtb.H0(pl.M(f3), e(this.J)));
                idVar.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.u0;
                f7 = 12.0f;
                if (z6) {
                    viewGroup3.addView(idVar, sye.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(idVar, sye.e(-2, 40, 53));
                }
                idVar.setOnClickListener(new t(this, idVar, b6));
            } else {
                f5 = 64.0f;
                f6 = 6.0f;
                f7 = 12.0f;
            }
            if (this.o0 != null) {
                id idVar2 = new id(getContext(), 1 == true ? 1 : 0);
                idVar2.setMinWidth(pl.M(f5));
                idVar2.setTag(-2);
                idVar2.setTextSize(1, 16.0f);
                uub.X(idVar2, this.J, odVar);
                idVar2.setGravity(17);
                idVar2.setTypeface(pl.o());
                idVar2.setEllipsize(TextUtils.TruncateAt.END);
                idVar2.setSingleLine(true);
                idVar2.setText(this.o0.toString());
                idVar2.setBackground(wtb.H0(pl.M(f3), e(this.J)));
                idVar2.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(idVar2, 0, sye.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(idVar2, sye.e(-2, 40, 53));
                }
                idVar2.setOnClickListener(new t(this, idVar2, (byte) 9));
            }
            if (this.s0 != null) {
                id idVar3 = new id(getContext(), (byte) 2);
                idVar3.setMinWidth(pl.M(f5));
                idVar3.setTag(-3);
                idVar3.setTextSize(1, 16.0f);
                uub.X(idVar3, this.J, odVar);
                idVar3.setGravity(17);
                idVar3.setTypeface(pl.o());
                idVar3.setEllipsize(TextUtils.TruncateAt.END);
                idVar3.setSingleLine(true);
                idVar3.setText(this.s0.toString());
                idVar3.setBackground(wtb.H0(pl.M(f3), e(this.J)));
                idVar3.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(idVar3, 1, sye.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(idVar3, sye.e(-2, 40, 51));
                }
                idVar3.setOnClickListener(new t(this, idVar3, b5));
            }
            if (this.q0 != null) {
                id idVar4 = new id(getContext(), b2);
                idVar4.setMinWidth(pl.M(f5));
                idVar4.setTag(-4);
                idVar4.setTextSize(1, 16.0f);
                uub.X(idVar4, this.J, odVar);
                idVar4.setGravity(17);
                idVar4.setTypeface(pl.o());
                idVar4.setEllipsize(TextUtils.TruncateAt.END);
                idVar4.setSingleLine(true);
                idVar4.setText(this.q0.toString());
                idVar4.setBackground(wtb.H0(pl.M(f3), e(this.J)));
                idVar4.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z9 = this.J0;
                ViewGroup viewGroup6 = this.u0;
                if (z9) {
                    viewGroup6.addView(idVar4, 0, sye.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(idVar4, sye.e(-2, 40, 53));
                }
                idVar4.setOnClickListener(new t(this, idVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = pl.M(f6);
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
            this.M = pl.q.x;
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
            this.M = pl.q.x;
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
            pl.l2(new kg2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    public final k11 g(int i, boolean z, boolean z2) {
        View c = c(i);
        if (z2) {
            this.k0 = false;
        }
        dd ddVar = new dd(c, (byte) 0);
        ie7 ie7Var = new ie7((Object) this, (Object) c, z, (byte) 4);
        k11 k11Var = new k11();
        k11Var.a = ddVar;
        k11Var.c = ie7Var;
        return k11Var;
    }

    public final void h() {
        TextView textView = (TextView) c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, this.j1);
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
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? es7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new y7(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            ve4.g(e, true);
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
                jd jdVar = (jd) arrayList.get(i);
                jdVar.a.setTextColor(i2);
                jdVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void m(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            yw3 yw3Var = this.n;
            if (isEmpty) {
                yw3Var.setVisibility(8);
            } else {
                yw3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void n(int i) {
        this.h0 = i;
        m86 m86Var = this.v0;
        if (m86Var != null) {
            m86Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void o(int i) {
        this.h1 = true;
        lva lvaVar = this.f;
        if (lvaVar != null) {
            lvaVar.setTextColor(i);
        }
        yw3 yw3Var = this.n;
        if (yw3Var != null) {
            yw3Var.setTextColor(i);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        e56 e56Var = this.x0;
        if (e56Var != null) {
            e56Var.n(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f(true);
        es7.e().b(this, es7.l4);
    }

    public final void p() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = qf6.M0(2131744473, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131744474, null);
            alertDialog$Builder.j(qf6.M0(2131742849, null), null);
            alertDialog$Builder.g(qf6.M0(2131744482, null), new m0(this, (byte) 8));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void q(long j) {
        cd cdVar = this.N0;
        pl.r(cdVar);
        pl.f3(cdVar, j);
    }

    public final void r() {
        o79 o79Var;
        int v0;
        if (this.e0 < 0 || this.a0 == null || (o79Var = this.l0) == null || o79Var.getAnimatedDrawable() == null || (v0 = wtb.v0(this.e0, this.f0)) == this.d1) {
            return;
        }
        l79 animatedDrawable = this.l0.getAnimatedDrawable();
        for (Map.Entry entry : this.a0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                entry.setValue(Integer.valueOf(v0));
                animatedDrawable.M(v0, (String) entry.getKey());
            }
        }
        this.d1 = v0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        gd gdVar = this.w;
        if (gdVar != null) {
            gdVar.postDelayed(runnable, j);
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
        lva lvaVar = this.f;
        if (lvaVar != null) {
            lvaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (pl.M1(getContext())) {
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
        gd gdVar = this.w;
        if (gdVar != null) {
            gdVar.removeCallbacks(runnable);
        }
    }

    public qd(Context context) {
        this(3, null, context);
    }
}
