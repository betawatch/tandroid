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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pza extends FrameLayout {
    public final fza[] E;
    public final nm F;
    public final gza G;
    public final LinearLayout H;
    public final un I;
    public final un J;
    public final o79 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public b15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public fk5 U;
    public final int[] V;
    public final int[] W;
    public final stb a;
    public int a0;
    public final oza b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final eu[] d;
    public String d0;
    public final eu e;
    public ArrayList e0;
    public final lza f;
    public lic f0;
    public jic g0;
    public final jza h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public o79 m0;
    public final nza[] n;
    public SpannableStringBuilder n0;
    public final lva r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final fza[] y;

    public pza(Context context, stb stbVar) {
        super(context);
        eu[] euVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{xtb.p1(0.08f, -1), xtb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = stbVar;
        oza ozaVar = new oza();
        this.b = ozaVar;
        Drawable e = z00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        ozaVar.g = e;
        setBackground(ozaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, tye.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
        frameLayout.addView(imageView, tye.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new eza(this, (byte) 0));
        e5f.a(imageView);
        ImageView k = jg4.k(context, R.drawable.msg_close);
        k.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
        frameLayout.addView(k, tye.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new eza(this, b));
        e5f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(pf6.M0(2131749696, null));
        addView(textView, tye.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, tye.e(-1, -1, es7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, tye.e(-1, -1, es7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, tye.e(-1, -1, es7.D1));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setGravity(17);
        lvaVar.setTextSize(1, 13.0f);
        lvaVar.setTextColor(-1);
        frameLayout2.addView(lvaVar, tye.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new fza[4];
        this.E = new fza[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            fza[] fzaVarArr = this.y;
            fza fzaVar = new fza(context);
            fzaVarArr[i2] = fzaVar;
            linearLayout3.addView(fzaVar, tye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new eza(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            fza[] fzaVarArr2 = this.E;
            fza fzaVar2 = new fza(context);
            fzaVarArr2[i3] = fzaVar2;
            linearLayout4.addView(fzaVar2, tye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new eza(this, b3));
        }
        this.n = new nza[4];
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
            frameLayout5.setBackground(new d0b(ol.M(24.0f), xtb.p1(0.08f, -1)));
            euVar.addView(frameLayout5, tye.d(-1, -1.0f, es7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            af0 af0Var = new af0(context);
            af0Var.setImageResource(R.drawable.large_forge);
            af0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(af0Var, tye.e(i5, i5, 17));
            if (b4 != 0) {
                af0Var.setTranslationX(ol.M(-4.0f));
                kza kzaVar = new kza(context);
                euVar.c = kzaVar;
                kzaVar.e = ol.M(37.0f);
                kzaVar.a.setStrokeWidth(ol.O(4.66f));
                frameLayout5.addView(kzaVar, tye.e(90, 90, 17));
                un unVar = new un(context, false, false, false);
                euVar.b = unVar;
                unVar.getDrawable().r(false, true);
                unVar.setTypeface(ol.o());
                unVar.setTextColor(-1);
                unVar.setTextSize(ol.M(14.0f));
                unVar.setGravity(17);
                unVar.setText("0%");
                frameLayout5.addView(unVar, tye.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            euVarArr[i4] = euVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = euVarArr[5];
        lza lzaVar = new lza(context);
        this.f = lzaVar;
        lzaVar.setVisibility(8);
        lzaVar.setAlpha(0.0f);
        addView(lzaVar, tye.d(es7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        jza jzaVar = new jza(context, this.d);
        this.h = jzaVar;
        addView(jzaVar, tye.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.F = nmVar;
        nmVar.setTextSize(1, 12.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setText(ol.F2(pf6.M0(2131749692, null), false, ol.M(1.0f), ol.M(1.0f)));
        nmVar.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        nmVar.setGravity(17);
        nmVar.setTextColor(-1);
        nmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        nmVar.setBackground(new d0b(ol.M(14.0f), xtb.p1(0.08f, -1)));
        e5f.b(nmVar, 0.02f, 1.2f);
        this.R.addView(nmVar, tye.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        nmVar.setOnClickListener(new w29(this, stbVar, (byte) 21));
        this.R.addView(this.w, tye.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, tye.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        gza gzaVar = new gza();
        this.G = gzaVar;
        linearLayout5.setBackground(gzaVar);
        gzaVar.a(xtb.p1(0.08f, -1), xtb.p1(0.08f, -1));
        e5f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, tye.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new eza(this, (byte) 4));
        un unVar2 = new un(context, false, false, false);
        this.I = unVar2;
        unVar2.setTypeface(ol.o());
        unVar2.setGravity(17);
        unVar2.setTextColor(xtb.p1(0.75f, -1));
        unVar2.setText(pf6.M0(2131749735, null));
        unVar2.setTextSize(ol.M(14.0f));
        linearLayout5.addView(unVar2, tye.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        un unVar3 = new un(context, false, false, false);
        this.J = unVar3;
        unVar3.getDrawable().r(true, false);
        unVar3.setGravity(17);
        unVar3.setTextColor(xtb.p1(0.75f, -1));
        unVar3.setText(ol.T2(pf6.a0(null, null, 2131749704, "0%")));
        unVar3.setTextSize(ol.M(12.0f));
        linearLayout5.addView(unVar3, tye.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        o79 o79Var = new o79(context);
        this.K = o79Var;
        o79Var.setAutoRepeat(true);
        o79Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(o79Var, tye.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131749712, null));
        linearLayout6.addView(textView2, tye.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, tye.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(xtb.p1(0.5f, -1));
        textView3.setTypeface(ol.o());
        textView3.setGravity(17);
        TextView l = op8.l(this.S, textView3, tye.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setGravity(17);
        l.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        l.setBackground(new d0b(ol.M(14.0f), xtb.p1(0.08f, -1)));
        TextView l2 = op8.l(this.S, l, tye.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(xtb.p1(0.5f, -1));
        dn9.q(l2, 17, null, 2131749713);
        TextView l3 = op8.l(this.S, l2, tye.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(pf6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(ol.o());
        l3.setGravity(17);
        TextView l4 = op8.l(this.T, l3, tye.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, tye.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, tye.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        nza[] nzaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            nzaVarArr = this.n;
            if (i2 >= nzaVarArr.length) {
                break;
            }
            nza nzaVar = nzaVarArr[i2];
            if (nzaVar != null) {
                ol.C2(nzaVar);
            }
            i2++;
        }
        jza jzaVar = this.h;
        View[] viewArr = jzaVar.a;
        iza izaVar = jzaVar.I;
        if (izaVar != null) {
            izaVar.e = true;
            izaVar.l = false;
            izaVar.a.I = null;
            jzaVar.I = null;
        }
        ValueAnimator valueAnimator = jzaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            jzaVar.H = null;
        }
        jzaVar.G = -1;
        jzaVar.F = 0.0f;
        jzaVar.w.clear();
        jzaVar.x.clear();
        jzaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            jzaVar.E[i3] = 0.0f;
        }
        jzaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            jzaVar.addView(viewArr[i4], tye.e(es7.s1, es7.s1, 17));
        }
        Matrix.setIdentityM(jzaVar.c, 0);
        jzaVar.e = 0.0f;
        jzaVar.d = 0.0f;
        jzaVar.f = true;
        nza nzaVar2 = new nza(getContext());
        nzaVarArr[0] = nzaVar2;
        addView(nzaVar2, tye.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        nza nzaVar3 = new nza(getContext());
        nzaVarArr[1] = nzaVar3;
        addView(nzaVar3, tye.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        nza nzaVar4 = new nza(getContext());
        nzaVarArr[2] = nzaVar4;
        addView(nzaVar4, tye.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        nza nzaVar5 = new nza(getContext());
        nzaVarArr[3] = nzaVar5;
        addView(nzaVar5, tye.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < nzaVarArr.length; i5++) {
            e5f.a(nzaVarArr[i5]);
            nzaVarArr[i5].setClickable(true);
            nzaVarArr[i5].setOnClickListener(new eza(this, (byte) 5));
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
        lza lzaVar = this.f;
        lzaVar.setVisibility(8);
        lzaVar.setAlpha(0.0f);
        String M0 = pf6.M0(2131749735, null);
        un unVar = this.I;
        unVar.setText(M0);
        unVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        xy4.c(i).j(j, new tn1(this, j, j, (byte) 2));
    }

    public final void b(fza fzaVar) {
        if (fzaVar.d != null) {
            c(fzaVar, ol.T2(pf6.G(Math.round(fzaVar.f * 100.0f), "GiftCraftBackdropChance", fzaVar.d.name)));
        } else if (fzaVar.e != null) {
            c(fzaVar, ol.T2(pf6.G(Math.round(fzaVar.f * 100.0f), "GiftCraftSymbolChance", fzaVar.e.name)));
        }
    }

    public final void c(fza fzaVar, SpannableStringBuilder spannableStringBuilder) {
        fk5 fk5Var = this.U;
        if (fk5Var != null) {
            fk5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = fzaVar.getParent() instanceof View ? (View) fzaVar.getParent() : null;
        float x = fzaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = fzaVar.getY() + (view != null ? view.getY() : 0.0f);
        fk5 fk5Var2 = new fk5(getContext(), 3);
        this.U = fk5Var2;
        fk5Var2.q(true);
        this.U.u(spannableStringBuilder);
        fk5 fk5Var3 = this.U;
        fk5Var3.h = fk5.a(fk5Var3.getText(), this.U.getTextPaint());
        fk5 fk5Var4 = this.U;
        fk5Var4.L = Layout.Alignment.ALIGN_CENTER;
        fk5Var4.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        addView(this.U, tye.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - ol.M(100.0f));
        this.U.p(0.0f, ((fzaVar.getWidth() / 2.0f) + x) - ol.M(2.0f));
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
        nza[] nzaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        fza[] fzaVarArr;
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
            kza kzaVar = (kza) euVar.c;
            float f = giftsSuccessChance / 100.0f;
            kzaVar.d = f;
            if (!z) {
                kzaVar.b.e(true, f);
            }
            kzaVar.invalidate();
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
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pf6.M0(2131749734, null));
            ol.J2(spannableStringBuilder2, this.n0, "+");
            unVar2.setText(spannableStringBuilder2);
        } else {
            unVar2.setText(ol.T2(pf6.a0(null, null, 2131749704, cc.J0(getGiftsSuccessChance()))));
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
            lva lvaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new om(this.c0, lvaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                lvaVar.setText(TextUtils.concat(ol.T2(pf6.M0(2131749700, null)), "\n", spannableString, " ", ol.T2(pf6.a0(null, null, 2131749699, this.d0, pf6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new om(this.c0, lvaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                lvaVar.setText(TextUtils.concat(ol.T2(pf6.M0(2131749698, null)), "\n", spannableString2, " ", ol.T2(pf6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = zg7.s1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            nzaVarArr = this.n;
            if (i7 >= nzaVarArr.length) {
                break;
            }
            nza nzaVar = nzaVarArr[i7];
            if (nzaVar != null) {
                TL_stars.StarGift starGift2 = nzaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) c3b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) c3b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        fza[] fzaVarArr2 = this.y;
        if (isEmpty) {
            fza fzaVar = fzaVarArr2[0];
            fzaVar.a(null);
            fzaVar.c(true, 0.0f);
            arrayList.add(fzaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                fzaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= nzaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    nza nzaVar2 = nzaVarArr[i12];
                    if (nzaVar2 != null) {
                        TL_stars.StarGift starGift3 = nzaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) c3b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    fza fzaVar2 = fzaVarArr2[i11];
                    fzaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    fzaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(fzaVar2);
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
                fzaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        fza[] fzaVarArr3 = this.E;
        if (isEmpty2) {
            fza fzaVar3 = fzaVarArr3[0];
            fzaVar3.b(null);
            fzaVar3.c(true, 0.0f);
            arrayList.add(fzaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                fzaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= nzaVarArr.length) {
                        fzaVarArr = fzaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    nza nzaVar3 = nzaVarArr[i18];
                    if (nzaVar3 != null) {
                        TL_stars.StarGift starGift4 = nzaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) c3b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                fzaVarArr = fzaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    fzaVarArr3 = fzaVarArr;
                                }
                            }
                        }
                    }
                    fzaVarArr = fzaVarArr3;
                    i18++;
                    fzaVarArr3 = fzaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    fza fzaVar4 = fzaVarArr[i16];
                    fzaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    fzaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(fzaVar4);
                    i16 = i19;
                }
                fzaVarArr3 = fzaVarArr;
            }
            fza[] fzaVarArr4 = fzaVarArr3;
            z2 = true;
            while (i16 < 4) {
                fzaVarArr4[i16].setVisibility(8);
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
            fza fzaVar5 = (fza) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (fzaVar5.getParent() != linearLayout) {
                ViewParent parent = fzaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(fzaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    fzaVar5.animate().cancel();
                    fzaVar5.clearAnimation();
                    fzaVar5.setTranslationX(0.0f);
                    fzaVar5.setTranslationY(0.0f);
                    fzaVar5.setTranslationZ(0.0f);
                    fzaVar5.setAlpha(0.0f);
                    fzaVar5.setScaleX(1.0f);
                    fzaVar5.setScaleY(1.0f);
                    fzaVar5.setRotation(0.0f);
                    fzaVar5.setRotationX(0.0f);
                    fzaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(fzaVar5, tye.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            fzaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < nzaVarArr.length; i21++) {
            nza nzaVar4 = nzaVarArr[i21];
            if (nzaVar4 != null) {
                TL_stars.StarGift starGift5 = nzaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= nzaVarArr.length) {
                                break;
                            }
                            nza nzaVar5 = nzaVarArr[i23];
                            if (nzaVar5 != null) {
                                starGift = nzaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        nza nzaVar6 = nzaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = nzaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        nzaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = nzaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        nzaVar4.n = false;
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
            nza[] nzaVarArr = this.n;
            if (i >= nzaVarArr.length) {
                return null;
            }
            nza nzaVar = nzaVarArr[i];
            if (nzaVar != null) {
                TL_stars.StarGift starGift = nzaVar.h;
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
            nza[] nzaVarArr = this.n;
            if (i >= nzaVarArr.length) {
                return i2;
            }
            nza nzaVar = nzaVarArr[i];
            if (nzaVar != null) {
                TL_stars.StarGift starGift = nzaVar.h;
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
            nza[] nzaVarArr = this.n;
            if (i >= nzaVarArr.length) {
                return i2;
            }
            nza nzaVar = nzaVarArr[i];
            if (nzaVar != null) {
                TL_stars.StarGift starGift = nzaVar.h;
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

    public void setOnAddGift(jic jicVar) {
        this.g0 = jicVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(lic licVar) {
        this.f0 = licVar;
    }
}
