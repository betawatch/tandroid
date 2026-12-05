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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c1b extends FrameLayout {
    public final s0b[] E;
    public final om F;
    public final t0b G;
    public final LinearLayout H;
    public final vn I;
    public final vn J;
    public final x89 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public k15[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public ok5 U;
    public final int[] V;
    public final int[] W;
    public final hvb a;
    public int a0;
    public final b1b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final fu[] d;
    public String d0;
    public final fu e;
    public ArrayList e0;
    public final y0b f;
    public akc f0;
    public yjc g0;
    public final w0b h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public x89 m0;
    public final a1b[] n;
    public SpannableStringBuilder n0;
    public final ywa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final s0b[] y;

    public c1b(Context context, hvb hvbVar) {
        super(context);
        fu[] fuVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{lvb.p1(0.08f, -1), lvb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = hvbVar;
        b1b b1bVar = new b1b();
        this.b = b1bVar;
        Drawable e = a10.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        b1bVar.g = e;
        setBackground(b1bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, j0f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new q1b(pl.M(24.0f), lvb.p1(0.08f, -1)));
        frameLayout.addView(imageView, j0f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new r0b(this, (byte) 0));
        x6f.a(imageView);
        ImageView k = tg4.k(context, R.drawable.msg_close);
        k.setBackground(new q1b(pl.M(24.0f), lvb.p1(0.08f, -1)));
        frameLayout.addView(k, j0f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new r0b(this, b));
        x6f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ag6.M0(2131749696, null));
        addView(textView, j0f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, j0f.e(-1, -1, rt7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, j0f.e(-1, -1, rt7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, j0f.e(-1, -1, rt7.D1));
        ywa ywaVar = new ywa(context);
        this.r = ywaVar;
        ywaVar.setGravity(17);
        ywaVar.setTextSize(1, 13.0f);
        ywaVar.setTextColor(-1);
        frameLayout2.addView(ywaVar, j0f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new s0b[4];
        this.E = new s0b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            s0b[] s0bVarArr = this.y;
            s0b s0bVar = new s0b(context);
            s0bVarArr[i2] = s0bVar;
            linearLayout3.addView(s0bVar, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new r0b(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            s0b[] s0bVarArr2 = this.E;
            s0b s0bVar2 = new s0b(context);
            s0bVarArr2[i3] = s0bVar2;
            linearLayout4.addView(s0bVar2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new r0b(this, b3));
        }
        this.n = new a1b[4];
        this.d = new fu[6];
        int i4 = 0;
        while (true) {
            fuVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            fu fuVar = new fu(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new q1b(pl.M(24.0f), lvb.p1(0.08f, -1)));
            fuVar.addView(frameLayout5, j0f.d(-1, -1.0f, rt7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            bf0 bf0Var = new bf0(context);
            bf0Var.setImageResource(R.drawable.large_forge);
            bf0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(bf0Var, j0f.e(i5, i5, 17));
            if (b4 != 0) {
                bf0Var.setTranslationX(pl.M(-4.0f));
                x0b x0bVar = new x0b(context);
                fuVar.c = x0bVar;
                x0bVar.e = pl.M(37.0f);
                x0bVar.a.setStrokeWidth(pl.O(4.66f));
                frameLayout5.addView(x0bVar, j0f.e(90, 90, 17));
                vn vnVar = new vn(context, false, false, false);
                fuVar.b = vnVar;
                vnVar.getDrawable().r(false, true);
                vnVar.setTypeface(pl.o());
                vnVar.setTextColor(-1);
                vnVar.setTextSize(pl.M(14.0f));
                vnVar.setGravity(17);
                vnVar.setText("0%");
                frameLayout5.addView(vnVar, j0f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            fuVarArr[i4] = fuVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = fuVarArr[5];
        y0b y0bVar = new y0b(context);
        this.f = y0bVar;
        y0bVar.setVisibility(8);
        y0bVar.setAlpha(0.0f);
        addView(y0bVar, j0f.d(rt7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        w0b w0bVar = new w0b(context, this.d);
        this.h = w0bVar;
        addView(w0bVar, j0f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        om omVar = new om(context);
        this.F = omVar;
        omVar.setTextSize(1, 12.0f);
        omVar.setTypeface(pl.o());
        omVar.setText(pl.G2(ag6.M0(2131749692, null), false, pl.M(1.0f), pl.M(1.0f)));
        omVar.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        omVar.setGravity(17);
        omVar.setTextColor(-1);
        omVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        omVar.setBackground(new q1b(pl.M(14.0f), lvb.p1(0.08f, -1)));
        x6f.b(omVar, 0.02f, 1.2f);
        this.R.addView(omVar, j0f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        omVar.setOnClickListener(new o39(this, hvbVar, (byte) 22));
        this.R.addView(this.w, j0f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, j0f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        t0b t0bVar = new t0b();
        this.G = t0bVar;
        linearLayout5.setBackground(t0bVar);
        t0bVar.a(lvb.p1(0.08f, -1), lvb.p1(0.08f, -1));
        x6f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, j0f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new r0b(this, (byte) 4));
        vn vnVar2 = new vn(context, false, false, false);
        this.I = vnVar2;
        vnVar2.setTypeface(pl.o());
        vnVar2.setGravity(17);
        vnVar2.setTextColor(lvb.p1(0.75f, -1));
        vnVar2.setText(ag6.M0(2131749735, null));
        vnVar2.setTextSize(pl.M(14.0f));
        linearLayout5.addView(vnVar2, j0f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        vn vnVar3 = new vn(context, false, false, false);
        this.J = vnVar3;
        vnVar3.getDrawable().r(true, false);
        vnVar3.setGravity(17);
        vnVar3.setTextColor(lvb.p1(0.75f, -1));
        vnVar3.setText(pl.U2(ag6.a0(null, null, 2131749704, "0%")));
        vnVar3.setTextSize(pl.M(12.0f));
        linearLayout5.addView(vnVar3, j0f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        x89 x89Var = new x89(context);
        this.K = x89Var;
        x89Var.setAutoRepeat(true);
        x89Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(x89Var, j0f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setGravity(17);
        textView2.setText(ag6.M0(2131749712, null));
        linearLayout6.addView(textView2, j0f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, j0f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(lvb.p1(0.5f, -1));
        textView3.setTypeface(pl.o());
        textView3.setGravity(17);
        TextView l = xq8.l(this.S, textView3, j0f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(pl.o());
        l.setGravity(17);
        l.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        l.setBackground(new q1b(pl.M(14.0f), lvb.p1(0.08f, -1)));
        TextView l2 = xq8.l(this.S, l, j0f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(lvb.p1(0.5f, -1));
        io9.p(l2, 17, null, 2131749713);
        TextView l3 = xq8.l(this.S, l2, j0f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ag6.M0(2131749726, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(pl.o());
        l3.setGravity(17);
        TextView l4 = xq8.l(this.T, l3, j0f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, j0f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, j0f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        a1b[] a1bVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            a1bVarArr = this.n;
            if (i2 >= a1bVarArr.length) {
                break;
            }
            a1b a1bVar = a1bVarArr[i2];
            if (a1bVar != null) {
                pl.D2(a1bVar);
            }
            i2++;
        }
        w0b w0bVar = this.h;
        View[] viewArr = w0bVar.a;
        v0b v0bVar = w0bVar.I;
        if (v0bVar != null) {
            v0bVar.e = true;
            v0bVar.l = false;
            v0bVar.a.I = null;
            w0bVar.I = null;
        }
        ValueAnimator valueAnimator = w0bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            w0bVar.H = null;
        }
        w0bVar.G = -1;
        w0bVar.F = 0.0f;
        w0bVar.w.clear();
        w0bVar.x.clear();
        w0bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            w0bVar.E[i3] = 0.0f;
        }
        w0bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            w0bVar.addView(viewArr[i4], j0f.e(rt7.s1, rt7.s1, 17));
        }
        Matrix.setIdentityM(w0bVar.c, 0);
        w0bVar.e = 0.0f;
        w0bVar.d = 0.0f;
        w0bVar.f = true;
        a1b a1bVar2 = new a1b(getContext());
        a1bVarArr[0] = a1bVar2;
        addView(a1bVar2, j0f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        a1b a1bVar3 = new a1b(getContext());
        a1bVarArr[1] = a1bVar3;
        addView(a1bVar3, j0f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        a1b a1bVar4 = new a1b(getContext());
        a1bVarArr[2] = a1bVar4;
        addView(a1bVar4, j0f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        a1b a1bVar5 = new a1b(getContext());
        a1bVarArr[3] = a1bVar5;
        addView(a1bVar5, j0f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < a1bVarArr.length; i5++) {
            x6f.a(a1bVarArr[i5]);
            a1bVarArr[i5].setClickable(true);
            a1bVarArr[i5].setOnClickListener(new r0b(this, (byte) 5));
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
        y0b y0bVar = this.f;
        y0bVar.setVisibility(8);
        y0bVar.setAlpha(0.0f);
        String M0 = ag6.M0(2131749735, null);
        vn vnVar = this.I;
        vnVar.setText(M0);
        vnVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        gz4.c(i).j(j, new go1(this, j, j, (byte) 2));
    }

    public final void b(s0b s0bVar) {
        if (s0bVar.d != null) {
            c(s0bVar, pl.U2(ag6.G(Math.round(s0bVar.f * 100.0f), "GiftCraftBackdropChance", s0bVar.d.name)));
        } else if (s0bVar.e != null) {
            c(s0bVar, pl.U2(ag6.G(Math.round(s0bVar.f * 100.0f), "GiftCraftSymbolChance", s0bVar.e.name)));
        }
    }

    public final void c(s0b s0bVar, SpannableStringBuilder spannableStringBuilder) {
        ok5 ok5Var = this.U;
        if (ok5Var != null) {
            ok5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = s0bVar.getParent() instanceof View ? (View) s0bVar.getParent() : null;
        float x = s0bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = s0bVar.getY() + (view != null ? view.getY() : 0.0f);
        ok5 ok5Var2 = new ok5(getContext(), 3);
        this.U = ok5Var2;
        ok5Var2.q(true);
        this.U.u(spannableStringBuilder);
        ok5 ok5Var3 = this.U;
        ok5Var3.h = ok5.a(ok5Var3.getText(), this.U.getTextPaint());
        ok5 ok5Var4 = this.U;
        ok5Var4.L = Layout.Alignment.ALIGN_CENTER;
        ok5Var4.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        addView(this.U, j0f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - pl.M(100.0f));
        this.U.p(0.0f, ((s0bVar.getWidth() / 2.0f) + x) - pl.M(2.0f));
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
        a1b[] a1bVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        s0b[] s0bVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        fu fuVar = this.e;
        vn vnVar = (vn) fuVar.b;
        boolean z4 = true;
        if (vnVar != null) {
            vnVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            x0b x0bVar = (x0b) fuVar.c;
            float f = giftsSuccessChance / 100.0f;
            x0bVar.d = f;
            if (!z) {
                x0bVar.b.e(true, f);
            }
            x0bVar.invalidate();
        }
        vn vnVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                no2 no2Var = new no2(R.drawable.filled_add_album, 0);
                no2Var.I = 0.65f;
                no2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131749734, null));
            pl.K2(spannableStringBuilder2, this.n0, "+");
            vnVar2.setText(spannableStringBuilder2);
        } else {
            vnVar2.setText(pl.U2(ag6.a0(null, null, 2131749704, cc.J0(getGiftsSuccessChance()))));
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
            ywa ywaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new pm(this.c0, ywaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                ywaVar.setText(TextUtils.concat(pl.U2(ag6.M0(2131749700, null)), "\n", spannableString, " ", pl.U2(ag6.a0(null, null, 2131749699, this.d0, ag6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new pm(this.c0, ywaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                ywaVar.setText(TextUtils.concat(pl.U2(ag6.M0(2131749698, null)), "\n", spannableString2, " ", pl.U2(ag6.a0(null, null, 2131749697, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = kh7.s1(this.a0).Y3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            a1bVarArr = this.n;
            if (i7 >= a1bVarArr.length) {
                break;
            }
            a1b a1bVar = a1bVarArr[i7];
            if (a1bVar != null) {
                TL_stars.StarGift starGift2 = a1bVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) o4b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) o4b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        s0b[] s0bVarArr2 = this.y;
        if (isEmpty) {
            s0b s0bVar = s0bVarArr2[0];
            s0bVar.a(null);
            s0bVar.c(true, 0.0f);
            arrayList.add(s0bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                s0bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= a1bVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    a1b a1bVar2 = a1bVarArr[i12];
                    if (a1bVar2 != null) {
                        TL_stars.StarGift starGift3 = a1bVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o4b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    s0b s0bVar2 = s0bVarArr2[i11];
                    s0bVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    s0bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(s0bVar2);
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
                s0bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        s0b[] s0bVarArr3 = this.E;
        if (isEmpty2) {
            s0b s0bVar3 = s0bVarArr3[0];
            s0bVar3.b(null);
            s0bVar3.c(true, 0.0f);
            arrayList.add(s0bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                s0bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= a1bVarArr.length) {
                        s0bVarArr = s0bVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    a1b a1bVar3 = a1bVarArr[i18];
                    if (a1bVar3 != null) {
                        TL_stars.StarGift starGift4 = a1bVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) o4b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                s0bVarArr = s0bVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    s0bVarArr3 = s0bVarArr;
                                }
                            }
                        }
                    }
                    s0bVarArr = s0bVarArr3;
                    i18++;
                    s0bVarArr3 = s0bVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    s0b s0bVar4 = s0bVarArr[i16];
                    s0bVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    s0bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(s0bVar4);
                    i16 = i19;
                }
                s0bVarArr3 = s0bVarArr;
            }
            s0b[] s0bVarArr4 = s0bVarArr3;
            z2 = true;
            while (i16 < 4) {
                s0bVarArr4[i16].setVisibility(8);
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
            s0b s0bVar5 = (s0b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (s0bVar5.getParent() != linearLayout) {
                ViewParent parent = s0bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(s0bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    s0bVar5.animate().cancel();
                    s0bVar5.clearAnimation();
                    s0bVar5.setTranslationX(0.0f);
                    s0bVar5.setTranslationY(0.0f);
                    s0bVar5.setTranslationZ(0.0f);
                    s0bVar5.setAlpha(0.0f);
                    s0bVar5.setScaleX(1.0f);
                    s0bVar5.setScaleY(1.0f);
                    s0bVar5.setRotation(0.0f);
                    s0bVar5.setRotationX(0.0f);
                    s0bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(s0bVar5, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            s0bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < a1bVarArr.length; i21++) {
            a1b a1bVar4 = a1bVarArr[i21];
            if (a1bVar4 != null) {
                TL_stars.StarGift starGift5 = a1bVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= a1bVarArr.length) {
                                break;
                            }
                            a1b a1bVar5 = a1bVarArr[i23];
                            if (a1bVar5 != null) {
                                starGift = a1bVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        a1b a1bVar6 = a1bVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = a1bVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        a1bVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = a1bVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        a1bVar4.n = false;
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
            a1b[] a1bVarArr = this.n;
            if (i >= a1bVarArr.length) {
                return null;
            }
            a1b a1bVar = a1bVarArr[i];
            if (a1bVar != null) {
                TL_stars.StarGift starGift = a1bVar.h;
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
            a1b[] a1bVarArr = this.n;
            if (i >= a1bVarArr.length) {
                return i2;
            }
            a1b a1bVar = a1bVarArr[i];
            if (a1bVar != null) {
                TL_stars.StarGift starGift = a1bVar.h;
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
            a1b[] a1bVarArr = this.n;
            if (i >= a1bVarArr.length) {
                return i2;
            }
            a1b a1bVar = a1bVarArr[i];
            if (a1bVar != null) {
                TL_stars.StarGift starGift = a1bVar.h;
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

    public void setOnAddGift(yjc yjcVar) {
        this.g0 = yjcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(akc akcVar) {
        this.f0 = akcVar;
    }
}
