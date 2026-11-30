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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jwa extends FrameLayout {
    public final zva[] E;
    public final fm F;
    public final awa G;
    public final LinearLayout H;
    public final hn I;
    public final hn J;
    public final m49 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public py4[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public jh5 U;
    public final int[] V;
    public final int[] W;
    public final kqb a;
    public int a0;
    public final iwa b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final st[] d;
    public String d0;
    public final st e;
    public ArrayList e0;
    public final fwa f;
    public bfc f0;
    public zec g0;
    public final dwa h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public m49 m0;
    public final hwa[] n;
    public SpannableStringBuilder n0;
    public final fsa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final zva[] y;

    public jwa(Context context, kqb kqbVar) {
        super(context);
        st[] stVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{pqb.p1(0.08f, -1), pqb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = kqbVar;
        iwa iwaVar = new iwa();
        this.b = iwaVar;
        Drawable e = b00.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        iwaVar.g = e;
        setBackground(iwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, que.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
        frameLayout.addView(imageView, que.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new yva(this, (byte) 0));
        g1f.a(imageView);
        ImageView k = me4.k(context, R.drawable.msg_close);
        k.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
        frameLayout.addView(k, que.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new yva(this, b));
        g1f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(sc6.M0(2131749696, null));
        addView(textView, que.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, que.e(-1, -1, ep7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, que.e(-1, -1, ep7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, que.e(-1, -1, ep7.D1));
        fsa fsaVar = new fsa(context);
        this.r = fsaVar;
        fsaVar.setGravity(17);
        fsaVar.setTextSize(1, 13.0f);
        fsaVar.setTextColor(-1);
        frameLayout2.addView(fsaVar, que.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new zva[4];
        this.E = new zva[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            zva[] zvaVarArr = this.y;
            zva zvaVar = new zva(context);
            zvaVarArr[i2] = zvaVar;
            linearLayout3.addView(zvaVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new yva(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            zva[] zvaVarArr2 = this.E;
            zva zvaVar2 = new zva(context);
            zvaVarArr2[i3] = zvaVar2;
            linearLayout4.addView(zvaVar2, que.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new yva(this, b3));
        }
        this.n = new hwa[4];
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
            frameLayout5.setBackground(new xwa(gl.M(24.0f), pqb.p1(0.08f, -1)));
            stVar.addView(frameLayout5, que.d(-1, -1.0f, ep7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            de0 de0Var = new de0(context);
            de0Var.setImageResource(R.drawable.large_forge);
            de0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(de0Var, que.e(i5, i5, 17));
            if (b4 != 0) {
                de0Var.setTranslationX(gl.M(-4.0f));
                ewa ewaVar = new ewa(context);
                stVar.c = ewaVar;
                ewaVar.e = gl.M(37.0f);
                ewaVar.a.setStrokeWidth(gl.O(4.66f));
                frameLayout5.addView(ewaVar, que.e(90, 90, 17));
                hn hnVar = new hn(context, false, false, false);
                stVar.b = hnVar;
                hnVar.getDrawable().r(false, true);
                hnVar.setTypeface(gl.o());
                hnVar.setTextColor(-1);
                hnVar.setTextSize(gl.M(14.0f));
                hnVar.setGravity(17);
                hnVar.setText("0%");
                frameLayout5.addView(hnVar, que.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            stVarArr[i4] = stVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = stVarArr[5];
        fwa fwaVar = new fwa(context);
        this.f = fwaVar;
        fwaVar.setVisibility(8);
        fwaVar.setAlpha(0.0f);
        addView(fwaVar, que.d(ep7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        dwa dwaVar = new dwa(context, this.d);
        this.h = dwaVar;
        addView(dwaVar, que.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.F = fmVar;
        fmVar.setTextSize(1, 12.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setText(gl.F2(sc6.M0(2131749692, null), false, gl.M(1.0f), gl.M(1.0f)));
        fmVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        fmVar.setGravity(17);
        fmVar.setTextColor(-1);
        fmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        fmVar.setBackground(new xwa(gl.M(14.0f), pqb.p1(0.08f, -1)));
        g1f.b(fmVar, 0.02f, 1.2f);
        this.R.addView(fmVar, que.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        fmVar.setOnClickListener(new sz8(this, kqbVar, (byte) 20));
        this.R.addView(this.w, que.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, que.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        awa awaVar = new awa();
        this.G = awaVar;
        linearLayout5.setBackground(awaVar);
        awaVar.a(pqb.p1(0.08f, -1), pqb.p1(0.08f, -1));
        g1f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, que.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new yva(this, (byte) 4));
        hn hnVar2 = new hn(context, false, false, false);
        this.I = hnVar2;
        hnVar2.setTypeface(gl.o());
        hnVar2.setGravity(17);
        hnVar2.setTextColor(pqb.p1(0.75f, -1));
        hnVar2.setText(sc6.M0(2131749735, null));
        hnVar2.setTextSize(gl.M(14.0f));
        linearLayout5.addView(hnVar2, que.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        hn hnVar3 = new hn(context, false, false, false);
        this.J = hnVar3;
        hnVar3.getDrawable().r(true, false);
        hnVar3.setGravity(17);
        hnVar3.setTextColor(pqb.p1(0.75f, -1));
        hnVar3.setText(gl.T2(sc6.a0(null, null, 2131749704, "0%")));
        hnVar3.setTextSize(gl.M(12.0f));
        linearLayout5.addView(hnVar3, que.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        m49 m49Var = new m49(context);
        this.K = m49Var;
        m49Var.setAutoRepeat(true);
        m49Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(m49Var, que.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131749712, null));
        linearLayout6.addView(textView2, que.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, que.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(pqb.p1(0.5f, -1));
        textView3.setTypeface(gl.o());
        textView3.setGravity(17);
        TextView l = km8.l(this.S, textView3, que.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setGravity(17);
        l.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        l.setBackground(new xwa(gl.M(14.0f), pqb.p1(0.08f, -1)));
        TextView l2 = km8.l(this.S, l, que.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(pqb.p1(0.5f, -1));
        ck9.q(l2, 17, null, 2131749713);
        TextView l3 = km8.l(this.S, l2, que.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(sc6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(gl.o());
        l3.setGravity(17);
        TextView l4 = km8.l(this.T, l3, que.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, que.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, que.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        hwa[] hwaVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            hwaVarArr = this.n;
            if (i2 >= hwaVarArr.length) {
                break;
            }
            hwa hwaVar = hwaVarArr[i2];
            if (hwaVar != null) {
                gl.C2(hwaVar);
            }
            i2++;
        }
        dwa dwaVar = this.h;
        View[] viewArr = dwaVar.a;
        cwa cwaVar = dwaVar.I;
        if (cwaVar != null) {
            cwaVar.e = true;
            cwaVar.l = false;
            cwaVar.a.I = null;
            dwaVar.I = null;
        }
        ValueAnimator valueAnimator = dwaVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            dwaVar.H = null;
        }
        dwaVar.G = -1;
        dwaVar.F = 0.0f;
        dwaVar.w.clear();
        dwaVar.x.clear();
        dwaVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            dwaVar.E[i3] = 0.0f;
        }
        dwaVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            dwaVar.addView(viewArr[i4], que.e(ep7.s1, ep7.s1, 17));
        }
        Matrix.setIdentityM(dwaVar.c, 0);
        dwaVar.e = 0.0f;
        dwaVar.d = 0.0f;
        dwaVar.f = true;
        hwa hwaVar2 = new hwa(getContext());
        hwaVarArr[0] = hwaVar2;
        addView(hwaVar2, que.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        hwa hwaVar3 = new hwa(getContext());
        hwaVarArr[1] = hwaVar3;
        addView(hwaVar3, que.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        hwa hwaVar4 = new hwa(getContext());
        hwaVarArr[2] = hwaVar4;
        addView(hwaVar4, que.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        hwa hwaVar5 = new hwa(getContext());
        hwaVarArr[3] = hwaVar5;
        addView(hwaVar5, que.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < hwaVarArr.length; i5++) {
            g1f.a(hwaVarArr[i5]);
            hwaVarArr[i5].setClickable(true);
            hwaVarArr[i5].setOnClickListener(new yva(this, (byte) 5));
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
        fwa fwaVar = this.f;
        fwaVar.setVisibility(8);
        fwaVar.setAlpha(0.0f);
        String M0 = sc6.M0(2131749735, null);
        hn hnVar = this.I;
        hnVar.setText(M0);
        hnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        lw4.c(i).j(j, new um1(this, j, j, (byte) 2));
    }

    public final void b(zva zvaVar) {
        if (zvaVar.d != null) {
            c(zvaVar, gl.T2(sc6.G(Math.round(zvaVar.f * 100.0f), "GiftCraftBackdropChance", zvaVar.d.name)));
        } else if (zvaVar.e != null) {
            c(zvaVar, gl.T2(sc6.G(Math.round(zvaVar.f * 100.0f), "GiftCraftSymbolChance", zvaVar.e.name)));
        }
    }

    public final void c(zva zvaVar, SpannableStringBuilder spannableStringBuilder) {
        jh5 jh5Var = this.U;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = zvaVar.getParent() instanceof View ? (View) zvaVar.getParent() : null;
        float x = zvaVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = zvaVar.getY() + (view != null ? view.getY() : 0.0f);
        jh5 jh5Var2 = new jh5(getContext(), 3);
        this.U = jh5Var2;
        jh5Var2.q(true);
        this.U.u(spannableStringBuilder);
        jh5 jh5Var3 = this.U;
        jh5Var3.h = jh5.a(jh5Var3.getText(), this.U.getTextPaint());
        jh5 jh5Var4 = this.U;
        jh5Var4.L = Layout.Alignment.ALIGN_CENTER;
        jh5Var4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        addView(this.U, que.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - gl.M(100.0f));
        this.U.p(0.0f, ((zvaVar.getWidth() / 2.0f) + x) - gl.M(2.0f));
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
        hwa[] hwaVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        zva[] zvaVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        st stVar = this.e;
        hn hnVar = (hn) stVar.b;
        boolean z4 = true;
        if (hnVar != null) {
            hnVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            ewa ewaVar = (ewa) stVar.c;
            float f = giftsSuccessChance / 100.0f;
            ewaVar.d = f;
            if (!z) {
                ewaVar.b.e(true, f);
            }
            ewaVar.invalidate();
        }
        hn hnVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                fn2 fn2Var = new fn2(R.drawable.filled_add_album, 0);
                fn2Var.I = 0.65f;
                fn2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131749734, null));
            gl.J2(spannableStringBuilder2, this.n0, "+");
            hnVar2.setText(spannableStringBuilder2);
        } else {
            hnVar2.setText(gl.T2(sc6.a0(null, null, 2131749704, bc.I0(getGiftsSuccessChance()))));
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
            fsa fsaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new gm(this.c0, fsaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                fsaVar.setText(TextUtils.concat(gl.T2(sc6.M0(2131749700, null)), "\n", spannableString, " ", gl.T2(sc6.a0(null, null, 2131749699, this.d0, sc6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new gm(this.c0, fsaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                fsaVar.setText(TextUtils.concat(gl.T2(sc6.M0(2131749698, null)), "\n", spannableString2, " ", gl.T2(sc6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = ce7.s1(this.a0).W3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            hwaVarArr = this.n;
            if (i7 >= hwaVarArr.length) {
                break;
            }
            hwa hwaVar = hwaVarArr[i7];
            if (hwaVar != null) {
                TL_stars.StarGift starGift2 = hwaVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) wza.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) wza.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        zva[] zvaVarArr2 = this.y;
        if (isEmpty) {
            zva zvaVar = zvaVarArr2[0];
            zvaVar.a(null);
            zvaVar.c(true, 0.0f);
            arrayList.add(zvaVar);
            for (int i9 = 1; i9 < 4; i9++) {
                zvaVarArr2[i9].setVisibility(8);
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
                    if (i12 >= hwaVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    hwa hwaVar2 = hwaVarArr[i12];
                    if (hwaVar2 != null) {
                        TL_stars.StarGift starGift3 = hwaVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    zva zvaVar2 = zvaVarArr2[i11];
                    zvaVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    zvaVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(zvaVar2);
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
                zvaVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        zva[] zvaVarArr3 = this.E;
        if (isEmpty2) {
            zva zvaVar3 = zvaVarArr3[0];
            zvaVar3.b(null);
            zvaVar3.c(true, 0.0f);
            arrayList.add(zvaVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                zvaVarArr3[i15].setVisibility(8);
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
                    if (i18 >= hwaVarArr.length) {
                        zvaVarArr = zvaVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    hwa hwaVar3 = hwaVarArr[i18];
                    if (hwaVar3 != null) {
                        TL_stars.StarGift starGift4 = hwaVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) wza.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                zvaVarArr = zvaVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    zvaVarArr3 = zvaVarArr;
                                }
                            }
                        }
                    }
                    zvaVarArr = zvaVarArr3;
                    i18++;
                    zvaVarArr3 = zvaVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    zva zvaVar4 = zvaVarArr[i16];
                    zvaVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    zvaVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(zvaVar4);
                    i16 = i19;
                }
                zvaVarArr3 = zvaVarArr;
            }
            zva[] zvaVarArr4 = zvaVarArr3;
            z2 = true;
            while (i16 < 4) {
                zvaVarArr4[i16].setVisibility(8);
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
            zva zvaVar5 = (zva) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (zvaVar5.getParent() != linearLayout) {
                ViewParent parent = zvaVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(zvaVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    zvaVar5.animate().cancel();
                    zvaVar5.clearAnimation();
                    zvaVar5.setTranslationX(0.0f);
                    zvaVar5.setTranslationY(0.0f);
                    zvaVar5.setTranslationZ(0.0f);
                    zvaVar5.setAlpha(0.0f);
                    zvaVar5.setScaleX(1.0f);
                    zvaVar5.setScaleY(1.0f);
                    zvaVar5.setRotation(0.0f);
                    zvaVar5.setRotationX(0.0f);
                    zvaVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(zvaVar5, que.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            zvaVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < hwaVarArr.length; i21++) {
            hwa hwaVar4 = hwaVarArr[i21];
            if (hwaVar4 != null) {
                TL_stars.StarGift starGift5 = hwaVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= hwaVarArr.length) {
                                break;
                            }
                            hwa hwaVar5 = hwaVarArr[i23];
                            if (hwaVar5 != null) {
                                starGift = hwaVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        hwa hwaVar6 = hwaVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = hwaVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        hwaVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = hwaVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        hwaVar4.n = false;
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
            hwa[] hwaVarArr = this.n;
            if (i >= hwaVarArr.length) {
                return null;
            }
            hwa hwaVar = hwaVarArr[i];
            if (hwaVar != null) {
                TL_stars.StarGift starGift = hwaVar.h;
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
            hwa[] hwaVarArr = this.n;
            if (i >= hwaVarArr.length) {
                return i2;
            }
            hwa hwaVar = hwaVarArr[i];
            if (hwaVar != null) {
                TL_stars.StarGift starGift = hwaVar.h;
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
            hwa[] hwaVarArr = this.n;
            if (i >= hwaVarArr.length) {
                return i2;
            }
            hwa hwaVar = hwaVarArr[i];
            if (hwaVar != null) {
                TL_stars.StarGift starGift = hwaVar.h;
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

    public void setOnAddGift(zec zecVar) {
        this.g0 = zecVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(bfc bfcVar) {
        this.f0 = bfcVar;
    }
}
