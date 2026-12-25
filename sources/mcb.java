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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mcb extends FrameLayout {
    public final ccb[] H;
    public final bo I;
    public final dcb J;
    public final LinearLayout K;
    public final kp L;
    public final kp M;
    public final yi9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public u85[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final z6c a;
    public ss5 a0;
    public final lcb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final xfa[] d;
    public int d0;
    public final xfa e;
    public long e0;
    public final icb f;
    public TLRPC.Document f0;
    public String g0;
    public final gcb h;
    public ArrayList h0;
    public xwc i0;
    public vwc j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final kcb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public yi9 q0;
    public final f8b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final ccb[] y;

    public mcb(Context context, final z6c z6cVar) {
        super(context);
        xfa[] xfaVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{d7c.q1(0.08f, -1), d7c.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = z6cVar;
        lcb lcbVar = new lcb();
        this.b = lcbVar;
        Drawable e = y50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        lcbVar.g = e;
        setBackground(lcbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, eff.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
        frameLayout.addView(imageView, eff.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new acb(this, b));
        slf.a(imageView);
        ImageView l = pl4.l(context, R.drawable.msg_close);
        l.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
        frameLayout.addView(l, eff.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        l.setOnClickListener(new acb(this, b2));
        slf.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131749621, null));
        addView(textView, eff.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, eff.e(-1, -1, v28.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, eff.e(-1, -1, v28.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, eff.e(-1, -1, v28.D1));
        f8b f8bVar = new f8b(context);
        this.r = f8bVar;
        f8bVar.setGravity(17);
        f8bVar.setTextSize(1, 13.0f);
        f8bVar.setTextColor(-1);
        frameLayout2.addView(f8bVar, eff.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        k93 k93Var = k93.h;
        layoutTransition.setInterpolator(2, k93Var);
        layoutTransition.setInterpolator(3, k93Var);
        layoutTransition.setInterpolator(0, k93Var);
        layoutTransition.setInterpolator(1, k93Var);
        layoutTransition.setInterpolator(4, k93Var);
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
        layoutTransition2.setInterpolator(2, k93Var);
        layoutTransition2.setInterpolator(3, k93Var);
        layoutTransition2.setInterpolator(0, k93Var);
        layoutTransition2.setInterpolator(1, k93Var);
        layoutTransition2.setInterpolator(4, k93Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new ccb[4];
        this.H = new ccb[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            ccb[] ccbVarArr = this.y;
            ccb ccbVar = new ccb(context);
            ccbVarArr[i2] = ccbVar;
            linearLayout3.addView(ccbVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new acb(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            ccb[] ccbVarArr2 = this.H;
            ccb ccbVar2 = new ccb(context);
            ccbVarArr2[i3] = ccbVar2;
            linearLayout4.addView(ccbVar2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new acb(this, b4));
        }
        this.n = new kcb[4];
        this.d = new xfa[6];
        int i4 = 0;
        while (true) {
            xfaVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            xfa xfaVar = new xfa(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
            xfaVar.addView(frameLayout5, eff.d(-1, -1.0f, v28.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            yg0 yg0Var = new yg0(context);
            yg0Var.setImageResource(R.drawable.large_forge);
            yg0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(yg0Var, eff.e(i5, i5, 17));
            if (b5 != 0) {
                yg0Var.setTranslationX(cn.M(-4.0f));
                hcb hcbVar = new hcb(context);
                xfaVar.c = hcbVar;
                hcbVar.e = cn.M(37.0f);
                hcbVar.a.setStrokeWidth(cn.O(4.66f));
                frameLayout5.addView(hcbVar, eff.e(90, 90, 17));
                kp kpVar = new kp(context, false, false, false);
                xfaVar.b = kpVar;
                kpVar.getDrawable().r(false, true);
                kpVar.setTypeface(cn.o());
                kpVar.setTextColor(-1);
                kpVar.setTextSize(cn.M(14.0f));
                kpVar.setGravity(17);
                kpVar.setText("0%");
                frameLayout5.addView(kpVar, eff.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            xfaVarArr[i4] = xfaVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = xfaVarArr[5];
        icb icbVar = new icb(context);
        this.f = icbVar;
        icbVar.setVisibility(8);
        icbVar.setAlpha(0.0f);
        addView(icbVar, eff.d(v28.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        gcb gcbVar = new gcb(context, this.d);
        this.h = gcbVar;
        addView(gcbVar, eff.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bo boVar = new bo(context);
        this.I = boVar;
        boVar.setTextSize(1, 12.0f);
        boVar.setTypeface(cn.o());
        boVar.setText(cn.I2(uo6.M0(2131749617, null), false, cn.M(1.0f), cn.M(1.0f)));
        boVar.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        boVar.setGravity(17);
        boVar.setTextColor(-1);
        boVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        boVar.setBackground(new adb(cn.M(14.0f), d7c.q1(0.08f, -1)));
        slf.b(boVar, 0.02f, 1.2f);
        this.U.addView(boVar, eff.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        boVar.setOnClickListener(new View.OnClickListener(this) { // from class: bcb
            public final /* synthetic */ mcb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        mcb mcbVar = this.b;
                        if (mcbVar.I.getAlpha() >= 1.0f && !mcbVar.m0 && !mcbVar.o0 && mcbVar.h0 != null) {
                            new q9b(mcbVar.getContext(), z6cVar, mcbVar.d0, mcbVar.g0, mcbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        mcb mcbVar2 = this.b;
                        LinearLayout linearLayout5 = mcbVar2.K;
                        kcb[] kcbVarArr = mcbVar2.n;
                        if (mcbVar2.getAlpha() >= 1.0f && !mcbVar2.m0) {
                            if (mcbVar2.o0) {
                                mcbVar2.b(mcbVar2.d0, mcbVar2.e0, mcbVar2.f0, mcbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < kcbVarArr.length) {
                                        kcb kcbVar = kcbVarArr[i6];
                                        if (kcbVar != null) {
                                            TL_stars.StarGift starGift = kcbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && mcbVar2.i0 != null) {
                                        for (kcb kcbVar2 : kcbVarArr) {
                                            if (kcbVar2 != null && kcbVar2.n) {
                                                u51 I = new b61(mcbVar2, z6cVar).I(R.raw.timer_toast, uo6.M0(2131749639, null), uo6.M0(2131749638, null));
                                                y41 y41Var = I.e;
                                                if (y41Var instanceof r51) {
                                                    r51 r51Var = (r51) y41Var;
                                                    tj6 tj6Var = r51Var.b;
                                                    tj6 tj6Var2 = r51Var.c;
                                                    tj6Var.setTextSize(1, 15.0f);
                                                    tj6Var2.setTextSize(1, 15.0f);
                                                    tj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                    tj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                }
                                                mcb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = mcbVar2.O;
                                        mcbVar2.m0 = true;
                                        mcbVar2.o0 = false;
                                        ss5 ss5Var = mcbVar2.a0;
                                        if (ss5Var != null) {
                                            ss5Var.f(true);
                                            mcbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        mcbVar2.P.setText(uo6.a0(null, null, 2131749642, fc.R0(mcbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < kcbVarArr.length; i7++) {
                                            kcb kcbVar3 = kcbVarArr[i7];
                                            if (kcbVar3 != null) {
                                                kcbVar3.setClickable(false);
                                                kcb kcbVar4 = kcbVarArr[i7];
                                                TL_stars.StarGift starGift2 = kcbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    kcbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < kcbVarArr.length) {
                                                kcb kcbVar5 = kcbVarArr[i8];
                                                if (kcbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = kcbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + uo6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        mcbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        mcbVar2.V.animate().alpha(1.0f).start();
                                        mcbVar2.T.animate().alpha(0.25f).start();
                                        mcbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (kcb kcbVar6 : kcbVarArr) {
                                            TL_stars.StarGift starGift4 = kcbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        mcbVar2.i0.a(arrayList2, new ym7(mcbVar2, arrayList2, (byte) 14), new gab(mcbVar2, (byte) 2));
                                        break;
                                    } else {
                                        cn.F3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, eff.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, eff.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        dcb dcbVar = new dcb();
        this.J = dcbVar;
        linearLayout5.setBackground(dcbVar);
        dcbVar.a(d7c.q1(0.08f, -1), d7c.q1(0.08f, -1));
        slf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, eff.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: bcb
            public final /* synthetic */ mcb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        mcb mcbVar = this.b;
                        if (mcbVar.I.getAlpha() >= 1.0f && !mcbVar.m0 && !mcbVar.o0 && mcbVar.h0 != null) {
                            new q9b(mcbVar.getContext(), z6cVar, mcbVar.d0, mcbVar.g0, mcbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        mcb mcbVar2 = this.b;
                        LinearLayout linearLayout52 = mcbVar2.K;
                        kcb[] kcbVarArr = mcbVar2.n;
                        if (mcbVar2.getAlpha() >= 1.0f && !mcbVar2.m0) {
                            if (mcbVar2.o0) {
                                mcbVar2.b(mcbVar2.d0, mcbVar2.e0, mcbVar2.f0, mcbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < kcbVarArr.length) {
                                        kcb kcbVar = kcbVarArr[i6];
                                        if (kcbVar != null) {
                                            TL_stars.StarGift starGift = kcbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && mcbVar2.i0 != null) {
                                        for (kcb kcbVar2 : kcbVarArr) {
                                            if (kcbVar2 != null && kcbVar2.n) {
                                                u51 I = new b61(mcbVar2, z6cVar).I(R.raw.timer_toast, uo6.M0(2131749639, null), uo6.M0(2131749638, null));
                                                y41 y41Var = I.e;
                                                if (y41Var instanceof r51) {
                                                    r51 r51Var = (r51) y41Var;
                                                    tj6 tj6Var = r51Var.b;
                                                    tj6 tj6Var2 = r51Var.c;
                                                    tj6Var.setTextSize(1, 15.0f);
                                                    tj6Var2.setTextSize(1, 15.0f);
                                                    tj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                    tj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                }
                                                mcb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = mcbVar2.O;
                                        mcbVar2.m0 = true;
                                        mcbVar2.o0 = false;
                                        ss5 ss5Var = mcbVar2.a0;
                                        if (ss5Var != null) {
                                            ss5Var.f(true);
                                            mcbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        mcbVar2.P.setText(uo6.a0(null, null, 2131749642, fc.R0(mcbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < kcbVarArr.length; i7++) {
                                            kcb kcbVar3 = kcbVarArr[i7];
                                            if (kcbVar3 != null) {
                                                kcbVar3.setClickable(false);
                                                kcb kcbVar4 = kcbVarArr[i7];
                                                TL_stars.StarGift starGift2 = kcbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    kcbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < kcbVarArr.length) {
                                                kcb kcbVar5 = kcbVarArr[i8];
                                                if (kcbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = kcbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + uo6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        mcbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        mcbVar2.V.animate().alpha(1.0f).start();
                                        mcbVar2.T.animate().alpha(0.25f).start();
                                        mcbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (kcb kcbVar6 : kcbVarArr) {
                                            TL_stars.StarGift starGift4 = kcbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        mcbVar2.i0.a(arrayList2, new ym7(mcbVar2, arrayList2, (byte) 14), new gab(mcbVar2, (byte) 2));
                                        break;
                                    } else {
                                        cn.F3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        kp kpVar2 = new kp(context, false, false, false);
        this.L = kpVar2;
        kpVar2.setTypeface(cn.o());
        kpVar2.setGravity(17);
        kpVar2.setTextColor(d7c.q1(0.75f, -1));
        kpVar2.setText(uo6.M0(2131749663, null));
        kpVar2.setTextSize(cn.M(14.0f));
        linearLayout5.addView(kpVar2, eff.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.M = kpVar3;
        kpVar3.getDrawable().r(true, false);
        kpVar3.setGravity(17);
        kpVar3.setTextColor(d7c.q1(0.75f, -1));
        kpVar3.setText(cn.W2(uo6.a0(null, null, 2131749629, "0%")));
        kpVar3.setTextSize(cn.M(12.0f));
        linearLayout5.addView(kpVar3, eff.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        yi9 yi9Var = new yi9(context);
        this.N = yi9Var;
        yi9Var.setAutoRepeat(true);
        yi9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(yi9Var, eff.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131749640, null));
        linearLayout6.addView(textView2, eff.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, eff.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(d7c.q1(0.5f, -1));
        textView3.setTypeface(cn.o());
        textView3.setGravity(17);
        TextView m = k09.m(this.V, textView3, eff.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(cn.o());
        m.setGravity(17);
        m.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        m.setBackground(new adb(cn.M(14.0f), d7c.q1(0.08f, -1)));
        TextView m2 = k09.m(this.V, m, eff.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(d7c.q1(0.5f, -1));
        hd9.p(m2, 17, null, 2131749641);
        TextView m3 = k09.m(this.V, m2, eff.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(uo6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(cn.o());
        m3.setGravity(17);
        TextView m4 = k09.m(this.W, m3, eff.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, eff.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, eff.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(u51 u51Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(cn.M(100.0f));
        y41 y41Var = u51Var.e;
        y41Var.setCustomBackground(gradientDrawable);
        u51Var.l = true;
        y41Var.pillStyle = true;
        y41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        kcb[] kcbVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            kcbVarArr = this.n;
            if (i2 >= kcbVarArr.length) {
                break;
            }
            kcb kcbVar = kcbVarArr[i2];
            if (kcbVar != null) {
                cn.F2(kcbVar);
            }
            i2++;
        }
        gcb gcbVar = this.h;
        View[] viewArr = gcbVar.a;
        fcb fcbVar = gcbVar.L;
        if (fcbVar != null) {
            fcbVar.e = true;
            fcbVar.l = false;
            fcbVar.a.L = null;
            gcbVar.L = null;
        }
        ValueAnimator valueAnimator = gcbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            gcbVar.K = null;
        }
        gcbVar.J = -1;
        gcbVar.I = 0.0f;
        gcbVar.w.clear();
        gcbVar.x.clear();
        gcbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            gcbVar.H[i3] = 0.0f;
        }
        gcbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            gcbVar.addView(viewArr[i4], eff.e(v28.s1, v28.s1, 17));
        }
        Matrix.setIdentityM(gcbVar.c, 0);
        gcbVar.e = 0.0f;
        gcbVar.d = 0.0f;
        gcbVar.f = true;
        kcb kcbVar2 = new kcb(getContext());
        kcbVarArr[0] = kcbVar2;
        addView(kcbVar2, eff.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        kcb kcbVar3 = new kcb(getContext());
        kcbVarArr[1] = kcbVar3;
        addView(kcbVar3, eff.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        kcb kcbVar4 = new kcb(getContext());
        kcbVarArr[2] = kcbVar4;
        addView(kcbVar4, eff.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        kcb kcbVar5 = new kcb(getContext());
        kcbVarArr[3] = kcbVar5;
        addView(kcbVar5, eff.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < kcbVarArr.length; i5++) {
            slf.a(kcbVarArr[i5]);
            kcbVarArr[i5].setClickable(true);
            kcbVarArr[i5].setOnClickListener(new acb(this, (byte) 4));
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
        icb icbVar = this.f;
        icbVar.setVisibility(8);
        icbVar.setAlpha(0.0f);
        String M0 = uo6.M0(2131749663, null);
        kp kpVar = this.L;
        kpVar.setText(M0);
        kpVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        k55.c(i).j(j, new eq1(this, j, j, (byte) 2));
    }

    public final void c(ccb ccbVar) {
        if (ccbVar.d != null) {
            d(ccbVar, cn.W2(uo6.G(Math.round(ccbVar.f * 100.0f), "GiftCraftBackdropChance", ccbVar.d.name)));
        } else if (ccbVar.e != null) {
            d(ccbVar, cn.W2(uo6.G(Math.round(ccbVar.f * 100.0f), "GiftCraftSymbolChance", ccbVar.e.name)));
        }
    }

    public final void d(ccb ccbVar, SpannableStringBuilder spannableStringBuilder) {
        ss5 ss5Var = this.a0;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = ccbVar.getParent() instanceof View ? (View) ccbVar.getParent() : null;
        float x = ccbVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = ccbVar.getY() + (view != null ? view.getY() : 0.0f);
        ss5 ss5Var2 = new ss5(getContext(), 3);
        this.a0 = ss5Var2;
        ss5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        ss5 ss5Var3 = this.a0;
        ss5Var3.h = ss5.a(ss5Var3.getText(), this.a0.getTextPaint());
        ss5 ss5Var4 = this.a0;
        ss5Var4.O = Layout.Alignment.ALIGN_CENTER;
        ss5Var4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        addView(this.a0, eff.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - cn.M(100.0f));
        this.a0.q(0.0f, ((ccbVar.getWidth() / 2.0f) + x) - cn.M(2.0f));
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
        kcb[] kcbVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        ccb[] ccbVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        xfa xfaVar = this.e;
        kp kpVar = (kp) xfaVar.b;
        boolean z4 = true;
        if (kpVar != null) {
            kpVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            hcb hcbVar = (hcb) xfaVar.c;
            float f = giftsSuccessChance / 100.0f;
            hcbVar.d = f;
            if (!z) {
                hcbVar.b.f(true, f);
            }
            hcbVar.invalidate();
        }
        kp kpVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                nr2 nr2Var = new nr2(R.drawable.filled_add_album, 0);
                nr2Var.L = 0.65f;
                nr2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131749662, null));
            cn.M2(spannableStringBuilder2, this.r0, "+");
            kpVar2.setText(spannableStringBuilder2);
        } else {
            kpVar2.setText(cn.W2(uo6.a0(null, null, 2131749629, fc.R0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.c0;
        int i6 = i5 + 1;
        this.J.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.b0;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.f0 != null) {
            TL_stars.StarGift firstGift = getFirstGift();
            f8b f8bVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new co(this.f0, f8bVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                f8bVar.setText(TextUtils.concat(cn.W2(uo6.M0(2131749625, null)), "\n", spannableString, " ", cn.W2(uo6.a0(null, null, 2131749624, this.g0, uo6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new co(this.f0, f8bVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                f8bVar.setText(TextUtils.concat(cn.W2(uo6.M0(2131749623, null)), "\n", spannableString2, " ", cn.W2(uo6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = cq7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            kcbVarArr = this.n;
            if (i7 >= kcbVarArr.length) {
                break;
            }
            kcb kcbVar = kcbVarArr[i7];
            if (kcbVar != null) {
                TL_stars.StarGift starGift2 = kcbVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) zfb.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) zfb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        ccb[] ccbVarArr2 = this.y;
        if (isEmpty) {
            ccb ccbVar = ccbVarArr2[0];
            ccbVar.a(null);
            ccbVar.c(true, 0.0f);
            arrayList.add(ccbVar);
            for (int i9 = 1; i9 < 4; i9++) {
                ccbVarArr2[i9].setVisibility(8);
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
                    if (i12 >= kcbVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    kcb kcbVar2 = kcbVarArr[i12];
                    if (kcbVar2 != null) {
                        TL_stars.StarGift starGift3 = kcbVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
                            if (stargiftattributebackdrop.backdrop_id == intValue) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
                if (stargiftattributebackdrop != null) {
                    ccb ccbVar2 = ccbVarArr2[i11];
                    ccbVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    ccbVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(ccbVar2);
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
                ccbVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        ccb[] ccbVarArr3 = this.H;
        if (isEmpty2) {
            ccb ccbVar3 = ccbVarArr3[0];
            ccbVar3.b(null);
            ccbVar3.c(true, 0.0f);
            arrayList.add(ccbVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                ccbVarArr3[i15].setVisibility(8);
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
                    if (i18 >= kcbVarArr.length) {
                        ccbVarArr = ccbVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    kcb kcbVar3 = kcbVarArr[i18];
                    if (kcbVar3 != null) {
                        TL_stars.StarGift starGift4 = kcbVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) zfb.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                ccbVarArr = ccbVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    ccbVarArr3 = ccbVarArr;
                                }
                            }
                        }
                    }
                    ccbVarArr = ccbVarArr3;
                    i18++;
                    ccbVarArr3 = ccbVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    ccb ccbVar4 = ccbVarArr[i16];
                    ccbVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    ccbVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(ccbVar4);
                    i16 = i19;
                }
                ccbVarArr3 = ccbVarArr;
            }
            ccb[] ccbVarArr4 = ccbVarArr3;
            z2 = true;
            while (i16 < 4) {
                ccbVarArr4[i16].setVisibility(8);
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
            ccb ccbVar5 = (ccb) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (ccbVar5.getParent() != linearLayout) {
                ViewParent parent = ccbVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(ccbVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    ccbVar5.animate().cancel();
                    ccbVar5.clearAnimation();
                    ccbVar5.setTranslationX(0.0f);
                    ccbVar5.setTranslationY(0.0f);
                    ccbVar5.setTranslationZ(0.0f);
                    ccbVar5.setAlpha(0.0f);
                    ccbVar5.setScaleX(1.0f);
                    ccbVar5.setScaleY(1.0f);
                    ccbVar5.setRotation(0.0f);
                    ccbVar5.setRotationX(0.0f);
                    ccbVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(ccbVar5, eff.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            ccbVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < kcbVarArr.length; i21++) {
            kcb kcbVar4 = kcbVarArr[i21];
            if (kcbVar4 != null) {
                TL_stars.StarGift starGift5 = kcbVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= kcbVarArr.length) {
                                break;
                            }
                            kcb kcbVar5 = kcbVarArr[i22];
                            if (kcbVar5 != null) {
                                starGift = kcbVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i22++;
                        }
                        starGift = null;
                        kcbVarArr[i21].d((starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        kcbVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            kcb[] kcbVarArr = this.n;
            if (i >= kcbVarArr.length) {
                return null;
            }
            kcb kcbVar = kcbVarArr[i];
            if (kcbVar != null) {
                TL_stars.StarGift starGift = kcbVar.r;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift != null) {
                        return starGift;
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
            kcb[] kcbVarArr = this.n;
            if (i >= kcbVarArr.length) {
                return i2;
            }
            kcb kcbVar = kcbVarArr[i];
            if (kcbVar != null) {
                TL_stars.StarGift starGift = kcbVar.r;
                if (starGift == null) {
                    starGift = null;
                }
                if (starGift != null) {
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
            kcb[] kcbVarArr = this.n;
            if (i >= kcbVarArr.length) {
                return i2;
            }
            kcb kcbVar = kcbVarArr[i];
            if (kcbVar != null) {
                TL_stars.StarGift starGift = kcbVar.r;
                if ((starGift != null ? starGift : null) != null) {
                    if (starGift == null) {
                        starGift = null;
                    }
                    i2 += starGift.craft_chance_permille;
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 21));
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

    public void setOnAddGift(vwc vwcVar) {
        this.j0 = vwcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(xwc xwcVar) {
        this.i0 = xwcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
