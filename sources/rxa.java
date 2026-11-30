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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rxa extends FrameLayout {
    public final hxa[] E;
    public final gm F;
    public final ixa G;
    public final LinearLayout H;
    public final in I;
    public final in J;
    public final s59 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public kz4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ni5 U;
    public final int[] V;
    public final int[] W;
    public final trb a;
    public int a0;
    public final qxa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final st[] d;
    public String d0;
    public final st e;
    public ArrayList e0;
    public final nxa f;
    public igc f0;
    public ggc g0;
    public final lxa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public s59 m0;
    public final pxa[] n;
    public SpannableStringBuilder n0;
    public final nta r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final hxa[] y;

    public rxa(Context context, trb trbVar) {
        super(context);
        st[] stVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{xrb.p1(0.08f, -1), xrb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = trbVar;
        qxa qxaVar = new qxa();
        this.b = qxaVar;
        Drawable e = b00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        qxaVar.g = e;
        setBackground(qxaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, rwe.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new gxa(this, (byte) 0));
        c3f.a(imageView);
        ImageView k = se4.k(context, R.drawable.msg_close);
        k.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
        frameLayout.addView(k, rwe.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new gxa(this, b));
        c3f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131749696, null));
        addView(textView, rwe.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, rwe.e(-1, -1, lq7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, rwe.e(-1, -1, lq7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, rwe.e(-1, -1, lq7.D1));
        nta ntaVar = new nta(context);
        this.r = ntaVar;
        ntaVar.setGravity(17);
        ntaVar.setTextSize(1, 13.0f);
        ntaVar.setTextColor(-1);
        frameLayout2.addView(ntaVar, rwe.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        v43 v43Var = v43.h;
        layoutTransition.setInterpolator(2, v43Var);
        layoutTransition.setInterpolator(3, v43Var);
        layoutTransition.setInterpolator(0, v43Var);
        layoutTransition.setInterpolator(1, v43Var);
        layoutTransition.setInterpolator(4, v43Var);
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
        layoutTransition2.setInterpolator(2, v43Var);
        layoutTransition2.setInterpolator(3, v43Var);
        layoutTransition2.setInterpolator(0, v43Var);
        layoutTransition2.setInterpolator(1, v43Var);
        layoutTransition2.setInterpolator(4, v43Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new hxa[4];
        this.E = new hxa[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            hxa[] hxaVarArr = this.y;
            hxa hxaVar = new hxa(context);
            hxaVarArr[i2] = hxaVar;
            linearLayout3.addView(hxaVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new gxa(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            hxa[] hxaVarArr2 = this.E;
            hxa hxaVar2 = new hxa(context);
            hxaVarArr2[i3] = hxaVar2;
            linearLayout4.addView(hxaVar2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new gxa(this, b3));
        }
        this.n = new pxa[4];
        this.d = new st[6];
        int i4 = 0;
        while (true) {
            stVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            st stVar = new st(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new fya(hl.M(24.0f), xrb.p1(0.08f, -1)));
            stVar.addView(frameLayout5, rwe.d(-1, -1.0f, lq7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            de0 de0Var = new de0(context);
            de0Var.setImageResource(R.drawable.large_forge);
            de0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(de0Var, rwe.e(i5, i5, 17));
            if (b4 != 0) {
                de0Var.setTranslationX(hl.M(-4.0f));
                mxa mxaVar = new mxa(context);
                stVar.c = mxaVar;
                mxaVar.e = hl.M(37.0f);
                mxaVar.a.setStrokeWidth(hl.O(4.66f));
                frameLayout5.addView(mxaVar, rwe.e(90, 90, 17));
                in inVar = new in(context, false, false, false);
                stVar.b = inVar;
                inVar.getDrawable().r(false, true);
                inVar.setTypeface(hl.o());
                inVar.setTextColor(-1);
                inVar.setTextSize(hl.M(14.0f));
                inVar.setGravity(17);
                inVar.setText("0%");
                frameLayout5.addView(inVar, rwe.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            stVarArr[i4] = stVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = stVarArr[5];
        nxa nxaVar = new nxa(context);
        this.f = nxaVar;
        nxaVar.setVisibility(8);
        nxaVar.setAlpha(0.0f);
        addView(nxaVar, rwe.d(lq7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        lxa lxaVar = new lxa(context, this.d);
        this.h = lxaVar;
        addView(lxaVar, rwe.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        gm gmVar = new gm(context);
        this.F = gmVar;
        gmVar.setTextSize(1, 12.0f);
        gmVar.setTypeface(hl.o());
        gmVar.setText(hl.F2(xd6.M0(2131749692, null), false, hl.M(1.0f), hl.M(1.0f)));
        gmVar.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        gmVar.setGravity(17);
        gmVar.setTextColor(-1);
        gmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        gmVar.setBackground(new fya(hl.M(14.0f), xrb.p1(0.08f, -1)));
        c3f.b(gmVar, 0.02f, 1.2f);
        this.R.addView(gmVar, rwe.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        gmVar.setOnClickListener(new b19(this, trbVar, (byte) 20));
        this.R.addView(this.w, rwe.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, rwe.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        ixa ixaVar = new ixa();
        this.G = ixaVar;
        linearLayout5.setBackground(ixaVar);
        ixaVar.a(xrb.p1(0.08f, -1), xrb.p1(0.08f, -1));
        c3f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, rwe.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new gxa(this, (byte) 4));
        in inVar2 = new in(context, false, false, false);
        this.I = inVar2;
        inVar2.setTypeface(hl.o());
        inVar2.setGravity(17);
        inVar2.setTextColor(xrb.p1(0.75f, -1));
        inVar2.setText(xd6.M0(2131749735, null));
        inVar2.setTextSize(hl.M(14.0f));
        linearLayout5.addView(inVar2, rwe.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        in inVar3 = new in(context, false, false, false);
        this.J = inVar3;
        inVar3.getDrawable().r(true, false);
        inVar3.setGravity(17);
        inVar3.setTextColor(xrb.p1(0.75f, -1));
        inVar3.setText(hl.T2(xd6.a0(null, null, 2131749704, "0%")));
        inVar3.setTextSize(hl.M(12.0f));
        linearLayout5.addView(inVar3, rwe.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        s59 s59Var = new s59(context);
        this.K = s59Var;
        s59Var.setAutoRepeat(true);
        s59Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(s59Var, rwe.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hl.o());
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131749712, null));
        linearLayout6.addView(textView2, rwe.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, rwe.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xrb.p1(0.5f, -1));
        textView3.setTypeface(hl.o());
        textView3.setGravity(17);
        TextView l = tn8.l(this.S, textView3, rwe.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(hl.o());
        l.setGravity(17);
        l.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        l.setBackground(new fya(hl.M(14.0f), xrb.p1(0.08f, -1)));
        TextView l2 = tn8.l(this.S, l, rwe.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(xrb.p1(0.5f, -1));
        jl9.p(l2, 17, null, 2131749713);
        TextView l3 = tn8.l(this.S, l2, rwe.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(xd6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(hl.o());
        l3.setGravity(17);
        TextView l4 = tn8.l(this.T, l3, rwe.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, rwe.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, rwe.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        pxa[] pxaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            pxaVarArr = this.n;
            if (i2 >= pxaVarArr.length) {
                break;
            }
            pxa pxaVar = pxaVarArr[i2];
            if (pxaVar != null) {
                hl.C2(pxaVar);
            }
            i2++;
        }
        lxa lxaVar = this.h;
        View[] viewArr = lxaVar.a;
        kxa kxaVar = lxaVar.I;
        if (kxaVar != null) {
            kxaVar.e = true;
            kxaVar.l = false;
            kxaVar.a.I = null;
            lxaVar.I = null;
        }
        ValueAnimator valueAnimator = lxaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            lxaVar.H = null;
        }
        lxaVar.G = -1;
        lxaVar.F = 0.0f;
        lxaVar.w.clear();
        lxaVar.x.clear();
        lxaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            lxaVar.E[i3] = 0.0f;
        }
        lxaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            lxaVar.addView(viewArr[i4], rwe.e(lq7.s1, lq7.s1, 17));
        }
        Matrix.setIdentityM(lxaVar.c, 0);
        lxaVar.e = 0.0f;
        lxaVar.d = 0.0f;
        lxaVar.f = true;
        pxa pxaVar2 = new pxa(getContext());
        pxaVarArr[0] = pxaVar2;
        addView(pxaVar2, rwe.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        pxa pxaVar3 = new pxa(getContext());
        pxaVarArr[1] = pxaVar3;
        addView(pxaVar3, rwe.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        pxa pxaVar4 = new pxa(getContext());
        pxaVarArr[2] = pxaVar4;
        addView(pxaVar4, rwe.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        pxa pxaVar5 = new pxa(getContext());
        pxaVarArr[3] = pxaVar5;
        addView(pxaVar5, rwe.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < pxaVarArr.length; i5++) {
            c3f.a(pxaVarArr[i5]);
            pxaVarArr[i5].setClickable(true);
            pxaVarArr[i5].setOnClickListener(new gxa(this, (byte) 5));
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
        nxa nxaVar = this.f;
        nxaVar.setVisibility(8);
        nxaVar.setAlpha(0.0f);
        String M0 = xd6.M0(2131749735, null);
        in inVar = this.I;
        inVar.setText(M0);
        inVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        gx4.c(i).j(j, new um1(this, j, j, (byte) 2));
    }

    public final void b(hxa hxaVar) {
        if (hxaVar.d != null) {
            c(hxaVar, hl.T2(xd6.G(Math.round(hxaVar.f * 100.0f), "GiftCraftBackdropChance", hxaVar.d.name)));
        } else if (hxaVar.e != null) {
            c(hxaVar, hl.T2(xd6.G(Math.round(hxaVar.f * 100.0f), "GiftCraftSymbolChance", hxaVar.e.name)));
        }
    }

    public final void c(hxa hxaVar, SpannableStringBuilder spannableStringBuilder) {
        ni5 ni5Var = this.U;
        if (ni5Var != null) {
            ni5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = hxaVar.getParent() instanceof View ? (View) hxaVar.getParent() : null;
        float x = hxaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = hxaVar.getY() + (view != null ? view.getY() : 0.0f);
        ni5 ni5Var2 = new ni5(getContext(), 3);
        this.U = ni5Var2;
        ni5Var2.q(true);
        this.U.u(spannableStringBuilder);
        ni5 ni5Var3 = this.U;
        ni5Var3.h = ni5.a(ni5Var3.getText(), this.U.getTextPaint());
        ni5 ni5Var4 = this.U;
        ni5Var4.L = Layout.Alignment.ALIGN_CENTER;
        ni5Var4.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        addView(this.U, rwe.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - hl.M(100.0f));
        this.U.p(0.0f, ((hxaVar.getWidth() / 2.0f) + x) - hl.M(2.0f));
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
        pxa[] pxaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        hxa[] hxaVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        st stVar = this.e;
        in inVar = (in) stVar.b;
        boolean z4 = true;
        if (inVar != null) {
            inVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            mxa mxaVar = (mxa) stVar.c;
            float f = giftsSuccessChance / 100.0f;
            mxaVar.d = f;
            if (!z) {
                mxaVar.b.e(true, f);
            }
            mxaVar.invalidate();
        }
        in inVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                gn2 gn2Var = new gn2(R.drawable.filled_add_album, 0);
                gn2Var.I = 0.65f;
                gn2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131749734, null));
            hl.J2(spannableStringBuilder2, this.n0, "+");
            inVar2.setText(spannableStringBuilder2);
        } else {
            inVar2.setText(hl.T2(xd6.a0(null, null, 2131749704, cc.I0(getGiftsSuccessChance()))));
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
            nta ntaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new hm(this.c0, ntaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                ntaVar.setText(TextUtils.concat(hl.T2(xd6.M0(2131749700, null)), "\n", spannableString, " ", hl.T2(xd6.a0(null, null, 2131749699, this.d0, xd6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new hm(this.c0, ntaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                ntaVar.setText(TextUtils.concat(hl.T2(xd6.M0(2131749698, null)), "\n", spannableString2, " ", hl.T2(xd6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = ef7.s1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            pxaVarArr = this.n;
            if (i7 >= pxaVarArr.length) {
                break;
            }
            pxa pxaVar = pxaVarArr[i7];
            if (pxaVar != null) {
                TL_stars.StarGift starGift2 = pxaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) e1b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) e1b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        hxa[] hxaVarArr2 = this.y;
        if (isEmpty) {
            hxa hxaVar = hxaVarArr2[0];
            hxaVar.a(null);
            hxaVar.c(true, 0.0f);
            arrayList.add(hxaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                hxaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= pxaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    pxa pxaVar2 = pxaVarArr[i12];
                    if (pxaVar2 != null) {
                        TL_stars.StarGift starGift3 = pxaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) e1b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    hxa hxaVar2 = hxaVarArr2[i11];
                    hxaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    hxaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(hxaVar2);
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
                hxaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        hxa[] hxaVarArr3 = this.E;
        if (isEmpty2) {
            hxa hxaVar3 = hxaVarArr3[0];
            hxaVar3.b(null);
            hxaVar3.c(true, 0.0f);
            arrayList.add(hxaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                hxaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= pxaVarArr.length) {
                        hxaVarArr = hxaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    pxa pxaVar3 = pxaVarArr[i18];
                    if (pxaVar3 != null) {
                        TL_stars.StarGift starGift4 = pxaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) e1b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                hxaVarArr = hxaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    hxaVarArr3 = hxaVarArr;
                                }
                            }
                        }
                    }
                    hxaVarArr = hxaVarArr3;
                    i18++;
                    hxaVarArr3 = hxaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    hxa hxaVar4 = hxaVarArr[i16];
                    hxaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    hxaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(hxaVar4);
                    i16 = i19;
                }
                hxaVarArr3 = hxaVarArr;
            }
            hxa[] hxaVarArr4 = hxaVarArr3;
            z2 = true;
            while (i16 < 4) {
                hxaVarArr4[i16].setVisibility(8);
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
            hxa hxaVar5 = (hxa) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (hxaVar5.getParent() != linearLayout) {
                ViewParent parent = hxaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(hxaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    hxaVar5.animate().cancel();
                    hxaVar5.clearAnimation();
                    hxaVar5.setTranslationX(0.0f);
                    hxaVar5.setTranslationY(0.0f);
                    hxaVar5.setTranslationZ(0.0f);
                    hxaVar5.setAlpha(0.0f);
                    hxaVar5.setScaleX(1.0f);
                    hxaVar5.setScaleY(1.0f);
                    hxaVar5.setRotation(0.0f);
                    hxaVar5.setRotationX(0.0f);
                    hxaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(hxaVar5, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            hxaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < pxaVarArr.length; i21++) {
            pxa pxaVar4 = pxaVarArr[i21];
            if (pxaVar4 != null) {
                TL_stars.StarGift starGift5 = pxaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= pxaVarArr.length) {
                                break;
                            }
                            pxa pxaVar5 = pxaVarArr[i23];
                            if (pxaVar5 != null) {
                                starGift = pxaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        pxa pxaVar6 = pxaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = pxaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        pxaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = pxaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        pxaVar4.n = false;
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
            pxa[] pxaVarArr = this.n;
            if (i >= pxaVarArr.length) {
                return null;
            }
            pxa pxaVar = pxaVarArr[i];
            if (pxaVar != null) {
                TL_stars.StarGift starGift = pxaVar.h;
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
            pxa[] pxaVarArr = this.n;
            if (i >= pxaVarArr.length) {
                return i2;
            }
            pxa pxaVar = pxaVarArr[i];
            if (pxaVar != null) {
                TL_stars.StarGift starGift = pxaVar.h;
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
            pxa[] pxaVarArr = this.n;
            if (i >= pxaVarArr.length) {
                return i2;
            }
            pxa pxaVar = pxaVarArr[i];
            if (pxaVar != null) {
                TL_stars.StarGift starGift = pxaVar.h;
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

    public void setOnAddGift(ggc ggcVar) {
        this.g0 = ggcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(igc igcVar) {
        this.f0 = igcVar;
    }
}
