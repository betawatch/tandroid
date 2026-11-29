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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rwa extends FrameLayout {
    public final hwa[] E;
    public final gn F;
    public final iwa G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final t49 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public lz4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ei5 U;
    public final int[] V;
    public final int[] W;
    public final wqb a;
    public int a0;
    public final qwa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final su[] d;
    public String d0;
    public final su e;
    public ArrayList e0;
    public final nwa f;
    public mfc f0;
    public kfc g0;
    public final lwa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public t49 m0;
    public final pwa[] n;
    public SpannableStringBuilder n0;
    public final osa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final hwa[] y;

    public rwa(Context context, wqb wqbVar) {
        super(context);
        su[] suVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{brb.p1(0.08f, -1), brb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = wqbVar;
        qwa qwaVar = new qwa();
        this.b = qwaVar;
        Drawable e = b10.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        qwaVar.g = e;
        setBackground(qwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, dve.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
        frameLayout.addView(imageView, dve.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new fwa(this, (byte) 0));
        s1f.a(imageView);
        ImageView k = te4.k(context, R.drawable.msg_close);
        k.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
        frameLayout.addView(k, dve.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new fwa(this, b));
        s1f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131749672, null));
        addView(textView, dve.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, dve.e(-1, -1, op7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, dve.e(-1, -1, op7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, dve.e(-1, -1, op7.D1));
        osa osaVar = new osa(context);
        this.r = osaVar;
        osaVar.setGravity(17);
        osaVar.setTextSize(1, 13.0f);
        osaVar.setTextColor(-1);
        frameLayout2.addView(osaVar, dve.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        r53 r53Var = r53.h;
        layoutTransition.setInterpolator(2, r53Var);
        layoutTransition.setInterpolator(3, r53Var);
        layoutTransition.setInterpolator(0, r53Var);
        layoutTransition.setInterpolator(1, r53Var);
        layoutTransition.setInterpolator(4, r53Var);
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
        layoutTransition2.setInterpolator(2, r53Var);
        layoutTransition2.setInterpolator(3, r53Var);
        layoutTransition2.setInterpolator(0, r53Var);
        layoutTransition2.setInterpolator(1, r53Var);
        layoutTransition2.setInterpolator(4, r53Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new hwa[4];
        this.E = new hwa[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            hwa[] hwaVarArr = this.y;
            hwa hwaVar = new hwa(context);
            hwaVarArr[i2] = hwaVar;
            linearLayout3.addView(hwaVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new fwa(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            hwa[] hwaVarArr2 = this.E;
            hwa hwaVar2 = new hwa(context);
            hwaVarArr2[i3] = hwaVar2;
            linearLayout4.addView(hwaVar2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new fwa(this, b3));
        }
        this.n = new pwa[4];
        this.d = new su[6];
        int i4 = 0;
        while (true) {
            suVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            su suVar = new su(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new fxa(hm.L(24.0f), brb.p1(0.08f, -1)));
            suVar.addView(frameLayout5, dve.d(-1, -1.0f, op7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            df0 df0Var = new df0(context);
            df0Var.setImageResource(R.drawable.large_forge);
            df0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(df0Var, dve.e(i5, i5, 17));
            if (b4 != 0) {
                df0Var.setTranslationX(hm.L(-4.0f));
                mwa mwaVar = new mwa(context);
                suVar.c = mwaVar;
                mwaVar.e = hm.L(37.0f);
                mwaVar.a.setStrokeWidth(hm.N(4.66f));
                frameLayout5.addView(mwaVar, dve.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                suVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(hm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(hm.L(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, dve.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            suVarArr[i4] = suVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = suVarArr[5];
        nwa nwaVar = new nwa(context);
        this.f = nwaVar;
        nwaVar.setVisibility(8);
        nwaVar.setAlpha(0.0f);
        addView(nwaVar, dve.d(op7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        lwa lwaVar = new lwa(context, this.d);
        this.h = lwaVar;
        addView(lwaVar, dve.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        gn gnVar = new gn(context);
        this.F = gnVar;
        gnVar.setTextSize(1, 12.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setText(hm.E2(nd6.M0(2131749668, null), false, hm.L(1.0f), hm.L(1.0f)));
        gnVar.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        gnVar.setGravity(17);
        gnVar.setTextColor(-1);
        gnVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        gnVar.setBackground(new fxa(hm.L(14.0f), brb.p1(0.08f, -1)));
        s1f.b(gnVar, 0.02f, 1.2f);
        this.R.addView(gnVar, dve.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        gnVar.setOnClickListener(new y09(this, wqbVar, (byte) 19));
        this.R.addView(this.w, dve.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, dve.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        iwa iwaVar = new iwa();
        this.G = iwaVar;
        linearLayout5.setBackground(iwaVar);
        iwaVar.a(brb.p1(0.08f, -1), brb.p1(0.08f, -1));
        s1f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, dve.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new fwa(this, (byte) 4));
        jo joVar2 = new jo(context, false, false, false);
        this.I = joVar2;
        joVar2.setTypeface(hm.o());
        joVar2.setGravity(17);
        joVar2.setTextColor(brb.p1(0.75f, -1));
        joVar2.setText(nd6.M0(2131749711, null));
        joVar2.setTextSize(hm.L(14.0f));
        linearLayout5.addView(joVar2, dve.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(brb.p1(0.75f, -1));
        joVar3.setText(hm.S2(nd6.a0(null, null, 2131749680, "0%")));
        joVar3.setTextSize(hm.L(12.0f));
        linearLayout5.addView(joVar3, dve.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        t49 t49Var = new t49(context);
        this.K = t49Var;
        t49Var.setAutoRepeat(true);
        t49Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(t49Var, dve.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131749688, null));
        linearLayout6.addView(textView2, dve.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, dve.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(brb.p1(0.5f, -1));
        textView3.setTypeface(hm.o());
        textView3.setGravity(17);
        TextView l = um8.l(this.S, textView3, dve.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(hm.o());
        l.setGravity(17);
        l.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        l.setBackground(new fxa(hm.L(14.0f), brb.p1(0.08f, -1)));
        TextView l2 = um8.l(this.S, l, dve.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(brb.p1(0.5f, -1));
        mk9.q(l2, 17, null, 2131749689);
        TextView l3 = um8.l(this.S, l2, dve.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(nd6.M0(2131749702, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(hm.o());
        l3.setGravity(17);
        TextView l4 = um8.l(this.T, l3, dve.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, dve.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, dve.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        pwa[] pwaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            pwaVarArr = this.n;
            if (i2 >= pwaVarArr.length) {
                break;
            }
            pwa pwaVar = pwaVarArr[i2];
            if (pwaVar != null) {
                hm.B2(pwaVar);
            }
            i2++;
        }
        lwa lwaVar = this.h;
        View[] viewArr = lwaVar.a;
        kwa kwaVar = lwaVar.I;
        if (kwaVar != null) {
            kwaVar.e = true;
            kwaVar.l = false;
            kwaVar.a.I = null;
            lwaVar.I = null;
        }
        ValueAnimator valueAnimator = lwaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            lwaVar.H = null;
        }
        lwaVar.G = -1;
        lwaVar.F = 0.0f;
        lwaVar.w.clear();
        lwaVar.x.clear();
        lwaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            lwaVar.E[i3] = 0.0f;
        }
        lwaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            lwaVar.addView(viewArr[i4], dve.e(op7.s1, op7.s1, 17));
        }
        Matrix.setIdentityM(lwaVar.c, 0);
        lwaVar.e = 0.0f;
        lwaVar.d = 0.0f;
        lwaVar.f = true;
        pwa pwaVar2 = new pwa(getContext());
        pwaVarArr[0] = pwaVar2;
        addView(pwaVar2, dve.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        pwa pwaVar3 = new pwa(getContext());
        pwaVarArr[1] = pwaVar3;
        addView(pwaVar3, dve.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        pwa pwaVar4 = new pwa(getContext());
        pwaVarArr[2] = pwaVar4;
        addView(pwaVar4, dve.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        pwa pwaVar5 = new pwa(getContext());
        pwaVarArr[3] = pwaVar5;
        addView(pwaVar5, dve.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < pwaVarArr.length; i5++) {
            s1f.a(pwaVarArr[i5]);
            pwaVarArr[i5].setClickable(true);
            pwaVarArr[i5].setOnClickListener(new fwa(this, (byte) 5));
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
        nwa nwaVar = this.f;
        nwaVar.setVisibility(8);
        nwaVar.setAlpha(0.0f);
        String M0 = nd6.M0(2131749711, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        gx4.c(i).j(j, new sn1(this, j, j, (byte) 2));
    }

    public final void b(hwa hwaVar) {
        if (hwaVar.d != null) {
            c(hwaVar, hm.S2(nd6.G(Math.round(hwaVar.f * 100.0f), "GiftCraftBackdropChance", hwaVar.d.name)));
        } else if (hwaVar.e != null) {
            c(hwaVar, hm.S2(nd6.G(Math.round(hwaVar.f * 100.0f), "GiftCraftSymbolChance", hwaVar.e.name)));
        }
    }

    public final void c(hwa hwaVar, SpannableStringBuilder spannableStringBuilder) {
        ei5 ei5Var = this.U;
        if (ei5Var != null) {
            ei5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = hwaVar.getParent() instanceof View ? (View) hwaVar.getParent() : null;
        float x = hwaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = hwaVar.getY() + (view != null ? view.getY() : 0.0f);
        ei5 ei5Var2 = new ei5(getContext(), 3);
        this.U = ei5Var2;
        ei5Var2.q(true);
        this.U.u(spannableStringBuilder);
        ei5 ei5Var3 = this.U;
        ei5Var3.h = ei5.a(ei5Var3.getText(), this.U.getTextPaint());
        ei5 ei5Var4 = this.U;
        ei5Var4.L = Layout.Alignment.ALIGN_CENTER;
        ei5Var4.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        addView(this.U, dve.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - hm.L(100.0f));
        this.U.p(0.0f, ((hwaVar.getWidth() / 2.0f) + x) - hm.L(2.0f));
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
        pwa[] pwaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        hwa[] hwaVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        su suVar = this.e;
        jo joVar = (jo) suVar.b;
        boolean z4 = true;
        if (joVar != null) {
            joVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            mwa mwaVar = (mwa) suVar.c;
            float f = giftsSuccessChance / 100.0f;
            mwaVar.d = f;
            if (!z) {
                mwaVar.b.e(true, f);
            }
            mwaVar.invalidate();
        }
        jo joVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                do2 do2Var = new do2(R.drawable.filled_add_album, 0);
                do2Var.I = 0.65f;
                do2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131749710, null));
            hm.I2(spannableStringBuilder2, this.n0, "+");
            joVar2.setText(spannableStringBuilder2);
        } else {
            joVar2.setText(hm.S2(nd6.a0(null, null, 2131749680, cc.J0(getGiftsSuccessChance()))));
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
            osa osaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new hn(this.c0, osaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                osaVar.setText(TextUtils.concat(hm.S2(nd6.M0(2131749676, null)), "\n", spannableString, " ", hm.S2(nd6.a0(null, null, 2131749675, this.d0, nd6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new hn(this.c0, osaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                osaVar.setText(TextUtils.concat(hm.S2(nd6.M0(2131749674, null)), "\n", spannableString2, " ", hm.S2(nd6.a0(null, null, 2131749673, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = ye7.t1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            pwaVarArr = this.n;
            if (i7 >= pwaVarArr.length) {
                break;
            }
            pwa pwaVar = pwaVarArr[i7];
            if (pwaVar != null) {
                TL_stars.StarGift starGift2 = pwaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) e0b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) e0b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        hwa[] hwaVarArr2 = this.y;
        if (isEmpty) {
            hwa hwaVar = hwaVarArr2[0];
            hwaVar.a(null);
            hwaVar.c(true, 0.0f);
            arrayList.add(hwaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                hwaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= pwaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    pwa pwaVar2 = pwaVarArr[i12];
                    if (pwaVar2 != null) {
                        TL_stars.StarGift starGift3 = pwaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e0b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    hwa hwaVar2 = hwaVarArr2[i11];
                    hwaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    hwaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(hwaVar2);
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
                hwaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        hwa[] hwaVarArr3 = this.E;
        if (isEmpty2) {
            hwa hwaVar3 = hwaVarArr3[0];
            hwaVar3.b(null);
            hwaVar3.c(true, 0.0f);
            arrayList.add(hwaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                hwaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= pwaVarArr.length) {
                        hwaVarArr = hwaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    pwa pwaVar3 = pwaVarArr[i18];
                    if (pwaVar3 != null) {
                        TL_stars.StarGift starGift4 = pwaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) e0b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                hwaVarArr = hwaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    hwaVarArr3 = hwaVarArr;
                                }
                            }
                        }
                    }
                    hwaVarArr = hwaVarArr3;
                    i18++;
                    hwaVarArr3 = hwaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    hwa hwaVar4 = hwaVarArr[i16];
                    hwaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    hwaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(hwaVar4);
                    i16 = i19;
                }
                hwaVarArr3 = hwaVarArr;
            }
            hwa[] hwaVarArr4 = hwaVarArr3;
            z2 = true;
            while (i16 < 4) {
                hwaVarArr4[i16].setVisibility(8);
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
            hwa hwaVar5 = (hwa) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (hwaVar5.getParent() != linearLayout) {
                ViewParent parent = hwaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(hwaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    hwaVar5.animate().cancel();
                    hwaVar5.clearAnimation();
                    hwaVar5.setTranslationX(0.0f);
                    hwaVar5.setTranslationY(0.0f);
                    hwaVar5.setTranslationZ(0.0f);
                    hwaVar5.setAlpha(0.0f);
                    hwaVar5.setScaleX(1.0f);
                    hwaVar5.setScaleY(1.0f);
                    hwaVar5.setRotation(0.0f);
                    hwaVar5.setRotationX(0.0f);
                    hwaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(hwaVar5, dve.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            hwaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < pwaVarArr.length; i21++) {
            pwa pwaVar4 = pwaVarArr[i21];
            if (pwaVar4 != null) {
                TL_stars.StarGift starGift5 = pwaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= pwaVarArr.length) {
                                break;
                            }
                            pwa pwaVar5 = pwaVarArr[i23];
                            if (pwaVar5 != null) {
                                starGift = pwaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        pwa pwaVar6 = pwaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = pwaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        pwaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = pwaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        pwaVar4.n = false;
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
            pwa[] pwaVarArr = this.n;
            if (i >= pwaVarArr.length) {
                return null;
            }
            pwa pwaVar = pwaVarArr[i];
            if (pwaVar != null) {
                TL_stars.StarGift starGift = pwaVar.h;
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
            pwa[] pwaVarArr = this.n;
            if (i >= pwaVarArr.length) {
                return i2;
            }
            pwa pwaVar = pwaVarArr[i];
            if (pwaVar != null) {
                TL_stars.StarGift starGift = pwaVar.h;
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
            pwa[] pwaVarArr = this.n;
            if (i >= pwaVarArr.length) {
                return i2;
            }
            pwa pwaVar = pwaVarArr[i];
            if (pwaVar != null) {
                TL_stars.StarGift starGift = pwaVar.h;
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

    public void setOnAddGift(kfc kfcVar) {
        this.g0 = kfcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(mfc mfcVar) {
        this.f0 = mfcVar;
    }
}
