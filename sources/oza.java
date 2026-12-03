// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oza extends FrameLayout {
    public final eza[] E;
    public final nm F;
    public final fza G;
    public final LinearLayout H;
    public final un I;
    public final un J;
    public final n79 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public a15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ek5 U;
    public final int[] V;
    public final int[] W;
    public final rtb a;
    public int a0;
    public final nza b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final eu[] d;
    public String d0;
    public final eu e;
    public ArrayList e0;
    public final kza f;
    public kic f0;
    public iic g0;
    public final iza h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public n79 m0;
    public final mza[] n;
    public SpannableStringBuilder n0;
    public final kva r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final eza[] y;

    public oza(Context context, rtb rtbVar) {
        super(context);
        eu[] euVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{wtb.p1(0.08f, -1), wtb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = rtbVar;
        nza nzaVar = new nza();
        this.b = nzaVar;
        Drawable e = z00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        nzaVar.g = e;
        setBackground(nzaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, sye.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
        frameLayout.addView(imageView, sye.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new dza(this, (byte) 0));
        d5f.a(imageView);
        ImageView k = ig4.k(context, R.drawable.msg_close);
        k.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
        frameLayout.addView(k, sye.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new dza(this, b));
        d5f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(of6.M0(2131749696, null));
        addView(textView, sye.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, sye.e(-1, -1, ds7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, sye.e(-1, -1, ds7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, sye.e(-1, -1, ds7.D1));
        kva kvaVar = new kva(context);
        this.r = kvaVar;
        kvaVar.setGravity(17);
        kvaVar.setTextSize(1, 13.0f);
        kvaVar.setTextColor(-1);
        frameLayout2.addView(kvaVar, sye.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        byte b2 = 2;
        layoutTransition.setDuration(2, 320L);
        byte b3 = 3;
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setInterpolator(3, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        layoutTransition.setInterpolator(4, j63Var);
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
        layoutTransition2.setInterpolator(2, j63Var);
        layoutTransition2.setInterpolator(3, j63Var);
        layoutTransition2.setInterpolator(0, j63Var);
        layoutTransition2.setInterpolator(1, j63Var);
        layoutTransition2.setInterpolator(4, j63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new eza[4];
        this.E = new eza[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            eza[] ezaVarArr = this.y;
            eza ezaVar = new eza(context);
            ezaVarArr[i2] = ezaVar;
            linearLayout3.addView(ezaVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new dza(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            eza[] ezaVarArr2 = this.E;
            eza ezaVar2 = new eza(context);
            ezaVarArr2[i3] = ezaVar2;
            linearLayout4.addView(ezaVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new dza(this, b3));
        }
        this.n = new mza[4];
        this.d = new eu[6];
        int i4 = 0;
        while (true) {
            euVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            eu euVar = new eu(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new c0b(ol.M(24.0f), wtb.p1(0.08f, -1)));
            euVar.addView(frameLayout5, sye.d(-1, -1.0f, ds7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            af0 af0Var = new af0(context);
            af0Var.setImageResource(R.drawable.large_forge);
            af0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(af0Var, sye.e(i5, i5, 17));
            if (b4 != 0) {
                af0Var.setTranslationX(ol.M(-4.0f));
                jza jzaVar = new jza(context);
                euVar.c = jzaVar;
                jzaVar.e = ol.M(37.0f);
                jzaVar.a.setStrokeWidth(ol.O(4.66f));
                frameLayout5.addView(jzaVar, sye.e(90, 90, 17));
                un unVar = new un(context, false, false, false);
                euVar.b = unVar;
                unVar.getDrawable().r(false, true);
                unVar.setTypeface(ol.o());
                unVar.setTextColor(-1);
                unVar.setTextSize(ol.M(14.0f));
                unVar.setGravity(17);
                unVar.setText("0%");
                frameLayout5.addView(unVar, sye.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            euVarArr[i4] = euVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = euVarArr[5];
        kza kzaVar = new kza(context);
        this.f = kzaVar;
        kzaVar.setVisibility(8);
        kzaVar.setAlpha(0.0f);
        addView(kzaVar, sye.d(ds7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        iza izaVar = new iza(context, this.d);
        this.h = izaVar;
        addView(izaVar, sye.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.F = nmVar;
        nmVar.setTextSize(1, 12.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setText(ol.F2(of6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
        nmVar.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        nmVar.setGravity(17);
        nmVar.setTextColor(-1);
        nmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        nmVar.setBackground(new c0b(ol.M(14.0f), wtb.p1(0.08f, -1)));
        d5f.b(nmVar, 0.02f, 1.2f);
        this.R.addView(nmVar, sye.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        nmVar.setOnClickListener(new v29(this, rtbVar, (byte) 21));
        this.R.addView(this.w, sye.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, sye.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        fza fzaVar = new fza();
        this.G = fzaVar;
        linearLayout5.setBackground(fzaVar);
        fzaVar.a(wtb.p1(0.08f, -1), wtb.p1(0.08f, -1));
        d5f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, sye.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new dza(this, (byte) 4));
        un unVar2 = new un(context, false, false, false);
        this.I = unVar2;
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        unVar2.setTextColor(wtb.p1(0.75f, -1));
        unVar2.setText(of6.M0(2131749735, null));
        unVar2.setTextSize(ol.M(14.0f));
        linearLayout5.addView(unVar2, sye.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        un unVar3 = new un(context, false, false, false);
        this.J = unVar3;
        unVar3.getDrawable().r(true, false);
        unVar3.setGravity(17);
        unVar3.setTextColor(wtb.p1(0.75f, -1));
        unVar3.setText(ol.T2(of6.a0(null, null, 2131749704, "0%")));
        unVar3.setTextSize(ol.M(12.0f));
        linearLayout5.addView(unVar3, sye.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        n79 n79Var = new n79(context);
        this.K = n79Var;
        n79Var.setAutoRepeat(true);
        n79Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(n79Var, sye.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131749712, null));
        linearLayout6.addView(textView2, sye.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, sye.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(wtb.p1(0.5f, -1));
        textView3.setTypeface(ol.o());
        textView3.setGravity(17);
        TextView l = np8.l(this.S, textView3, sye.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setGravity(17);
        l.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        l.setBackground(new c0b(ol.M(14.0f), wtb.p1(0.08f, -1)));
        TextView l2 = np8.l(this.S, l, sye.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(wtb.p1(0.5f, -1));
        cn9.q(l2, 17, null, 2131749713);
        TextView l3 = np8.l(this.S, l2, sye.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(of6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(ol.o());
        l3.setGravity(17);
        TextView l4 = np8.l(this.T, l3, sye.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, sye.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, sye.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        mza[] mzaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            mzaVarArr = this.n;
            if (i2 >= mzaVarArr.length) {
                break;
            }
            mza mzaVar = mzaVarArr[i2];
            if (mzaVar != null) {
                ol.C2(mzaVar);
            }
            i2++;
        }
        iza izaVar = this.h;
        View[] viewArr = izaVar.a;
        hza hzaVar = izaVar.I;
        if (hzaVar != null) {
            hzaVar.e = true;
            hzaVar.l = false;
            hzaVar.a.I = null;
            izaVar.I = null;
        }
        ValueAnimator valueAnimator = izaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            izaVar.H = null;
        }
        izaVar.G = -1;
        izaVar.F = 0.0f;
        izaVar.w.clear();
        izaVar.x.clear();
        izaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            izaVar.E[i3] = 0.0f;
        }
        izaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            izaVar.addView(viewArr[i4], sye.e(ds7.s1, ds7.s1, 17));
        }
        Matrix.setIdentityM(izaVar.c, 0);
        izaVar.e = 0.0f;
        izaVar.d = 0.0f;
        izaVar.f = true;
        mza mzaVar2 = new mza(getContext());
        mzaVarArr[0] = mzaVar2;
        addView(mzaVar2, sye.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        mza mzaVar3 = new mza(getContext());
        mzaVarArr[1] = mzaVar3;
        addView(mzaVar3, sye.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        mza mzaVar4 = new mza(getContext());
        mzaVarArr[2] = mzaVar4;
        addView(mzaVar4, sye.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        mza mzaVar5 = new mza(getContext());
        mzaVarArr[3] = mzaVar5;
        addView(mzaVar5, sye.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < mzaVarArr.length; i5++) {
            d5f.a(mzaVarArr[i5]);
            mzaVarArr[i5].setClickable(true);
            mzaVarArr[i5].setOnClickListener(new dza(this, (byte) 5));
        }
        d(false);
        this.i0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        this.F.setAlpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        kza kzaVar = this.f;
        kzaVar.setVisibility(8);
        kzaVar.setAlpha(0.0f);
        String M0 = of6.M0(2131749735, null);
        un unVar = this.I;
        unVar.setText(M0);
        unVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        wy4.c(i).j(j, new tn1(this, j, j, (byte) 2));
    }

    public final void b(eza ezaVar) {
        if (ezaVar.d != null) {
            c(ezaVar, ol.T2(of6.G(Math.round(ezaVar.f * 100.0f), "GiftCraftBackdropChance", ezaVar.d.name)));
        } else if (ezaVar.e != null) {
            c(ezaVar, ol.T2(of6.G(Math.round(ezaVar.f * 100.0f), "GiftCraftSymbolChance", ezaVar.e.name)));
        }
    }

    public final void c(eza ezaVar, SpannableStringBuilder spannableStringBuilder) {
        ek5 ek5Var = this.U;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = ezaVar.getParent() instanceof View ? (View) ezaVar.getParent() : null;
        float x = ezaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = ezaVar.getY() + (view != null ? view.getY() : 0.0f);
        ek5 ek5Var2 = new ek5(getContext(), 3);
        this.U = ek5Var2;
        ek5Var2.q(true);
        this.U.u(spannableStringBuilder);
        ek5 ek5Var3 = this.U;
        ek5Var3.h = ek5.a(ek5Var3.getText(), this.U.getTextPaint());
        ek5 ek5Var4 = this.U;
        ek5Var4.L = Layout.Alignment.ALIGN_CENTER;
        ek5Var4.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        addView(this.U, sye.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - ol.M(100.0f));
        this.U.p(0.0f, ((ezaVar.getWidth() / 2.0f) + x) - ol.M(2.0f));
        this.U.w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x04aa, code lost:
    
        if (r3 != null) goto L179;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z) {
        int i;
        mza[] mzaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        eza[] ezaVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        eu euVar = this.e;
        un unVar = (un) euVar.b;
        boolean z4 = true;
        if (unVar != null) {
            unVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            jza jzaVar = (jza) euVar.c;
            float f = giftsSuccessChance / 100.0f;
            jzaVar.d = f;
            if (!z) {
                jzaVar.b.e(true, f);
            }
            jzaVar.invalidate();
        }
        un unVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                mo2 mo2Var = new mo2(R.drawable.filled_add_album, 0);
                mo2Var.I = 0.65f;
                mo2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131749734, null));
            ol.J2(spannableStringBuilder2, this.n0, "+");
            unVar2.setText(spannableStringBuilder2);
        } else {
            unVar2.setText(ol.T2(of6.a0(null, null, 2131749704, cc.J0(getGiftsSuccessChance()))));
        }
        int i5 = (giftsSelectedCount == 0 ? 0 : giftsSelectedCount < 4 ? 1 : 2) << 1;
        int[] iArr = this.W;
        int i6 = i5 + 1;
        this.G.a(iArr[i5], iArr[i6]);
        int[] iArr2 = this.V;
        this.b.a(iArr2[i5], iArr2[i6]);
        this.f.a(iArr[i6], iArr[i5]);
        if (this.c0 != null) {
            TL_stars.StarGift firstGift = getFirstGift();
            kva kvaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new om(this.c0, kvaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                kvaVar.setText(TextUtils.concat(ol.T2(of6.M0(2131749700, null)), "\n", spannableString, " ", ol.T2(of6.a0(null, null, 2131749699, this.d0, of6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new om(this.c0, kvaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                kvaVar.setText(TextUtils.concat(ol.T2(of6.M0(2131749698, null)), "\n", spannableString2, " ", ol.T2(of6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = yg7.s1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            mzaVarArr = this.n;
            if (i7 >= mzaVarArr.length) {
                break;
            }
            mza mzaVar = mzaVarArr[i7];
            if (mzaVar != null) {
                TL_stars.StarGift starGift2 = mzaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) b3b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        eza[] ezaVarArr2 = this.y;
        if (isEmpty) {
            eza ezaVar = ezaVarArr2[0];
            ezaVar.a(null);
            ezaVar.c(true, 0.0f);
            arrayList.add(ezaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                ezaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= mzaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    mza mzaVar2 = mzaVarArr[i12];
                    if (mzaVar2 != null) {
                        TL_stars.StarGift starGift3 = mzaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    eza ezaVar2 = ezaVarArr2[i11];
                    ezaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    ezaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(ezaVar2);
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
                ezaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        eza[] ezaVarArr3 = this.E;
        if (isEmpty2) {
            eza ezaVar3 = ezaVarArr3[0];
            ezaVar3.b(null);
            ezaVar3.c(true, 0.0f);
            arrayList.add(ezaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                ezaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= mzaVarArr.length) {
                        ezaVarArr = ezaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    mza mzaVar3 = mzaVarArr[i18];
                    if (mzaVar3 != null) {
                        TL_stars.StarGift starGift4 = mzaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) b3b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                ezaVarArr = ezaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    ezaVarArr3 = ezaVarArr;
                                }
                            }
                        }
                    }
                    ezaVarArr = ezaVarArr3;
                    i18++;
                    ezaVarArr3 = ezaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    eza ezaVar4 = ezaVarArr[i16];
                    ezaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    ezaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(ezaVar4);
                    i16 = i19;
                }
                ezaVarArr3 = ezaVarArr;
            }
            eza[] ezaVarArr4 = ezaVarArr3;
            z2 = true;
            while (i16 < 4) {
                ezaVarArr4[i16].setVisibility(8);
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
            eza ezaVar5 = (eza) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (ezaVar5.getParent() != linearLayout) {
                ViewParent parent = ezaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(ezaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    ezaVar5.animate().cancel();
                    ezaVar5.clearAnimation();
                    ezaVar5.setTranslationX(0.0f);
                    ezaVar5.setTranslationY(0.0f);
                    ezaVar5.setTranslationZ(0.0f);
                    ezaVar5.setAlpha(0.0f);
                    ezaVar5.setScaleX(1.0f);
                    ezaVar5.setScaleY(1.0f);
                    ezaVar5.setRotation(0.0f);
                    ezaVar5.setRotationX(0.0f);
                    ezaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(ezaVar5, sye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            ezaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < mzaVarArr.length; i21++) {
            mza mzaVar4 = mzaVarArr[i21];
            if (mzaVar4 != null) {
                TL_stars.StarGift starGift5 = mzaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= mzaVarArr.length) {
                                break;
                            }
                            mza mzaVar5 = mzaVarArr[i23];
                            if (mzaVar5 != null) {
                                starGift = mzaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        mza mzaVar6 = mzaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = mzaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        mzaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = mzaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        mzaVar4.n = false;
                        imageView2.setImageResource(R.drawable.msg_close);
                    }
                    z7 = z3;
                }
            }
        }
    }

    public TL_stars.StarGift getFirstGift() {
        int i = 0;
        while (true) {
            mza[] mzaVarArr = this.n;
            if (i >= mzaVarArr.length) {
                return null;
            }
            mza mzaVar = mzaVarArr[i];
            if (mzaVar != null) {
                TL_stars.StarGift starGift = mzaVar.h;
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
            mza[] mzaVarArr = this.n;
            if (i >= mzaVarArr.length) {
                return i2;
            }
            mza mzaVar = mzaVarArr[i];
            if (mzaVar != null) {
                TL_stars.StarGift starGift = mzaVar.h;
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
            mza[] mzaVarArr = this.n;
            if (i >= mzaVarArr.length) {
                return i2;
            }
            mza mzaVar = mzaVarArr[i];
            if (mzaVar != null) {
                TL_stars.StarGift starGift = mzaVar.h;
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

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setOnAddGift(iic iicVar) {
        this.g0 = iicVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(kic kicVar) {
        this.f0 = kicVar;
    }
}
