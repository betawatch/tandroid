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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gcb extends FrameLayout {
    public final vbb[] H;
    public final zn I;
    public final wbb J;
    public final LinearLayout K;
    public final ip L;
    public final ip M;
    public final ti9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public q85[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final bqd a;
    public ls5 a0;
    public final fcb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final qfa[] d;
    public int d0;
    public final qfa e;
    public long e0;
    public final ccb f;
    public TLRPC.Document f0;
    public String g0;
    public final acb h;
    public ArrayList h0;
    public zfe i0;
    public xfe j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final ecb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public ti9 q0;
    public final y7b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final vbb[] y;

    public gcb(Context context, final bqd bqdVar) {
        super(context);
        qfa[] qfaVarArr;
        int i = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{fqd.q1(0.08f, -1), fqd.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = bqdVar;
        fcb fcbVar = new fcb();
        this.b = fcbVar;
        Drawable e = w50.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        fcbVar.g = e;
        setBackground(fcbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, hyg.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new ucb(an.M(24.0f), fqd.q1(0.08f, -1)));
        frameLayout.addView(imageView, hyg.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        final byte b = 0;
        imageView.setOnClickListener(new sbb(this, b));
        y4h.a(imageView);
        ImageView l = jl4.l(context, R.drawable.msg_close);
        l.setBackground(new ucb(an.M(24.0f), fqd.q1(0.08f, -1)));
        frameLayout.addView(l, hyg.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b2 = 1;
        l.setOnClickListener(new sbb(this, b2));
        y4h.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(oo6.M0(2131749621, null));
        addView(textView, hyg.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, hyg.e(-1, -1, q28.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, hyg.e(-1, -1, q28.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, hyg.e(-1, -1, q28.D1));
        y7b y7bVar = new y7b(context);
        this.r = y7bVar;
        y7bVar.setGravity(17);
        y7bVar.setTextSize(1, 13.0f);
        y7bVar.setTextColor(-1);
        frameLayout2.addView(y7bVar, hyg.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        c93 c93Var = c93.h;
        layoutTransition.setInterpolator(2, c93Var);
        layoutTransition.setInterpolator(3, c93Var);
        layoutTransition.setInterpolator(0, c93Var);
        layoutTransition.setInterpolator(1, c93Var);
        layoutTransition.setInterpolator(4, c93Var);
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
        layoutTransition2.setInterpolator(2, c93Var);
        layoutTransition2.setInterpolator(3, c93Var);
        layoutTransition2.setInterpolator(0, c93Var);
        layoutTransition2.setInterpolator(1, c93Var);
        layoutTransition2.setInterpolator(4, c93Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new vbb[4];
        this.H = new vbb[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            vbb[] vbbVarArr = this.y;
            vbb vbbVar = new vbb(context);
            vbbVarArr[i2] = vbbVar;
            linearLayout3.addView(vbbVar, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new sbb(this, b3));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            vbb[] vbbVarArr2 = this.H;
            vbb vbbVar2 = new vbb(context);
            vbbVarArr2[i3] = vbbVar2;
            linearLayout4.addView(vbbVar2, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i3].setOnClickListener(new sbb(this, b4));
        }
        this.n = new ecb[4];
        this.d = new qfa[6];
        int i4 = 0;
        while (true) {
            qfaVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b5 = i4 == 5 ? b2 : (byte) 0;
            qfa qfaVar = new qfa(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new ucb(an.M(24.0f), fqd.q1(0.08f, -1)));
            qfaVar.addView(frameLayout5, hyg.d(-1, -1.0f, q28.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            vg0 vg0Var = new vg0(context);
            vg0Var.setImageResource(R.drawable.large_forge);
            vg0Var.setAlpha(b5 != 0 ? 1.0f : 0.45f);
            int i5 = b5 != 0 ? 42 : 64;
            frameLayout5.addView(vg0Var, hyg.e(i5, i5, 17));
            if (b5 != 0) {
                vg0Var.setTranslationX(an.M(-4.0f));
                bcb bcbVar = new bcb(context);
                qfaVar.c = bcbVar;
                bcbVar.e = an.M(37.0f);
                bcbVar.a.setStrokeWidth(an.O(4.66f));
                frameLayout5.addView(bcbVar, hyg.e(90, 90, 17));
                ip ipVar = new ip(context, false, false, false);
                qfaVar.b = ipVar;
                ipVar.getDrawable().r(false, true);
                ipVar.setTypeface(an.o());
                ipVar.setTextColor(-1);
                ipVar.setTextSize(an.M(14.0f));
                ipVar.setGravity(17);
                ipVar.setText("0%");
                frameLayout5.addView(ipVar, hyg.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            qfaVarArr[i4] = qfaVar;
            i4++;
            i = 6;
            b2 = 1;
        }
        this.e = qfaVarArr[5];
        ccb ccbVar = new ccb(context);
        this.f = ccbVar;
        ccbVar.setVisibility(8);
        ccbVar.setAlpha(0.0f);
        addView(ccbVar, hyg.d(q28.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        acb acbVar = new acb(context, this.d);
        this.h = acbVar;
        addView(acbVar, hyg.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        zn znVar = new zn(context);
        this.I = znVar;
        znVar.setTextSize(1, 12.0f);
        znVar.setTypeface(an.o());
        znVar.setText(an.J2(oo6.M0(2131749617, null), false, an.M(1.0f), an.M(1.0f)));
        znVar.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        znVar.setGravity(17);
        znVar.setTextColor(-1);
        znVar.setAlpha(this.h0 != null ? 1.0f : 0.25f);
        znVar.setBackground(new ucb(an.M(14.0f), fqd.q1(0.08f, -1)));
        y4h.b(znVar, 0.02f, 1.2f);
        this.U.addView(znVar, hyg.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        znVar.setOnClickListener(new View.OnClickListener(this) { // from class: tbb
            public final /* synthetic */ gcb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        gcb gcbVar = this.b;
                        if (gcbVar.I.getAlpha() >= 1.0f && !gcbVar.m0 && !gcbVar.o0 && gcbVar.h0 != null) {
                            new j9b(gcbVar.getContext(), bqdVar, gcbVar.d0, gcbVar.g0, gcbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        gcb gcbVar2 = this.b;
                        LinearLayout linearLayout5 = gcbVar2.K;
                        ecb[] ecbVarArr = gcbVar2.n;
                        if (gcbVar2.getAlpha() >= 1.0f && !gcbVar2.m0) {
                            if (gcbVar2.o0) {
                                gcbVar2.b(gcbVar2.d0, gcbVar2.e0, gcbVar2.f0, gcbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < ecbVarArr.length) {
                                        ecb ecbVar = ecbVarArr[i6];
                                        if (ecbVar != null) {
                                            TL_stars.StarGift starGift = ecbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && gcbVar2.i0 != null) {
                                        for (ecb ecbVar2 : ecbVarArr) {
                                            if (ecbVar2 != null && ecbVar2.n) {
                                                p51 I = new w51(gcbVar2, bqdVar).I(R.raw.timer_toast, oo6.M0(2131749639, null), oo6.M0(2131749638, null));
                                                t41 t41Var = I.e;
                                                if (t41Var instanceof m51) {
                                                    m51 m51Var = (m51) t41Var;
                                                    nj6 nj6Var = m51Var.b;
                                                    nj6 nj6Var2 = m51Var.c;
                                                    nj6Var.setTextSize(1, 15.0f);
                                                    nj6Var2.setTextSize(1, 15.0f);
                                                    nj6Var.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                    nj6Var2.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                }
                                                gcb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = gcbVar2.O;
                                        gcbVar2.m0 = true;
                                        gcbVar2.o0 = false;
                                        ls5 ls5Var = gcbVar2.a0;
                                        if (ls5Var != null) {
                                            ls5Var.f(true);
                                            gcbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        gcbVar2.P.setText(oo6.a0(null, null, 2131749642, fc.R0(gcbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < ecbVarArr.length; i7++) {
                                            ecb ecbVar3 = ecbVarArr[i7];
                                            if (ecbVar3 != null) {
                                                ecbVar3.setClickable(false);
                                                ecb ecbVar4 = ecbVarArr[i7];
                                                TL_stars.StarGift starGift2 = ecbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    ecbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < ecbVarArr.length) {
                                                ecb ecbVar5 = ecbVarArr[i8];
                                                if (ecbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = ecbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + oo6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        gcbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout5.animate().alpha(0.0f).start();
                                        gcbVar2.V.animate().alpha(1.0f).start();
                                        gcbVar2.T.animate().alpha(0.25f).start();
                                        gcbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (ecb ecbVar6 : ecbVarArr) {
                                            TL_stars.StarGift starGift4 = ecbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        gcbVar2.i0.a(arrayList2, new pm7(gcbVar2, arrayList2, (byte) 14), new ubb(gcbVar2, (byte) 0));
                                        break;
                                    } else {
                                        an.G3(linearLayout5);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, hyg.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, hyg.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        wbb wbbVar = new wbb();
        this.J = wbbVar;
        linearLayout5.setBackground(wbbVar);
        wbbVar.a(fqd.q1(0.08f, -1), fqd.q1(0.08f, -1));
        y4h.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, hyg.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        final byte b6 = 1;
        linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: tbb
            public final /* synthetic */ gcb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b6) {
                    case 0:
                        gcb gcbVar = this.b;
                        if (gcbVar.I.getAlpha() >= 1.0f && !gcbVar.m0 && !gcbVar.o0 && gcbVar.h0 != null) {
                            new j9b(gcbVar.getContext(), bqdVar, gcbVar.d0, gcbVar.g0, gcbVar.h0, true).show();
                            break;
                        }
                        break;
                    default:
                        gcb gcbVar2 = this.b;
                        LinearLayout linearLayout52 = gcbVar2.K;
                        ecb[] ecbVarArr = gcbVar2.n;
                        if (gcbVar2.getAlpha() >= 1.0f && !gcbVar2.m0) {
                            if (gcbVar2.o0) {
                                gcbVar2.b(gcbVar2.d0, gcbVar2.e0, gcbVar2.f0, gcbVar2.g0);
                                break;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < ecbVarArr.length) {
                                        ecb ecbVar = ecbVarArr[i6];
                                        if (ecbVar != null) {
                                            TL_stars.StarGift starGift = ecbVar.r;
                                            if ((starGift != null ? starGift : null) != null) {
                                                arrayList.add(starGift != null ? starGift : null);
                                            }
                                        }
                                        i6++;
                                    } else if (!arrayList.isEmpty() && gcbVar2.i0 != null) {
                                        for (ecb ecbVar2 : ecbVarArr) {
                                            if (ecbVar2 != null && ecbVar2.n) {
                                                p51 I = new w51(gcbVar2, bqdVar).I(R.raw.timer_toast, oo6.M0(2131749639, null), oo6.M0(2131749638, null));
                                                t41 t41Var = I.e;
                                                if (t41Var instanceof m51) {
                                                    m51 m51Var = (m51) t41Var;
                                                    nj6 nj6Var = m51Var.b;
                                                    nj6 nj6Var2 = m51Var.c;
                                                    nj6Var.setTextSize(1, 15.0f);
                                                    nj6Var2.setTextSize(1, 15.0f);
                                                    nj6Var.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                    nj6Var2.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                }
                                                gcb.a(I);
                                                I.j();
                                                break;
                                            }
                                        }
                                        TextView textView2 = gcbVar2.O;
                                        gcbVar2.m0 = true;
                                        gcbVar2.o0 = false;
                                        ls5 ls5Var = gcbVar2.a0;
                                        if (ls5Var != null) {
                                            ls5Var.f(true);
                                            gcbVar2.a0 = null;
                                        }
                                        textView2.setText("");
                                        gcbVar2.P.setText(oo6.a0(null, null, 2131749642, fc.R0(gcbVar2.getGiftsSuccessChance())));
                                        for (int i7 = 0; i7 < ecbVarArr.length; i7++) {
                                            ecb ecbVar3 = ecbVarArr[i7];
                                            if (ecbVar3 != null) {
                                                ecbVar3.setClickable(false);
                                                ecb ecbVar4 = ecbVarArr[i7];
                                                TL_stars.StarGift starGift2 = ecbVar4.r;
                                                if (starGift2 == null) {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 == null) {
                                                    ecbVar4.animate().alpha(0.0f).start();
                                                }
                                            }
                                        }
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < ecbVarArr.length) {
                                                ecb ecbVar5 = ecbVarArr[i8];
                                                if (ecbVar5 != null) {
                                                    TL_stars.StarGift starGift3 = ecbVar5.r;
                                                    if ((starGift3 != null ? starGift3 : null) != null) {
                                                        if (starGift3 == null) {
                                                            starGift3 = null;
                                                        }
                                                        textView2.setText(starGift3.title + " #" + oo6.E(starGift3.num, ','));
                                                    }
                                                }
                                                i8++;
                                            }
                                        }
                                        gcbVar2.U.animate().alpha(0.0f).start();
                                        linearLayout52.animate().alpha(0.0f).start();
                                        gcbVar2.V.animate().alpha(1.0f).start();
                                        gcbVar2.T.animate().alpha(0.25f).start();
                                        gcbVar2.N.d();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (ecb ecbVar6 : ecbVarArr) {
                                            TL_stars.StarGift starGift4 = ecbVar6.r;
                                            if ((starGift4 != null ? starGift4 : null) != null) {
                                                if (starGift4 == null) {
                                                    starGift4 = null;
                                                }
                                                arrayList2.add(starGift4);
                                            }
                                        }
                                        gcbVar2.i0.a(arrayList2, new pm7(gcbVar2, arrayList2, (byte) 14), new ubb(gcbVar2, (byte) 0));
                                        break;
                                    } else {
                                        an.G3(linearLayout52);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ip ipVar2 = new ip(context, false, false, false);
        this.L = ipVar2;
        ipVar2.setTypeface(an.o());
        ipVar2.setGravity(17);
        ipVar2.setTextColor(fqd.q1(0.75f, -1));
        ipVar2.setText(oo6.M0(2131749663, null));
        ipVar2.setTextSize(an.M(14.0f));
        linearLayout5.addView(ipVar2, hyg.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        ip ipVar3 = new ip(context, false, false, false);
        this.M = ipVar3;
        ipVar3.getDrawable().r(true, false);
        ipVar3.setGravity(17);
        ipVar3.setTextColor(fqd.q1(0.75f, -1));
        ipVar3.setText(an.X2(oo6.a0(null, null, 2131749629, "0%")));
        ipVar3.setTextSize(an.M(12.0f));
        linearLayout5.addView(ipVar3, hyg.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ti9 ti9Var = new ti9(context);
        this.N = ti9Var;
        ti9Var.setAutoRepeat(true);
        ti9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(ti9Var, hyg.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setGravity(17);
        textView2.setText(oo6.M0(2131749640, null));
        linearLayout6.addView(textView2, hyg.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, hyg.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(fqd.q1(0.5f, -1));
        textView3.setTypeface(an.o());
        textView3.setGravity(17);
        TextView m = g09.m(this.V, textView3, hyg.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(an.o());
        m.setGravity(17);
        m.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        m.setBackground(new ucb(an.M(14.0f), fqd.q1(0.08f, -1)));
        TextView m2 = g09.m(this.V, m, hyg.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(fqd.q1(0.5f, -1));
        dd9.p(m2, 17, null, 2131749641);
        TextView m3 = g09.m(this.V, m2, hyg.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(oo6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(an.o());
        m3.setGravity(17);
        TextView m4 = g09.m(this.W, m3, hyg.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, hyg.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, hyg.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(p51 p51Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(an.M(100.0f));
        t41 t41Var = p51Var.e;
        t41Var.setCustomBackground(gradientDrawable);
        p51Var.l = true;
        t41Var.pillStyle = true;
        t41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        ecb[] ecbVarArr;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            ecbVarArr = this.n;
            if (i2 >= ecbVarArr.length) {
                break;
            }
            ecb ecbVar = ecbVarArr[i2];
            if (ecbVar != null) {
                an.F2(ecbVar);
            }
            i2++;
        }
        acb acbVar = this.h;
        View[] viewArr = acbVar.a;
        zbb zbbVar = acbVar.L;
        if (zbbVar != null) {
            zbbVar.e = true;
            zbbVar.l = false;
            zbbVar.a.L = null;
            acbVar.L = null;
        }
        ValueAnimator valueAnimator = acbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            acbVar.K = null;
        }
        acbVar.J = -1;
        acbVar.I = 0.0f;
        acbVar.w.clear();
        acbVar.x.clear();
        acbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            acbVar.H[i3] = 0.0f;
        }
        acbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            acbVar.addView(viewArr[i4], hyg.e(q28.s1, q28.s1, 17));
        }
        Matrix.setIdentityM(acbVar.c, 0);
        acbVar.e = 0.0f;
        acbVar.d = 0.0f;
        acbVar.f = true;
        ecb ecbVar2 = new ecb(getContext());
        ecbVarArr[0] = ecbVar2;
        addView(ecbVar2, hyg.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        ecb ecbVar3 = new ecb(getContext());
        ecbVarArr[1] = ecbVar3;
        addView(ecbVar3, hyg.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        ecb ecbVar4 = new ecb(getContext());
        ecbVarArr[2] = ecbVar4;
        addView(ecbVar4, hyg.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        ecb ecbVar5 = new ecb(getContext());
        ecbVarArr[3] = ecbVar5;
        addView(ecbVar5, hyg.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < ecbVarArr.length; i5++) {
            y4h.a(ecbVarArr[i5]);
            ecbVarArr[i5].setClickable(true);
            ecbVarArr[i5].setOnClickListener(new sbb(this, (byte) 4));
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
        ccb ccbVar = this.f;
        ccbVar.setVisibility(8);
        ccbVar.setAlpha(0.0f);
        String M0 = oo6.M0(2131749663, null);
        ip ipVar = this.L;
        ipVar.setText(M0);
        ipVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        g55.c(i).j(j, new zp1(this, j, j, (byte) 2));
    }

    public final void c(vbb vbbVar) {
        if (vbbVar.d != null) {
            d(vbbVar, an.X2(oo6.G(Math.round(vbbVar.f * 100.0f), "GiftCraftBackdropChance", vbbVar.d.name)));
        } else if (vbbVar.e != null) {
            d(vbbVar, an.X2(oo6.G(Math.round(vbbVar.f * 100.0f), "GiftCraftSymbolChance", vbbVar.e.name)));
        }
    }

    public final void d(vbb vbbVar, SpannableStringBuilder spannableStringBuilder) {
        ls5 ls5Var = this.a0;
        if (ls5Var != null) {
            ls5Var.f(true);
            this.a0 = null;
        }
        if (this.m0 || this.o0) {
            return;
        }
        View view = vbbVar.getParent() instanceof View ? (View) vbbVar.getParent() : null;
        float x = vbbVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = vbbVar.getY() + (view != null ? view.getY() : 0.0f);
        ls5 ls5Var2 = new ls5(getContext(), 3);
        this.a0 = ls5Var2;
        ls5Var2.r(true);
        this.a0.v(spannableStringBuilder);
        ls5 ls5Var3 = this.a0;
        ls5Var3.h = ls5.a(ls5Var3.getText(), this.a0.getTextPaint());
        ls5 ls5Var4 = this.a0;
        ls5Var4.O = Layout.Alignment.ALIGN_CENTER;
        ls5Var4.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        addView(this.a0, hyg.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a0.setTranslationY(y - an.M(100.0f));
        this.a0.q(0.0f, ((vbbVar.getWidth() / 2.0f) + x) - an.M(2.0f));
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
        ecb[] ecbVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        vbb[] vbbVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        qfa qfaVar = this.e;
        ip ipVar = (ip) qfaVar.b;
        boolean z4 = true;
        if (ipVar != null) {
            ipVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            bcb bcbVar = (bcb) qfaVar.c;
            float f = giftsSuccessChance / 100.0f;
            bcbVar.d = f;
            if (!z) {
                bcbVar.b.f(true, f);
            }
            bcbVar.invalidate();
        }
        ip ipVar2 = this.M;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.r0 == null) {
                this.r0 = new SpannableStringBuilder("+");
                gr2 gr2Var = new gr2(R.drawable.filled_add_album, 0);
                gr2Var.L = 0.65f;
                gr2Var.M = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.r0;
                spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131749662, null));
            an.N2(spannableStringBuilder2, this.r0, "+");
            ipVar2.setText(spannableStringBuilder2);
        } else {
            ipVar2.setText(an.X2(oo6.a0(null, null, 2131749629, fc.R0(getGiftsSuccessChance()))));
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
            y7b y7bVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new ao(this.f0, y7bVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                y7bVar.setText(TextUtils.concat(an.X2(oo6.M0(2131749625, null)), "\n", spannableString, " ", an.X2(oo6.a0(null, null, 2131749624, this.g0, oo6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new ao(this.f0, y7bVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                y7bVar.setText(TextUtils.concat(an.X2(oo6.M0(2131749623, null)), "\n", spannableString2, " ", an.X2(oo6.a0(null, null, 2131749622, this.g0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = wp7.w1(this.d0).b4;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            ecbVarArr = this.n;
            if (i7 >= ecbVarArr.length) {
                break;
            }
            ecb ecbVar = ecbVarArr[i7];
            if (ecbVar != null) {
                TL_stars.StarGift starGift2 = ecbVar.r;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) tfb.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        vbb[] vbbVarArr2 = this.y;
        if (isEmpty) {
            vbb vbbVar = vbbVarArr2[0];
            vbbVar.a(null);
            vbbVar.c(true, 0.0f);
            arrayList.add(vbbVar);
            for (int i9 = 1; i9 < 4; i9++) {
                vbbVarArr2[i9].setVisibility(8);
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
                    if (i12 >= ecbVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    ecb ecbVar2 = ecbVarArr[i12];
                    if (ecbVar2 != null) {
                        TL_stars.StarGift starGift3 = ecbVar2.r;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    vbb vbbVar2 = vbbVarArr2[i11];
                    vbbVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    vbbVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(vbbVar2);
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
                vbbVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        vbb[] vbbVarArr3 = this.H;
        if (isEmpty2) {
            vbb vbbVar3 = vbbVarArr3[0];
            vbbVar3.b(null);
            vbbVar3.c(true, 0.0f);
            arrayList.add(vbbVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                vbbVarArr3[i15].setVisibility(8);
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
                    if (i18 >= ecbVarArr.length) {
                        vbbVarArr = vbbVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    ecb ecbVar3 = ecbVarArr[i18];
                    if (ecbVar3 != null) {
                        TL_stars.StarGift starGift4 = ecbVar3.r;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) tfb.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                vbbVarArr = vbbVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    vbbVarArr3 = vbbVarArr;
                                }
                            }
                        }
                    }
                    vbbVarArr = vbbVarArr3;
                    i18++;
                    vbbVarArr3 = vbbVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    vbb vbbVar4 = vbbVarArr[i16];
                    vbbVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    vbbVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(vbbVar4);
                    i16 = i19;
                }
                vbbVarArr3 = vbbVarArr;
            }
            vbb[] vbbVarArr4 = vbbVarArr3;
            z2 = true;
            while (i16 < 4) {
                vbbVarArr4[i16].setVisibility(8);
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
            vbb vbbVar5 = (vbb) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (vbbVar5.getParent() != linearLayout) {
                ViewParent parent = vbbVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(vbbVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    vbbVar5.animate().cancel();
                    vbbVar5.clearAnimation();
                    vbbVar5.setTranslationX(0.0f);
                    vbbVar5.setTranslationY(0.0f);
                    vbbVar5.setTranslationZ(0.0f);
                    vbbVar5.setAlpha(0.0f);
                    vbbVar5.setScaleX(1.0f);
                    vbbVar5.setScaleY(1.0f);
                    vbbVar5.setRotation(0.0f);
                    vbbVar5.setRotationX(0.0f);
                    vbbVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(vbbVar5, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            vbbVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.I.animate().alpha(this.s ? 0.0f : this.h0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < ecbVarArr.length; i21++) {
            ecb ecbVar4 = ecbVarArr[i21];
            if (ecbVar4 != null) {
                TL_stars.StarGift starGift5 = ecbVar4.r;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    if (z7) {
                        int i22 = i21 + 1;
                        while (true) {
                            if (i22 >= ecbVarArr.length) {
                                break;
                            }
                            ecb ecbVar5 = ecbVarArr[i22];
                            if (ecbVar5 != null) {
                                starGift = ecbVar5.r;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i22++;
                        }
                        starGift = null;
                        ecbVarArr[i21].d((starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2);
                        z3 = false;
                    } else {
                        z3 = false;
                        ecbVar4.d(false);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            ecb[] ecbVarArr = this.n;
            if (i >= ecbVarArr.length) {
                return null;
            }
            ecb ecbVar = ecbVarArr[i];
            if (ecbVar != null) {
                TL_stars.StarGift starGift = ecbVar.r;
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
            ecb[] ecbVarArr = this.n;
            if (i >= ecbVarArr.length) {
                return i2;
            }
            ecb ecbVar = ecbVarArr[i];
            if (ecbVar != null) {
                TL_stars.StarGift starGift = ecbVar.r;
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
            ecb[] ecbVarArr = this.n;
            if (i >= ecbVarArr.length) {
                return i2;
            }
            ecb ecbVar = ecbVarArr[i];
            if (ecbVar != null) {
                TL_stars.StarGift starGift = ecbVar.r;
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
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 21));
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

    public void setOnAddGift(xfe xfeVar) {
        this.j0 = xfeVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(zfe zfeVar) {
        this.i0 = zfeVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
