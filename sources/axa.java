// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Map;
import j$.util.Map$Entry$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class axa extends FrameLayout {
    public final qwa[] H;
    public final on I;
    public final rwa J;
    public final LinearLayout K;
    public final xo L;
    public final xo M;
    public final d79 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public x15[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final wue a;
    public wj5 a0;
    public final zwa b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final c4a[] d;
    public int d0;
    public final c4a e;
    public long e0;
    public final wwa f;
    public TLRPC.Document f0;
    public String g0;
    public final uwa h;
    public ArrayList h0;
    public tjf i0;
    public rjf j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final ywa[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public d79 q0;
    public final ysa r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final qwa[] y;

    public axa(Context context, final wue wueVar) {
        super(context);
        c4a[] c4aVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{ave.q1(0.08f, -1), ave.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = wueVar;
        zwa zwaVar = new zwa();
        this.b = zwaVar;
        Drawable e = c50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        zwaVar.g = e;
        setBackground(zwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, g2i.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new mxa(pm.M(24.0f), ave.q1(0.08f, -1)));
        frameLayout.addView(imageView, g2i.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new owa(this, b));
        u8i.a(imageView);
        ImageView m = of4.m(context, R.drawable.msg_close);
        m.setBackground(new mxa(pm.M(24.0f), ave.q1(0.08f, -1)));
        frameLayout.addView(m, g2i.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        m.setOnClickListener(new owa(this, b2));
        u8i.a(m);
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(rf6.M0(2131749621, null));
        addView(textView, g2i.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, g2i.e(-1, -1, ws7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, g2i.e(-1, -1, ws7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, g2i.e(-1, -1, ws7.D1));
        ysa ysaVar = new ysa(context);
        this.r = ysaVar;
        ysaVar.setGravity(17);
        ysaVar.setTextSize(1, 13.0f);
        ysaVar.setTextColor(-1);
        frameLayout2.addView(ysaVar, g2i.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        byte b3 = 2;
        layoutTransition.setDuration(2, 320L);
        byte b4 = 3;
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        t43 t43Var = t43.h;
        layoutTransition.setInterpolator(2, t43Var);
        layoutTransition.setInterpolator(3, t43Var);
        layoutTransition.setInterpolator(0, t43Var);
        layoutTransition.setInterpolator(1, t43Var);
        layoutTransition.setInterpolator(4, t43Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, t43Var);
        layoutTransition2.setInterpolator(3, t43Var);
        layoutTransition2.setInterpolator(0, t43Var);
        layoutTransition2.setInterpolator(1, t43Var);
        layoutTransition2.setInterpolator(4, t43Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new qwa[4];
        this.H = new qwa[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            qwa[] qwaVarArr = this.y;
            qwa qwaVar = new qwa(context);
            qwaVarArr[i2] = qwaVar;
            linearLayout3.addView(qwaVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new owa(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            qwa[] qwaVarArr2 = this.H;
            qwa qwaVar2 = new qwa(context);
            qwaVarArr2[i3] = qwaVar2;
            linearLayout4.addView(qwaVar2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new owa(this, b4));
        }
        this.n = new ywa[4];
        this.d = new c4a[6];
        int i4 = 0;
        while (true) {
            c4aVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            c4a c4aVar = new c4a(context);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new mxa(pm.M(24.0f), ave.q1(0.08f, -1)));
            c4aVar.addView(frameLayout5, g2i.d(-1, -1.0f, ws7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            wf0 wf0Var = new wf0(context);
            wf0Var.setImageResource(R.drawable.large_forge);
            wf0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(wf0Var, g2i.e(i5, i5, 17));
            if (b5 != 0) {
                wf0Var.setTranslationX(pm.M(-4.0f));
                vwa vwaVar = new vwa(context);
                c4aVar.c = vwaVar;
                vwaVar.e = pm.M(37.0f);
                vwaVar.a.setStrokeWidth(pm.O(4.66f));
                frameLayout5.addView(vwaVar, g2i.e(90, 90, 17));
                xo xoVar = new xo(context, false, false, false);
                c4aVar.b = xoVar;
                xoVar.getDrawable().r(false, true);
                xoVar.setTypeface(pm.o());
                xoVar.setTextColor(-1);
                xoVar.setTextSize(pm.M(14.0f));
                xoVar.setGravity(17);
                xoVar.setText("0%");
                frameLayout5.addView(xoVar, g2i.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            c4aVarArr[i4] = c4aVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = c4aVarArr[5];
        wwa wwaVar = new wwa(context);
        this.f = wwaVar;
        wwaVar.setVisibility(8);
        wwaVar.setAlpha(0.0f);
        addView(wwaVar, g2i.d(ws7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        uwa uwaVar = new uwa(context, this.d);
        this.h = uwaVar;
        addView(uwaVar, g2i.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        on onVar = new on(context);
        this.I = onVar;
        onVar.setTextSize(1, 12.0f);
        onVar.setTypeface(pm.o());
        onVar.setText(pm.J2(rf6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
        onVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        onVar.setGravity(17);
        onVar.setTextColor(-1);
        onVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        onVar.setBackground(new mxa(pm.M(14.0f), ave.q1(0.08f, -1)));
        u8i.b(onVar, 0.02f, 1.2f);
        this.U.addView(onVar, g2i.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        onVar.setOnClickListener(new View.OnClickListener(this) { // from class: pwa
            public final /* synthetic */ axa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        axa axaVar = this.b;
                        if (axaVar.I.getAlpha() >= 1.0f && !axaVar.m0 && !axaVar.o0 && axaVar.h0 != null) {
                            new iua(axaVar.getContext(), wueVar, axaVar.d0, axaVar.g0, axaVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        axa axaVar2 = this.b;
                        LinearLayout linearLayout5 = axaVar2.K;
                        ywa[] ywaVarArr = axaVar2.n;
                        if (axaVar2.getAlpha() >= 1.0f && !axaVar2.m0) {
                            if (axaVar2.o0) {
                                axaVar2.b(axaVar2.d0, axaVar2.e0, axaVar2.f0, axaVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < ywaVarArr.length) {
                                        ywa ywaVar = ywaVarArr[i6];
                                        if (ywaVar != null) {
                                            fwc fwcVar = ywaVar.r;
                                            if ((fwcVar != null ? fwcVar : null) != null) {
                                                arrayList.add(fwcVar != null ? fwcVar : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && axaVar2.i0 != null) {
                                        for (ywa ywaVar2 : ywaVarArr) {
                                            if (ywaVar2 != null && ywaVar2.n) {
                                                c41 I = new j41(axaVar2, wueVar).I(R.raw.timer_toast, rf6.M0(2131749639, null), rf6.M0(2131749638, null));
                                                h31 h31Var = I.e;
                                                if (h31Var instanceof z31) {
                                                    z31 z31Var = (z31) h31Var;
                                                    aa6 aa6Var = z31Var.b;
                                                    aa6 aa6Var2 = z31Var.c;
                                                    aa6Var.setTextSize(1, 15.0f);
                                                    aa6Var2.setTextSize(1, 15.0f);
                                                    aa6Var.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                    aa6Var2.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                }
                                                axa.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = axaVar2.O;
                                        axaVar2.m0 = true;
                                        axaVar2.o0 = false;
                                        wj5 wj5Var = axaVar2.a0;
                                        if (wj5Var != null) {
                                            wj5Var.f(true);
                                            axaVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        axaVar2.P.setText(rf6.a0(null, null, 2131749642, fc.R0(axaVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < ywaVarArr.length; i7++) {
                                            ywa ywaVar3 = ywaVarArr[i7];
                                            if (ywaVar3 != null) {
                                                ywaVar3.setClickable(false);
                                                ywa ywaVar4 = ywaVarArr[i7];
                                                fwc fwcVar2 = ywaVar4.r;
                                                if (fwcVar2 == null) {
                                                    fwcVar2 = null;
                                                }
                                                if (fwcVar2 == null) {
                                                    ywaVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < ywaVarArr.length) {
                                                ywa ywaVar5 = ywaVarArr[i8];
                                                if (ywaVar5 != null) {
                                                    fwc fwcVar3 = ywaVar5.r;
                                                    if ((fwcVar3 != null ? fwcVar3 : null) != null) {
                                                        if (fwcVar3 == null) {
                                                            fwcVar3 = null;
                                                        }
                                                        textView2.setText(fwcVar3.title + " #" + rf6.E(fwcVar3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        axaVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        axaVar2.V.animate().alpha(1.0f).start();
                                        axaVar2.T.animate().alpha(0.25f).start();
                                        axaVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (ywa ywaVar6 : ywaVarArr) {
                                            fwc fwcVar4 = ywaVar6.r;
                                            if ((fwcVar4 != null ? fwcVar4 : null) != null) {
                                                if (fwcVar4 == null) {
                                                    fwcVar4 = null;
                                                }
                                                arrayList2.add(fwcVar4);
                                            }
                                        }
                                        axaVar2.i0.a(arrayList2, new cd7(axaVar2, arrayList2, (byte) 14), new jva(axaVar2, (byte) 2));
                                        break;
                                    } else {
                                        pm.G3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, g2i.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, g2i.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        rwa rwaVar = new rwa();
        this.J = rwaVar;
        linearLayout5.setBackground(rwaVar);
        rwaVar.a(ave.q1(0.08f, -1), ave.q1(0.08f, -1));
        u8i.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, g2i.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: pwa
            public final /* synthetic */ axa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        axa axaVar = this.b;
                        if (axaVar.I.getAlpha() >= 1.0f && !axaVar.m0 && !axaVar.o0 && axaVar.h0 != null) {
                            new iua(axaVar.getContext(), wueVar, axaVar.d0, axaVar.g0, axaVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        axa axaVar2 = this.b;
                        LinearLayout linearLayout52 = axaVar2.K;
                        ywa[] ywaVarArr = axaVar2.n;
                        if (axaVar2.getAlpha() >= 1.0f && !axaVar2.m0) {
                            if (axaVar2.o0) {
                                axaVar2.b(axaVar2.d0, axaVar2.e0, axaVar2.f0, axaVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < ywaVarArr.length) {
                                        ywa ywaVar = ywaVarArr[i6];
                                        if (ywaVar != null) {
                                            fwc fwcVar = ywaVar.r;
                                            if ((fwcVar != null ? fwcVar : null) != null) {
                                                arrayList.add(fwcVar != null ? fwcVar : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && axaVar2.i0 != null) {
                                        for (ywa ywaVar2 : ywaVarArr) {
                                            if (ywaVar2 != null && ywaVar2.n) {
                                                c41 I = new j41(axaVar2, wueVar).I(R.raw.timer_toast, rf6.M0(2131749639, null), rf6.M0(2131749638, null));
                                                h31 h31Var = I.e;
                                                if (h31Var instanceof z31) {
                                                    z31 z31Var = (z31) h31Var;
                                                    aa6 aa6Var = z31Var.b;
                                                    aa6 aa6Var2 = z31Var.c;
                                                    aa6Var.setTextSize(1, 15.0f);
                                                    aa6Var2.setTextSize(1, 15.0f);
                                                    aa6Var.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                    aa6Var2.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                }
                                                axa.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = axaVar2.O;
                                        axaVar2.m0 = true;
                                        axaVar2.o0 = false;
                                        wj5 wj5Var = axaVar2.a0;
                                        if (wj5Var != null) {
                                            wj5Var.f(true);
                                            axaVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        axaVar2.P.setText(rf6.a0(null, null, 2131749642, fc.R0(axaVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < ywaVarArr.length; i7++) {
                                            ywa ywaVar3 = ywaVarArr[i7];
                                            if (ywaVar3 != null) {
                                                ywaVar3.setClickable(false);
                                                ywa ywaVar4 = ywaVarArr[i7];
                                                fwc fwcVar2 = ywaVar4.r;
                                                if (fwcVar2 == null) {
                                                    fwcVar2 = null;
                                                }
                                                if (fwcVar2 == null) {
                                                    ywaVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < ywaVarArr.length) {
                                                ywa ywaVar5 = ywaVarArr[i8];
                                                if (ywaVar5 != null) {
                                                    fwc fwcVar3 = ywaVar5.r;
                                                    if ((fwcVar3 != null ? fwcVar3 : null) != null) {
                                                        if (fwcVar3 == null) {
                                                            fwcVar3 = null;
                                                        }
                                                        textView2.setText(fwcVar3.title + " #" + rf6.E(fwcVar3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        axaVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        axaVar2.V.animate().alpha(1.0f).start();
                                        axaVar2.T.animate().alpha(0.25f).start();
                                        axaVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (ywa ywaVar6 : ywaVarArr) {
                                            fwc fwcVar4 = ywaVar6.r;
                                            if ((fwcVar4 != null ? fwcVar4 : null) != null) {
                                                if (fwcVar4 == null) {
                                                    fwcVar4 = null;
                                                }
                                                arrayList2.add(fwcVar4);
                                            }
                                        }
                                        axaVar2.i0.a(arrayList2, new cd7(axaVar2, arrayList2, (byte) 14), new jva(axaVar2, (byte) 2));
                                        break;
                                    } else {
                                        pm.G3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        xo xoVar2 = new xo(context, false, false, false);
        this.L = xoVar2;
        xoVar2.setTypeface(pm.o());
        xoVar2.setGravity(17);
        xoVar2.setTextColor(ave.q1(0.75f, -1));
        xoVar2.setText(rf6.M0(2131749663, null));
        xoVar2.setTextSize(pm.M(14.0f));
        linearLayout5.addView(xoVar2, g2i.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        xo xoVar3 = new xo(context, false, false, false);
        this.M = xoVar3;
        xoVar3.getDrawable().r(true, false);
        xoVar3.setGravity(17);
        xoVar3.setTextColor(ave.q1(0.75f, -1));
        xoVar3.setText(pm.X2(rf6.a0(null, null, 2131749629, "0%")));
        xoVar3.setTextSize(pm.M(12.0f));
        linearLayout5.addView(xoVar3, g2i.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        d79 d79Var = new d79(context);
        this.N = d79Var;
        d79Var.setAutoRepeat(true);
        d79Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(d79Var, g2i.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setGravity(17);
        textView2.setText(rf6.M0(2131749640, null));
        linearLayout6.addView(textView2, g2i.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, g2i.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ave.q1(0.5f, -1));
        textView3.setTypeface(pm.o());
        textView3.setGravity(17);
        TextView m2 = qp8.m(this.V, textView3, g2i.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m2;
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(-1);
        m2.setTypeface(pm.o());
        m2.setGravity(17);
        m2.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        m2.setBackground(new mxa(pm.M(14.0f), ave.q1(0.08f, -1)));
        TextView m3 = qp8.m(this.V, m2, g2i.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m3.setTextSize(1, 13.0f);
        m3.setTextColor(ave.q1(0.5f, -1));
        dd8.o(m3, 17, null, 2131749641);
        TextView m4 = qp8.m(this.V, m3, g2i.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m4.setText(rf6.M0(2131749654, null));
        m4.setTextColor(-505270);
        m4.setTextSize(1, 20.0f);
        m4.setTypeface(pm.o());
        m4.setGravity(17);
        TextView m5 = qp8.m(this.W, m4, g2i.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m5;
        m5.setTextColor(-17253);
        m5.setTextSize(1, 13.0f);
        m5.setGravity(17);
        this.W.addView(m5, g2i.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, g2i.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(c41 c41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(pm.M(100.0f));
        h31 h31Var = c41Var.e;
        h31Var.setCustomBackground(gradientDrawable);
        c41Var.l = true;
        h31Var.pillStyle = true;
        h31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        ywa[] ywaVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            ywaVarArr = this.n;
            if (i2 >= ywaVarArr.length) {
                break;
            }
            ywa ywaVar = ywaVarArr[i2];
            if (ywaVar != null) {
                pm.F2(ywaVar);
            }
            i2++;
        }
        uwa uwaVar = this.h;
        View[] viewArr = uwaVar.a;
        twa twaVar = uwaVar.L;
        if (twaVar != null) {
            twaVar.e = true;
            twaVar.l = false;
            twaVar.a.L = null;
            uwaVar.L = null;
        }
        ValueAnimator valueAnimator = uwaVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            uwaVar.K = null;
        }
        uwaVar.J = -1;
        uwaVar.I = 0.0f;
        uwaVar.w.clear();
        uwaVar.x.clear();
        uwaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            uwaVar.H[i3] = 0.0f;
        }
        uwaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            uwaVar.addView(viewArr[i4], g2i.e(ws7.s1, ws7.s1, 17));
        }
        Matrix.setIdentityM(uwaVar.c, 0);
        uwaVar.e = 0.0f;
        uwaVar.d = 0.0f;
        uwaVar.f = true;
        ywa ywaVar2 = new ywa(getContext());
        ywaVarArr[0] = ywaVar2;
        addView(ywaVar2, g2i.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        ywa ywaVar3 = new ywa(getContext());
        ywaVarArr[1] = ywaVar3;
        addView(ywaVar3, g2i.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        ywa ywaVar4 = new ywa(getContext());
        ywaVarArr[2] = ywaVar4;
        addView(ywaVar4, g2i.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        ywa ywaVar5 = new ywa(getContext());
        ywaVarArr[3] = ywaVar5;
        addView(ywaVar5, g2i.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < ywaVarArr.length; i5++) {
            u8i.a(ywaVarArr[i5]);
            ywaVarArr[i5].setClickable(true);
            ywaVarArr[i5].setOnClickListener(new owa(this, (byte) 4));
        }
        e(false);
        this.m0 = false;
        FrameLayout frameLayout = this.U;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.K;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.V;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.W;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.T;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        this.I.setAlpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        wwa wwaVar = this.f;
        wwaVar.setVisibility(8);
        wwaVar.setAlpha(0.0f);
        String M0 = rf6.M0(2131749663, null);
        xo xoVar = this.L;
        xoVar.setText(M0);
        xoVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        ry4.c(i).j(j, new yn1(this, j, j, (byte) 2));
    }

    public final void c(qwa qwaVar) {
        if (qwaVar.d != null) {
            d(qwaVar, pm.X2(rf6.G(Math.round(qwaVar.f * 100.0f), "GiftCraftBackdropChance", qwaVar.d.name)));
        } else if (qwaVar.e != null) {
            d(qwaVar, pm.X2(rf6.G(Math.round(qwaVar.f * 100.0f), "GiftCraftSymbolChance", qwaVar.e.name)));
        }
    }

    public final void d(qwa qwaVar, SpannableStringBuilder spannableStringBuilder) {
        wj5 wj5Var = this.a0;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = qwaVar.getParent() instanceof View ? (View) qwaVar.getParent() : null;
        float x = qwaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = qwaVar.getY() + (view != null ? view.getY() : 0.0f);
        wj5 wj5Var2 = new wj5(getContext(), 3);
        this.a0 = wj5Var2;
        wj5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        wj5 wj5Var3 = this.a0;
        wj5Var3.h = wj5.a(wj5Var3.getText(), this.a0.getTextPaint());
        wj5 wj5Var4 = this.a0;
        wj5Var4.O = Layout.Alignment.ALIGN_CENTER;
        wj5Var4.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        addView(this.a0, g2i.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - pm.M(100.0f));
        this.a0.q(0.0f, ((qwaVar.getWidth() / 2.0f) + x) - pm.M(2.0f));
        this.a0.y();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x04a4, code lost:
    
        if (r3 != null) goto L178;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(boolean z) {
        int i;
        ywa[] ywaVarArr;
        HashMap hashMap;
        twc twcVar;
        int i2;
        HashMap hashMap2;
        boolean z2;
        qwa[] qwaVarArr;
        zwc zwcVar;
        LinearLayout linearLayout;
        boolean z3;
        fwc fwcVar;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        c4a c4aVar = this.e;
        xo xoVar = (xo) c4aVar.b;
        boolean z4 = true;
        if (xoVar != null) {
            xoVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            vwa vwaVar = (vwa) c4aVar.c;
            float f = giftsSuccessChance / 100.0f;
            vwaVar.d = f;
            if (!z) {
                vwaVar.b.f(true, f);
            }
            vwaVar.invalidate();
        }
        xo xoVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                fn2 fn2Var = new fn2(R.drawable.filled_add_album, 0);
                fn2Var.L = 0.65f;
                fn2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131749662, null));
            pm.N2(spannableStringBuilder2, this.r0, "+");
            xoVar2.setText(spannableStringBuilder2);
        } else {
            xoVar2.setText(pm.X2(rf6.a0(null, null, 2131749629, fc.R0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.c0;
        int i6 = i5 + 1;
        this.J.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.b0;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.f0 != null) {
            fwc firstGift = getFirstGift();
            ysa ysaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new pn(this.f0, ysaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                ysaVar.setText(TextUtils.concat(pm.X2(rf6.M0(2131749625, null)), "\n", spannableString, " ", pm.X2(rf6.a0(null, null, 2131749624, this.g0, rf6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new pn(this.f0, ysaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                ysaVar.setText(TextUtils.concat(pm.X2(rf6.M0(2131749623, null)), "\n", spannableString2, " ", pm.X2(rf6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = gg7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ywaVarArr = this.n;
            if (i7 >= ywaVarArr.length) {
                break;
            }
            ywa ywaVar = ywaVarArr[i7];
            if (ywaVar != null) {
                fwc fwcVar2 = ywaVar.r;
                if ((fwcVar2 != null ? fwcVar2 : null) != null) {
                    i8++;
                    if (fwcVar2 == null) {
                        fwcVar2 = null;
                    }
                    zwc zwcVar2 = (zwc) l0b.i(fwcVar2.attributes, zwc.class);
                    twc twcVar2 = (twc) l0b.i(fwcVar2.attributes, twc.class);
                    hashMap3.put(Integer.valueOf(twcVar2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(twcVar2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(zwcVar2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(zwcVar2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        qwa[] qwaVarArr2 = this.y;
        if (isEmpty) {
            qwa qwaVar = qwaVarArr2[0];
            qwaVar.a(null);
            qwaVar.c(true, 0.0f);
            arrayList.add(qwaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                qwaVarArr2[i9].setVisibility(8);
            }
            hashMap = hashMap4;
        } else {
            ArrayList arrayList2 = new ArrayList(hashMap3.entrySet());
            Collections.sort(arrayList2, Map$Entry$-CC.comparingByValue());
            int size = arrayList2.size();
            int i10 = 0;
            int i11 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                Map.Entry entry = (Map.Entry) obj;
                int intValue = ((Integer) entry.getKey()).intValue();
                int intValue2 = ((Integer) entry.getValue()).intValue();
                int i12 = i4;
                boolean z5 = z4;
                while (true) {
                    if (i12 >= ywaVarArr.length) {
                        twcVar = null;
                        break;
                    }
                    ywa ywaVar2 = ywaVarArr[i12];
                    if (ywaVar2 != null) {
                        fwc fwcVar3 = ywaVar2.r;
                        if ((fwcVar3 != null ? fwcVar3 : null) != null) {
                            if (fwcVar3 == null) {
                                fwcVar3 = null;
                            }
                            twcVar = (twc) l0b.i(fwcVar3.attributes, twc.class);
                            if (twcVar.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (twcVar != null) {
                    qwa qwaVar2 = qwaVarArr2[i11];
                    qwaVar2.a(twcVar);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    qwaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(qwaVar2);
                    i11++;
                } else {
                    i2 = size;
                    hashMap2 = hashMap4;
                }
                hashMap4 = hashMap2;
                size = i2;
                i4 = 0;
                z4 = true;
            }
            hashMap = hashMap4;
            for (int i14 = i11; i14 < 4; i14++) {
                qwaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        qwa[] qwaVarArr3 = this.H;
        if (isEmpty2) {
            qwa qwaVar3 = qwaVarArr3[0];
            qwaVar3.b(null);
            qwaVar3.c(true, 0.0f);
            arrayList.add(qwaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                qwaVarArr3[i15].setVisibility(8);
            }
            z2 = true;
        } else {
            ArrayList arrayList3 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList3, Map$Entry$-CC.comparingByValue());
            int size2 = arrayList3.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size2) {
                Object obj2 = arrayList3.get(i17);
                i17++;
                Map.Entry entry2 = (Map.Entry) obj2;
                long longValue = ((Long) entry2.getKey()).longValue();
                int intValue3 = ((Integer) entry2.getValue()).intValue();
                int i18 = 0;
                while (true) {
                    if (i18 >= ywaVarArr.length) {
                        qwaVarArr = qwaVarArr3;
                        zwcVar = null;
                        break;
                    }
                    ywa ywaVar3 = ywaVarArr[i18];
                    if (ywaVar3 != null) {
                        fwc fwcVar4 = ywaVar3.r;
                        if ((fwcVar4 != null ? fwcVar4 : null) != null) {
                            if (fwcVar4 == null) {
                                fwcVar4 = null;
                            }
                            zwc zwcVar3 = (zwc) l0b.i(fwcVar4.attributes, zwc.class);
                            if (zwcVar3 != null) {
                                qwaVarArr = qwaVarArr3;
                                if (zwcVar3.document.id == longValue) {
                                    zwcVar = zwcVar3;
                                    break;
                                } else {
                                    i18++;
                                    qwaVarArr3 = qwaVarArr;
                                }
                            }
                        }
                    }
                    qwaVarArr = qwaVarArr3;
                    i18++;
                    qwaVarArr3 = qwaVarArr;
                }
                if (zwcVar != null) {
                    int i19 = i16 + 1;
                    qwa qwaVar4 = qwaVarArr[i16];
                    qwaVar4.b(zwcVar);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    qwaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(qwaVar4);
                    i16 = i19;
                }
                qwaVarArr3 = qwaVarArr;
            }
            qwa[] qwaVarArr4 = qwaVarArr3;
            z2 = true;
            while (i16 < 4) {
                qwaVarArr4[i16].setVisibility(8);
                i16++;
            }
        }
        this.s = arrayList.size() > 5 ? z2 : false;
        int i20 = 0;
        while (true) {
            int size3 = arrayList.size();
            linearLayout = this.x;
            if (i20 >= size3) {
                break;
            }
            qwa qwaVar5 = (qwa) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (qwaVar5.getParent() != linearLayout) {
                ViewParent parent = qwaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(qwaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    qwaVar5.animate().cancel();
                    qwaVar5.clearAnimation();
                    qwaVar5.setTranslationX(0.0f);
                    qwaVar5.setTranslationY(0.0f);
                    qwaVar5.setTranslationZ(0.0f);
                    qwaVar5.setAlpha(0.0f);
                    qwaVar5.setScaleX(1.0f);
                    qwaVar5.setScaleY(1.0f);
                    qwaVar5.setRotation(0.0f);
                    qwaVar5.setRotationX(0.0f);
                    qwaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(qwaVar5, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            qwaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < ywaVarArr.length; i21++) {
            ywa ywaVar4 = ywaVarArr[i21];
            if (ywaVar4 != null) {
                fwc fwcVar5 = ywaVar4.r;
                if (fwcVar5 == null) {
                    fwcVar5 = null;
                }
                if (fwcVar5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= ywaVarArr.length) {
                                break;
                            }
                            ywa ywaVar5 = ywaVarArr[i22];
                            if (ywaVar5 != null) {
                                fwcVar = ywaVar5.r;
                                if ((fwcVar != null ? fwcVar : null) != null) {
                                }
                            }
                            i22++;
                        }
                        fwcVar = null;
                        ywaVarArr[i21].d((fwcVar == null || TextUtils.isEmpty(fwcVar.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        ywaVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public fwc getFirstGift() {
        int i = 0;
        while (true) {
            ywa[] ywaVarArr = this.n;
            if (i >= ywaVarArr.length) {
                return null;
            }
            ywa ywaVar = ywaVarArr[i];
            if (ywaVar != null) {
                fwc fwcVar = ywaVar.r;
                if ((fwcVar != null ? fwcVar : null) != null) {
                    if (fwcVar != null) {
                        return fwcVar;
                    }
                    return null;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ywa[] ywaVarArr = this.n;
            if (i >= ywaVarArr.length) {
                return i2;
            }
            ywa ywaVar = ywaVarArr[i];
            if (ywaVar != null) {
                fwc fwcVar = ywaVar.r;
                if (fwcVar == null) {
                    fwcVar = null;
                }
                if (fwcVar != null) {
                    i2++;
                }
            }
            i++;
        }
    }

    public int getGiftsSuccessChance() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ywa[] ywaVarArr = this.n;
            if (i >= ywaVarArr.length) {
                return i2;
            }
            ywa ywaVar = ywaVarArr[i];
            if (ywaVar != null) {
                fwc fwcVar = ywaVar.r;
                if ((fwcVar != null ? fwcVar : null) != null) {
                    if (fwcVar == null) {
                        fwcVar = null;
                    }
                    i2 += fwcVar.craft_chance_permille;
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new pz(this, (byte) 21));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setOnAddGift(rjf rjfVar) {
        this.j0 = rjfVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(tjf tjfVar) {
        this.i0 = tjfVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
