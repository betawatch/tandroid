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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dsa extends FrameLayout {
    public final tra[] H;
    public final on I;
    public final ura J;
    public final LinearLayout K;
    public final xo L;
    public final xo M;
    public final p39 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public b05[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final ave a;
    public yh5 a0;
    public final csa b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final sz9[] d;
    public int d0;
    public final sz9 e;
    public long e0;
    public final zra f;
    public dsb f0;
    public String g0;
    public final xra h;
    public ArrayList h0;
    public sjf i0;
    public qjf j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final bsa[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public p39 q0;
    public final coa r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final tra[] y;

    public dsa(Context context, final ave aveVar) {
        super(context);
        sz9[] sz9VarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{eve.q1(0.08f, -1), eve.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = aveVar;
        csa csaVar = new csa();
        this.b = csaVar;
        Drawable e = b50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        csaVar.g = e;
        setBackground(csaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, f2i.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new psa(pm.M(24.0f), eve.q1(0.08f, -1)));
        frameLayout.addView(imageView, f2i.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new rra(this, b));
        bai.a(imageView);
        ImageView m = vd4.m(context, R.drawable.msg_close);
        m.setBackground(new psa(pm.M(24.0f), eve.q1(0.08f, -1)));
        frameLayout.addView(m, f2i.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        m.setOnClickListener(new rra(this, b2));
        bai.a(m);
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(md6.M0(2131749621, null));
        addView(textView, f2i.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, f2i.e(-1, -1, jq7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, f2i.e(-1, -1, jq7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, f2i.e(-1, -1, jq7.D1));
        coa coaVar = new coa(context);
        this.r = coaVar;
        coaVar.setGravity(17);
        coaVar.setTextSize(1, 13.0f);
        coaVar.setTextColor(-1);
        frameLayout2.addView(coaVar, f2i.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        q33 q33Var = q33.h;
        layoutTransition.setInterpolator(2, q33Var);
        layoutTransition.setInterpolator(3, q33Var);
        layoutTransition.setInterpolator(0, q33Var);
        layoutTransition.setInterpolator(1, q33Var);
        layoutTransition.setInterpolator(4, q33Var);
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
        layoutTransition2.setInterpolator(2, q33Var);
        layoutTransition2.setInterpolator(3, q33Var);
        layoutTransition2.setInterpolator(0, q33Var);
        layoutTransition2.setInterpolator(1, q33Var);
        layoutTransition2.setInterpolator(4, q33Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new tra[4];
        this.H = new tra[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            tra[] traVarArr = this.y;
            tra traVar = new tra(context);
            traVarArr[i2] = traVar;
            linearLayout3.addView(traVar, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new rra(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            tra[] traVarArr2 = this.H;
            tra traVar2 = new tra(context);
            traVarArr2[i3] = traVar2;
            linearLayout4.addView(traVar2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new rra(this, b4));
        }
        this.n = new bsa[4];
        this.d = new sz9[6];
        int i4 = 0;
        while (true) {
            sz9VarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            sz9 sz9Var = new sz9(context);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new psa(pm.M(24.0f), eve.q1(0.08f, -1)));
            sz9Var.addView(frameLayout5, f2i.d(-1, -1.0f, jq7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            vf0 vf0Var = new vf0(context);
            vf0Var.setImageResource(R.drawable.large_forge);
            vf0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(vf0Var, f2i.e(i5, i5, 17));
            if (b5 != 0) {
                vf0Var.setTranslationX(pm.M(-4.0f));
                yra yraVar = new yra(context);
                sz9Var.c = yraVar;
                yraVar.e = pm.M(37.0f);
                yraVar.a.setStrokeWidth(pm.O(4.66f));
                frameLayout5.addView(yraVar, f2i.e(90, 90, 17));
                xo xoVar = new xo(context, false, false, false);
                sz9Var.b = xoVar;
                xoVar.getDrawable().r(false, true);
                xoVar.setTypeface(pm.o());
                xoVar.setTextColor(-1);
                xoVar.setTextSize(pm.M(14.0f));
                xoVar.setGravity(17);
                xoVar.setText("0%");
                frameLayout5.addView(xoVar, f2i.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            sz9VarArr[i4] = sz9Var;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = sz9VarArr[5];
        zra zraVar = new zra(context);
        this.f = zraVar;
        zraVar.setVisibility(8);
        zraVar.setAlpha(0.0f);
        addView(zraVar, f2i.d(jq7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        xra xraVar = new xra(context, this.d);
        this.h = xraVar;
        addView(xraVar, f2i.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        on onVar = new on(context);
        this.I = onVar;
        onVar.setTextSize(1, 12.0f);
        onVar.setTypeface(pm.o());
        onVar.setText(pm.J2(md6.M0(2131749617, null), false, pm.M(1.0f), pm.M(1.0f)));
        onVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        onVar.setGravity(17);
        onVar.setTextColor(-1);
        onVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        onVar.setBackground(new psa(pm.M(14.0f), eve.q1(0.08f, -1)));
        bai.b(onVar, 0.02f, 1.2f);
        this.U.addView(onVar, f2i.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        onVar.setOnClickListener(new View.OnClickListener(this) { // from class: sra
            public final /* synthetic */ dsa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        dsa dsaVar = this.b;
                        if (dsaVar.I.getAlpha() >= 1.0f && !dsaVar.m0 && !dsaVar.o0 && dsaVar.h0 != null) {
                            new mpa(dsaVar.getContext(), aveVar, dsaVar.d0, dsaVar.g0, dsaVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        dsa dsaVar2 = this.b;
                        LinearLayout linearLayout5 = dsaVar2.K;
                        bsa[] bsaVarArr = dsaVar2.n;
                        if (dsaVar2.getAlpha() >= 1.0f && !dsaVar2.m0) {
                            if (dsaVar2.o0) {
                                dsaVar2.b(dsaVar2.d0, dsaVar2.e0, dsaVar2.f0, dsaVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < bsaVarArr.length) {
                                        bsa bsaVar = bsaVarArr[i6];
                                        if (bsaVar != null) {
                                            cwc cwcVar = bsaVar.r;
                                            if ((cwcVar != null ? cwcVar : null) != null) {
                                                arrayList.add(cwcVar != null ? cwcVar : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && dsaVar2.i0 != null) {
                                        for (bsa bsaVar2 : bsaVarArr) {
                                            if (bsaVar2 != null && bsaVar2.n) {
                                                w31 I = new d41(dsaVar2, aveVar).I(R.raw.timer_toast, md6.M0(2131749639, null), md6.M0(2131749638, null));
                                                c31 c31Var = I.e;
                                                if (c31Var instanceof t31) {
                                                    t31 t31Var = (t31) c31Var;
                                                    x76 x76Var = t31Var.b;
                                                    x76 x76Var2 = t31Var.c;
                                                    x76Var.setTextSize(1, 15.0f);
                                                    x76Var2.setTextSize(1, 15.0f);
                                                    x76Var.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                    x76Var2.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                }
                                                dsa.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = dsaVar2.O;
                                        dsaVar2.m0 = true;
                                        dsaVar2.o0 = false;
                                        yh5 yh5Var = dsaVar2.a0;
                                        if (yh5Var != null) {
                                            yh5Var.f(true);
                                            dsaVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        dsaVar2.P.setText(md6.a0(null, null, 2131749642, fc.R0(dsaVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < bsaVarArr.length; i7++) {
                                            bsa bsaVar3 = bsaVarArr[i7];
                                            if (bsaVar3 != null) {
                                                bsaVar3.setClickable(false);
                                                bsa bsaVar4 = bsaVarArr[i7];
                                                cwc cwcVar2 = bsaVar4.r;
                                                if (cwcVar2 == null) {
                                                    cwcVar2 = null;
                                                }
                                                if (cwcVar2 == null) {
                                                    bsaVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < bsaVarArr.length) {
                                                bsa bsaVar5 = bsaVarArr[i8];
                                                if (bsaVar5 != null) {
                                                    cwc cwcVar3 = bsaVar5.r;
                                                    if ((cwcVar3 != null ? cwcVar3 : null) != null) {
                                                        if (cwcVar3 == null) {
                                                            cwcVar3 = null;
                                                        }
                                                        textView2.setText(cwcVar3.title + " #" + md6.E(cwcVar3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        dsaVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        dsaVar2.V.animate().alpha(1.0f).start();
                                        dsaVar2.T.animate().alpha(0.25f).start();
                                        dsaVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (bsa bsaVar6 : bsaVarArr) {
                                            cwc cwcVar4 = bsaVar6.r;
                                            if ((cwcVar4 != null ? cwcVar4 : null) != null) {
                                                if (cwcVar4 == null) {
                                                    cwcVar4 = null;
                                                }
                                                arrayList2.add(cwcVar4);
                                            }
                                        }
                                        dsaVar2.i0.a(arrayList2, new pa7(dsaVar2, arrayList2, (byte) 14), new kqa(dsaVar2, (byte) 1));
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
        this.U.addView(this.w, f2i.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, f2i.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        ura uraVar = new ura();
        this.J = uraVar;
        linearLayout5.setBackground(uraVar);
        uraVar.a(eve.q1(0.08f, -1), eve.q1(0.08f, -1));
        bai.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, f2i.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: sra
            public final /* synthetic */ dsa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        dsa dsaVar = this.b;
                        if (dsaVar.I.getAlpha() >= 1.0f && !dsaVar.m0 && !dsaVar.o0 && dsaVar.h0 != null) {
                            new mpa(dsaVar.getContext(), aveVar, dsaVar.d0, dsaVar.g0, dsaVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        dsa dsaVar2 = this.b;
                        LinearLayout linearLayout52 = dsaVar2.K;
                        bsa[] bsaVarArr = dsaVar2.n;
                        if (dsaVar2.getAlpha() >= 1.0f && !dsaVar2.m0) {
                            if (dsaVar2.o0) {
                                dsaVar2.b(dsaVar2.d0, dsaVar2.e0, dsaVar2.f0, dsaVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < bsaVarArr.length) {
                                        bsa bsaVar = bsaVarArr[i6];
                                        if (bsaVar != null) {
                                            cwc cwcVar = bsaVar.r;
                                            if ((cwcVar != null ? cwcVar : null) != null) {
                                                arrayList.add(cwcVar != null ? cwcVar : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && dsaVar2.i0 != null) {
                                        for (bsa bsaVar2 : bsaVarArr) {
                                            if (bsaVar2 != null && bsaVar2.n) {
                                                w31 I = new d41(dsaVar2, aveVar).I(R.raw.timer_toast, md6.M0(2131749639, null), md6.M0(2131749638, null));
                                                c31 c31Var = I.e;
                                                if (c31Var instanceof t31) {
                                                    t31 t31Var = (t31) c31Var;
                                                    x76 x76Var = t31Var.b;
                                                    x76 x76Var2 = t31Var.c;
                                                    x76Var.setTextSize(1, 15.0f);
                                                    x76Var2.setTextSize(1, 15.0f);
                                                    x76Var.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                    x76Var2.setPadding(pm.M(4.0f), 0, pm.M(16.0f), 0);
                                                }
                                                dsa.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = dsaVar2.O;
                                        dsaVar2.m0 = true;
                                        dsaVar2.o0 = false;
                                        yh5 yh5Var = dsaVar2.a0;
                                        if (yh5Var != null) {
                                            yh5Var.f(true);
                                            dsaVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        dsaVar2.P.setText(md6.a0(null, null, 2131749642, fc.R0(dsaVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < bsaVarArr.length; i7++) {
                                            bsa bsaVar3 = bsaVarArr[i7];
                                            if (bsaVar3 != null) {
                                                bsaVar3.setClickable(false);
                                                bsa bsaVar4 = bsaVarArr[i7];
                                                cwc cwcVar2 = bsaVar4.r;
                                                if (cwcVar2 == null) {
                                                    cwcVar2 = null;
                                                }
                                                if (cwcVar2 == null) {
                                                    bsaVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < bsaVarArr.length) {
                                                bsa bsaVar5 = bsaVarArr[i8];
                                                if (bsaVar5 != null) {
                                                    cwc cwcVar3 = bsaVar5.r;
                                                    if ((cwcVar3 != null ? cwcVar3 : null) != null) {
                                                        if (cwcVar3 == null) {
                                                            cwcVar3 = null;
                                                        }
                                                        textView2.setText(cwcVar3.title + " #" + md6.E(cwcVar3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        dsaVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        dsaVar2.V.animate().alpha(1.0f).start();
                                        dsaVar2.T.animate().alpha(0.25f).start();
                                        dsaVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (bsa bsaVar6 : bsaVarArr) {
                                            cwc cwcVar4 = bsaVar6.r;
                                            if ((cwcVar4 != null ? cwcVar4 : null) != null) {
                                                if (cwcVar4 == null) {
                                                    cwcVar4 = null;
                                                }
                                                arrayList2.add(cwcVar4);
                                            }
                                        }
                                        dsaVar2.i0.a(arrayList2, new pa7(dsaVar2, arrayList2, (byte) 14), new kqa(dsaVar2, (byte) 1));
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
        xoVar2.setTextColor(eve.q1(0.75f, -1));
        xoVar2.setText(md6.M0(2131749663, null));
        xoVar2.setTextSize(pm.M(14.0f));
        linearLayout5.addView(xoVar2, f2i.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        xo xoVar3 = new xo(context, false, false, false);
        this.M = xoVar3;
        xoVar3.getDrawable().r(true, false);
        xoVar3.setGravity(17);
        xoVar3.setTextColor(eve.q1(0.75f, -1));
        xoVar3.setText(pm.X2(md6.a0(null, null, 2131749629, "0%")));
        xoVar3.setTextSize(pm.M(12.0f));
        linearLayout5.addView(xoVar3, f2i.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        p39 p39Var = new p39(context);
        this.N = p39Var;
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(p39Var, f2i.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setGravity(17);
        textView2.setText(md6.M0(2131749640, null));
        linearLayout6.addView(textView2, f2i.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, f2i.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(eve.q1(0.5f, -1));
        textView3.setTypeface(pm.o());
        textView3.setGravity(17);
        TextView m2 = qm8.m(this.V, textView3, f2i.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m2;
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(-1);
        m2.setTypeface(pm.o());
        m2.setGravity(17);
        m2.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        m2.setBackground(new psa(pm.M(14.0f), eve.q1(0.08f, -1)));
        TextView m3 = qm8.m(this.V, m2, f2i.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m3.setTextSize(1, 13.0f);
        m3.setTextColor(eve.q1(0.5f, -1));
        s98.o(m3, 17, null, 2131749641);
        TextView m4 = qm8.m(this.V, m3, f2i.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m4.setText(md6.M0(2131749654, null));
        m4.setTextColor(-505270);
        m4.setTextSize(1, 20.0f);
        m4.setTypeface(pm.o());
        m4.setGravity(17);
        TextView m5 = qm8.m(this.W, m4, f2i.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m5;
        m5.setTextColor(-17253);
        m5.setTextSize(1, 13.0f);
        m5.setGravity(17);
        this.W.addView(m5, f2i.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, f2i.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(w31 w31Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(pm.M(100.0f));
        c31 c31Var = w31Var.e;
        c31Var.setCustomBackground(gradientDrawable);
        w31Var.l = true;
        c31Var.pillStyle = true;
        c31Var.f();
    }

    public final void b(int i, long j, dsb dsbVar, String str) {
        bsa[] bsaVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = dsbVar;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            bsaVarArr = this.n;
            if (i2 >= bsaVarArr.length) {
                break;
            }
            bsa bsaVar = bsaVarArr[i2];
            if (bsaVar != null) {
                pm.F2(bsaVar);
            }
            i2++;
        }
        xra xraVar = this.h;
        View[] viewArr = xraVar.a;
        wra wraVar = xraVar.L;
        if (wraVar != null) {
            wraVar.e = true;
            wraVar.l = false;
            wraVar.a.L = null;
            xraVar.L = null;
        }
        ValueAnimator valueAnimator = xraVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            xraVar.K = null;
        }
        xraVar.J = -1;
        xraVar.I = 0.0f;
        xraVar.w.clear();
        xraVar.x.clear();
        xraVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            xraVar.H[i3] = 0.0f;
        }
        xraVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            xraVar.addView(viewArr[i4], f2i.e(jq7.s1, jq7.s1, 17));
        }
        Matrix.setIdentityM(xraVar.c, 0);
        xraVar.e = 0.0f;
        xraVar.d = 0.0f;
        xraVar.f = true;
        bsa bsaVar2 = new bsa(getContext());
        bsaVarArr[0] = bsaVar2;
        addView(bsaVar2, f2i.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        bsa bsaVar3 = new bsa(getContext());
        bsaVarArr[1] = bsaVar3;
        addView(bsaVar3, f2i.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        bsa bsaVar4 = new bsa(getContext());
        bsaVarArr[2] = bsaVar4;
        addView(bsaVar4, f2i.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        bsa bsaVar5 = new bsa(getContext());
        bsaVarArr[3] = bsaVar5;
        addView(bsaVar5, f2i.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < bsaVarArr.length; i5++) {
            bai.a(bsaVarArr[i5]);
            bsaVarArr[i5].setClickable(true);
            bsaVarArr[i5].setOnClickListener(new rra(this, (byte) 4));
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
        zra zraVar = this.f;
        zraVar.setVisibility(8);
        zraVar.setAlpha(0.0f);
        String M0 = md6.M0(2131749663, null);
        xo xoVar = this.L;
        xoVar.setText(M0);
        xoVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        xw4.c(i).j(j, new rn1(this, j, j, (byte) 2));
    }

    public final void c(tra traVar) {
        if (traVar.d != null) {
            d(traVar, pm.X2(md6.G(Math.round(traVar.f * 100.0f), "GiftCraftBackdropChance", traVar.d.name)));
        } else if (traVar.e != null) {
            d(traVar, pm.X2(md6.G(Math.round(traVar.f * 100.0f), "GiftCraftSymbolChance", traVar.e.name)));
        }
    }

    public final void d(tra traVar, SpannableStringBuilder spannableStringBuilder) {
        yh5 yh5Var = this.a0;
        if (yh5Var != null) {
            yh5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = traVar.getParent() instanceof View ? (View) traVar.getParent() : null;
        float x = traVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = traVar.getY() + (view != null ? view.getY() : 0.0f);
        yh5 yh5Var2 = new yh5(getContext(), 3);
        this.a0 = yh5Var2;
        yh5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        yh5 yh5Var3 = this.a0;
        yh5Var3.h = yh5.a(yh5Var3.getText(), this.a0.getTextPaint());
        yh5 yh5Var4 = this.a0;
        yh5Var4.O = Layout.Alignment.ALIGN_CENTER;
        yh5Var4.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        addView(this.a0, f2i.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - pm.M(100.0f));
        this.a0.q(0.0f, ((traVar.getWidth() / 2.0f) + x) - pm.M(2.0f));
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
        bsa[] bsaVarArr;
        HashMap hashMap;
        qwc qwcVar;
        int i2;
        HashMap hashMap2;
        boolean z2;
        tra[] traVarArr;
        wwc wwcVar;
        LinearLayout linearLayout;
        boolean z3;
        cwc cwcVar;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        sz9 sz9Var = this.e;
        xo xoVar = (xo) sz9Var.b;
        boolean z4 = true;
        if (xoVar != null) {
            xoVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            yra yraVar = (yra) sz9Var.c;
            float f = giftsSuccessChance / 100.0f;
            yraVar.d = f;
            if (!z) {
                yraVar.b.f(true, f);
            }
            yraVar.invalidate();
        }
        xo xoVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                jm2 jm2Var = new jm2(R.drawable.filled_add_album, 0);
                jm2Var.L = 0.65f;
                jm2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131749662, null));
            pm.N2(spannableStringBuilder2, this.r0, "+");
            xoVar2.setText(spannableStringBuilder2);
        } else {
            xoVar2.setText(pm.X2(md6.a0(null, null, 2131749629, fc.R0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.c0;
        int i6 = i5 + 1;
        this.J.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.b0;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.f0 != null) {
            cwc firstGift = getFirstGift();
            coa coaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new pn(this.f0, coaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                coaVar.setText(TextUtils.concat(pm.X2(md6.M0(2131749625, null)), "\n", spannableString, " ", pm.X2(md6.a0(null, null, 2131749624, this.g0, md6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new pn(this.f0, coaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                coaVar.setText(TextUtils.concat(pm.X2(md6.M0(2131749623, null)), "\n", spannableString2, " ", pm.X2(md6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = rd7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            bsaVarArr = this.n;
            if (i7 >= bsaVarArr.length) {
                break;
            }
            bsa bsaVar = bsaVarArr[i7];
            if (bsaVar != null) {
                cwc cwcVar2 = bsaVar.r;
                if ((cwcVar2 != null ? cwcVar2 : null) != null) {
                    i8++;
                    if (cwcVar2 == null) {
                        cwcVar2 = null;
                    }
                    wwc wwcVar2 = (wwc) nva.i(cwcVar2.attributes, wwc.class);
                    qwc qwcVar2 = (qwc) nva.i(cwcVar2.attributes, qwc.class);
                    hashMap3.put(Integer.valueOf(qwcVar2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(qwcVar2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(wwcVar2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(wwcVar2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        tra[] traVarArr2 = this.y;
        if (isEmpty) {
            tra traVar = traVarArr2[0];
            traVar.a(null);
            traVar.c(true, 0.0f);
            arrayList.add(traVar);
            for (int i9 = 1; i9 < 4; i9++) {
                traVarArr2[i9].setVisibility(8);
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
                    if (i12 >= bsaVarArr.length) {
                        qwcVar = null;
                        break;
                    }
                    bsa bsaVar2 = bsaVarArr[i12];
                    if (bsaVar2 != null) {
                        cwc cwcVar3 = bsaVar2.r;
                        if ((cwcVar3 != null ? cwcVar3 : null) != null) {
                            if (cwcVar3 == null) {
                                cwcVar3 = null;
                            }
                            qwcVar = (qwc) nva.i(cwcVar3.attributes, qwc.class);
                            if (qwcVar.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (qwcVar != null) {
                    tra traVar2 = traVarArr2[i11];
                    traVar2.a(qwcVar);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    traVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(traVar2);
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
                traVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        tra[] traVarArr3 = this.H;
        if (isEmpty2) {
            tra traVar3 = traVarArr3[0];
            traVar3.b(null);
            traVar3.c(true, 0.0f);
            arrayList.add(traVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                traVarArr3[i15].setVisibility(8);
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
                    if (i18 >= bsaVarArr.length) {
                        traVarArr = traVarArr3;
                        wwcVar = null;
                        break;
                    }
                    bsa bsaVar3 = bsaVarArr[i18];
                    if (bsaVar3 != null) {
                        cwc cwcVar4 = bsaVar3.r;
                        if ((cwcVar4 != null ? cwcVar4 : null) != null) {
                            if (cwcVar4 == null) {
                                cwcVar4 = null;
                            }
                            wwc wwcVar3 = (wwc) nva.i(cwcVar4.attributes, wwc.class);
                            if (wwcVar3 != null) {
                                traVarArr = traVarArr3;
                                if (wwcVar3.document.id == longValue) {
                                    wwcVar = wwcVar3;
                                    break;
                                } else {
                                    i18++;
                                    traVarArr3 = traVarArr;
                                }
                            }
                        }
                    }
                    traVarArr = traVarArr3;
                    i18++;
                    traVarArr3 = traVarArr;
                }
                if (wwcVar != null) {
                    int i19 = i16 + 1;
                    tra traVar4 = traVarArr[i16];
                    traVar4.b(wwcVar);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    traVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(traVar4);
                    i16 = i19;
                }
                traVarArr3 = traVarArr;
            }
            tra[] traVarArr4 = traVarArr3;
            z2 = true;
            while (i16 < 4) {
                traVarArr4[i16].setVisibility(8);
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
            tra traVar5 = (tra) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (traVar5.getParent() != linearLayout) {
                ViewParent parent = traVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(traVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    traVar5.animate().cancel();
                    traVar5.clearAnimation();
                    traVar5.setTranslationX(0.0f);
                    traVar5.setTranslationY(0.0f);
                    traVar5.setTranslationZ(0.0f);
                    traVar5.setAlpha(0.0f);
                    traVar5.setScaleX(1.0f);
                    traVar5.setScaleY(1.0f);
                    traVar5.setRotation(0.0f);
                    traVar5.setRotationX(0.0f);
                    traVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(traVar5, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            traVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < bsaVarArr.length; i21++) {
            bsa bsaVar4 = bsaVarArr[i21];
            if (bsaVar4 != null) {
                cwc cwcVar5 = bsaVar4.r;
                if (cwcVar5 == null) {
                    cwcVar5 = null;
                }
                if (cwcVar5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= bsaVarArr.length) {
                                break;
                            }
                            bsa bsaVar5 = bsaVarArr[i22];
                            if (bsaVar5 != null) {
                                cwcVar = bsaVar5.r;
                                if ((cwcVar != null ? cwcVar : null) != null) {
                                }
                            }
                            i22++;
                        }
                        cwcVar = null;
                        bsaVarArr[i21].d((cwcVar == null || TextUtils.isEmpty(cwcVar.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        bsaVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public cwc getFirstGift() {
        int i = 0;
        while (true) {
            bsa[] bsaVarArr = this.n;
            if (i >= bsaVarArr.length) {
                return null;
            }
            bsa bsaVar = bsaVarArr[i];
            if (bsaVar != null) {
                cwc cwcVar = bsaVar.r;
                if ((cwcVar != null ? cwcVar : null) != null) {
                    if (cwcVar != null) {
                        return cwcVar;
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
            bsa[] bsaVarArr = this.n;
            if (i >= bsaVarArr.length) {
                return i2;
            }
            bsa bsaVar = bsaVarArr[i];
            if (bsaVar != null) {
                cwc cwcVar = bsaVar.r;
                if (cwcVar == null) {
                    cwcVar = null;
                }
                if (cwcVar != null) {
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
            bsa[] bsaVarArr = this.n;
            if (i >= bsaVarArr.length) {
                return i2;
            }
            bsa bsaVar = bsaVarArr[i];
            if (bsaVar != null) {
                cwc cwcVar = bsaVar.r;
                if ((cwcVar != null ? cwcVar : null) != null) {
                    if (cwcVar == null) {
                        cwcVar = null;
                    }
                    i2 += cwcVar.craft_chance_permille;
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 21));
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

    public void setOnAddGift(qjf qjfVar) {
        this.j0 = qjfVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(sjf sjfVar) {
        this.i0 = sjfVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
