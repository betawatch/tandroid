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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g2b extends FrameLayout {
    public final w1b[] E;
    public final an F;
    public final x1b G;
    public final LinearLayout H;
    public final io I;
    public final io J;
    public final la9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public u25[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public yl5 U;
    public final int[] V;
    public final int[] W;
    public final iwb a;
    public int a0;
    public final f2b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final pu[] d;
    public String d0;
    public final pu e;
    public ArrayList e0;
    public final c2b f;
    public blc f0;
    public zkc g0;
    public final a2b h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public la9 m0;
    public final e2b[] n;
    public SpannableStringBuilder n0;
    public final dya r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final w1b[] y;

    public g2b(Context context, iwb iwbVar) {
        super(context);
        pu[] puVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{nwb.r1(0.08f, -1), nwb.r1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = iwbVar;
        f2b f2bVar = new f2b();
        this.b = f2bVar;
        Drawable e = k10.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        f2bVar.g = e;
        setBackground(f2bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, k1f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new v1b(this, (byte) 0));
        w7f.a(imageView);
        ImageView k = bh4.k(context, R.drawable.msg_close);
        k.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
        frameLayout.addView(k, k1f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new v1b(this, b));
        w7f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131749698, null));
        addView(textView, k1f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, k1f.e(-1, -1, dv7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, k1f.e(-1, -1, dv7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, k1f.e(-1, -1, dv7.D1));
        dya dyaVar = new dya(context);
        this.r = dyaVar;
        dyaVar.setGravity(17);
        dyaVar.setTextSize(1, 13.0f);
        dyaVar.setTextColor(-1);
        frameLayout2.addView(dyaVar, k1f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        t63 t63Var = t63.h;
        layoutTransition.setInterpolator(2, t63Var);
        layoutTransition.setInterpolator(3, t63Var);
        layoutTransition.setInterpolator(0, t63Var);
        layoutTransition.setInterpolator(1, t63Var);
        layoutTransition.setInterpolator(4, t63Var);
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
        layoutTransition2.setInterpolator(2, t63Var);
        layoutTransition2.setInterpolator(3, t63Var);
        layoutTransition2.setInterpolator(0, t63Var);
        layoutTransition2.setInterpolator(1, t63Var);
        layoutTransition2.setInterpolator(4, t63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new w1b[4];
        this.E = new w1b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            w1b[] w1bVarArr = this.y;
            w1b w1bVar = new w1b(context);
            w1bVarArr[i2] = w1bVar;
            linearLayout3.addView(w1bVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new v1b(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            w1b[] w1bVarArr2 = this.E;
            w1b w1bVar2 = new w1b(context);
            w1bVarArr2[i3] = w1bVar2;
            linearLayout4.addView(w1bVar2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new v1b(this, b3));
        }
        this.n = new e2b[4];
        this.d = new pu[6];
        int i4 = 0;
        while (true) {
            puVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            pu puVar = new pu(context, (byte) 28);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new u2b(bm.M(24.0f), nwb.r1(0.08f, -1)));
            puVar.addView(frameLayout5, k1f.d(-1, -1.0f, dv7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            lf0 lf0Var = new lf0(context);
            lf0Var.setImageResource(R.drawable.large_forge);
            lf0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(lf0Var, k1f.e(i5, i5, 17));
            if (b4 != 0) {
                lf0Var.setTranslationX(bm.M(-4.0f));
                b2b b2bVar = new b2b(context);
                puVar.c = b2bVar;
                b2bVar.e = bm.M(37.0f);
                b2bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(b2bVar, k1f.e(90, 90, 17));
                io ioVar = new io(context, false, false, false);
                puVar.b = ioVar;
                ioVar.getDrawable().r(false, true);
                ioVar.setTypeface(bm.o());
                ioVar.setTextColor(-1);
                ioVar.setTextSize(bm.M(14.0f));
                ioVar.setGravity(17);
                ioVar.setText("0%");
                frameLayout5.addView(ioVar, k1f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            puVarArr[i4] = puVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = puVarArr[5];
        c2b c2bVar = new c2b(context);
        this.f = c2bVar;
        c2bVar.setVisibility(8);
        c2bVar.setAlpha(0.0f);
        addView(c2bVar, k1f.d(dv7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        a2b a2bVar = new a2b(context, this.d);
        this.h = a2bVar;
        addView(a2bVar, k1f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(kh6.M0(2131749694, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        anVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        anVar.setBackground(new u2b(bm.M(14.0f), nwb.r1(0.08f, -1)));
        w7f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, k1f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new px8(this, iwbVar, (byte) 24));
        this.R.addView(this.w, k1f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, k1f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        x1b x1bVar = new x1b();
        this.G = x1bVar;
        linearLayout5.setBackground(x1bVar);
        x1bVar.a(nwb.r1(0.08f, -1), nwb.r1(0.08f, -1));
        w7f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, k1f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new v1b(this, (byte) 4));
        io ioVar2 = new io(context, false, false, false);
        this.I = ioVar2;
        ioVar2.setTypeface(bm.o());
        ioVar2.setGravity(17);
        ioVar2.setTextColor(nwb.r1(0.75f, -1));
        ioVar2.setText(kh6.M0(2131749737, null));
        ioVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(ioVar2, k1f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        io ioVar3 = new io(context, false, false, false);
        this.J = ioVar3;
        ioVar3.getDrawable().r(true, false);
        ioVar3.setGravity(17);
        ioVar3.setTextColor(nwb.r1(0.75f, -1));
        ioVar3.setText(bm.V2(kh6.a0(null, null, 2131749706, "0%")));
        ioVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(ioVar3, k1f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        la9 la9Var = new la9(context);
        this.K = la9Var;
        la9Var.setAutoRepeat(true);
        la9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(la9Var, k1f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131749714, null));
        linearLayout6.addView(textView2, k1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, k1f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(nwb.r1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = js8.l(this.S, textView3, k1f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new u2b(bm.M(14.0f), nwb.r1(0.08f, -1)));
        TextView l2 = js8.l(this.S, l, k1f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(nwb.r1(0.5f, -1));
        op9.q(l2, 17, null, 2131749715);
        TextView l3 = js8.l(this.S, l2, k1f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(kh6.M0(2131749728, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = js8.l(this.T, l3, k1f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, k1f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, k1f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        e2b[] e2bVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            e2bVarArr = this.n;
            if (i2 >= e2bVarArr.length) {
                break;
            }
            e2b e2bVar = e2bVarArr[i2];
            if (e2bVar != null) {
                bm.E2(e2bVar);
            }
            i2++;
        }
        a2b a2bVar = this.h;
        View[] viewArr = a2bVar.a;
        z1b z1bVar = a2bVar.I;
        if (z1bVar != null) {
            z1bVar.e = true;
            z1bVar.l = false;
            z1bVar.a.I = null;
            a2bVar.I = null;
        }
        ValueAnimator valueAnimator = a2bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            a2bVar.H = null;
        }
        a2bVar.G = -1;
        a2bVar.F = 0.0f;
        a2bVar.w.clear();
        a2bVar.x.clear();
        a2bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            a2bVar.E[i3] = 0.0f;
        }
        a2bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            a2bVar.addView(viewArr[i4], k1f.e(dv7.s1, dv7.s1, 17));
        }
        Matrix.setIdentityM(a2bVar.c, 0);
        a2bVar.e = 0.0f;
        a2bVar.d = 0.0f;
        a2bVar.f = true;
        e2b e2bVar2 = new e2b(getContext());
        e2bVarArr[0] = e2bVar2;
        addView(e2bVar2, k1f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        e2b e2bVar3 = new e2b(getContext());
        e2bVarArr[1] = e2bVar3;
        addView(e2bVar3, k1f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        e2b e2bVar4 = new e2b(getContext());
        e2bVarArr[2] = e2bVar4;
        addView(e2bVar4, k1f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        e2b e2bVar5 = new e2b(getContext());
        e2bVarArr[3] = e2bVar5;
        addView(e2bVar5, k1f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < e2bVarArr.length; i5++) {
            w7f.a(e2bVarArr[i5]);
            e2bVarArr[i5].setClickable(true);
            e2bVarArr[i5].setOnClickListener(new v1b(this, (byte) 5));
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
        c2b c2bVar = this.f;
        c2bVar.setVisibility(8);
        c2bVar.setAlpha(0.0f);
        String M0 = kh6.M0(2131749737, null);
        io ioVar = this.I;
        ioVar.setText(M0);
        ioVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        qz4.c(i).j(j, new ro1(this, j, j, (byte) 2));
    }

    public final void b(w1b w1bVar) {
        if (w1bVar.d != null) {
            c(w1bVar, bm.V2(kh6.G(Math.round(w1bVar.f * 100.0f), "GiftCraftBackdropChance", w1bVar.d.name)));
        } else if (w1bVar.e != null) {
            c(w1bVar, bm.V2(kh6.G(Math.round(w1bVar.f * 100.0f), "GiftCraftSymbolChance", w1bVar.e.name)));
        }
    }

    public final void c(w1b w1bVar, SpannableStringBuilder spannableStringBuilder) {
        yl5 yl5Var = this.U;
        if (yl5Var != null) {
            yl5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = w1bVar.getParent() instanceof View ? (View) w1bVar.getParent() : null;
        float x = w1bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = w1bVar.getY() + (view != null ? view.getY() : 0.0f);
        yl5 yl5Var2 = new yl5(getContext(), 3);
        this.U = yl5Var2;
        yl5Var2.q(true);
        this.U.u(spannableStringBuilder);
        yl5 yl5Var3 = this.U;
        yl5Var3.h = yl5.a(yl5Var3.getText(), this.U.getTextPaint());
        yl5 yl5Var4 = this.U;
        yl5Var4.L = Layout.Alignment.ALIGN_CENTER;
        yl5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        addView(this.U, k1f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - bm.M(100.0f));
        this.U.p(0.0f, ((w1bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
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
        e2b[] e2bVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        w1b[] w1bVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        pu puVar = this.e;
        io ioVar = (io) puVar.b;
        boolean z4 = true;
        if (ioVar != null) {
            ioVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            b2b b2bVar = (b2b) puVar.c;
            float f = giftsSuccessChance / 100.0f;
            b2bVar.d = f;
            if (!z) {
                b2bVar.b.e(true, f);
            }
            b2bVar.invalidate();
        }
        io ioVar2 = this.J;
        int i4 = 0;
        if (giftsSelectedCount <= 0) {
            if (this.n0 == null) {
                this.n0 = new SpannableStringBuilder("+");
                wo2 wo2Var = new wo2(R.drawable.filled_add_album, 0);
                wo2Var.I = 0.65f;
                wo2Var.J = 0.65f;
                SpannableStringBuilder spannableStringBuilder = this.n0;
                spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131749736, null));
            bm.L2(spannableStringBuilder2, this.n0, "+");
            ioVar2.setText(spannableStringBuilder2);
        } else {
            ioVar2.setText(bm.V2(kh6.a0(null, null, 2131749706, fc.J0(getGiftsSuccessChance()))));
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
            dya dyaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new bn(this.c0, dyaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                dyaVar.setText(TextUtils.concat(bm.V2(kh6.M0(2131749702, null)), "\n", spannableString, " ", bm.V2(kh6.a0(null, null, 2131749701, this.d0, kh6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new bn(this.c0, dyaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                dyaVar.setText(TextUtils.concat(bm.V2(kh6.M0(2131749700, null)), "\n", spannableString2, " ", bm.V2(kh6.a0(null, null, 2131749699, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = xi7.s1(this.a0).Y3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            e2bVarArr = this.n;
            if (i7 >= e2bVarArr.length) {
                break;
            }
            e2b e2bVar = e2bVarArr[i7];
            if (e2bVar != null) {
                TL_stars.StarGift starGift2 = e2bVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) s5b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) s5b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        w1b[] w1bVarArr2 = this.y;
        if (isEmpty) {
            w1b w1bVar = w1bVarArr2[0];
            w1bVar.a(null);
            w1bVar.c(true, 0.0f);
            arrayList.add(w1bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                w1bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= e2bVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    e2b e2bVar2 = e2bVarArr[i12];
                    if (e2bVar2 != null) {
                        TL_stars.StarGift starGift3 = e2bVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    w1b w1bVar2 = w1bVarArr2[i11];
                    w1bVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    w1bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(w1bVar2);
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
                w1bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        w1b[] w1bVarArr3 = this.E;
        if (isEmpty2) {
            w1b w1bVar3 = w1bVarArr3[0];
            w1bVar3.b(null);
            w1bVar3.c(true, 0.0f);
            arrayList.add(w1bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                w1bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= e2bVarArr.length) {
                        w1bVarArr = w1bVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    e2b e2bVar3 = e2bVarArr[i18];
                    if (e2bVar3 != null) {
                        TL_stars.StarGift starGift4 = e2bVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) s5b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                w1bVarArr = w1bVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    w1bVarArr3 = w1bVarArr;
                                }
                            }
                        }
                    }
                    w1bVarArr = w1bVarArr3;
                    i18++;
                    w1bVarArr3 = w1bVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    w1b w1bVar4 = w1bVarArr[i16];
                    w1bVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    w1bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(w1bVar4);
                    i16 = i19;
                }
                w1bVarArr3 = w1bVarArr;
            }
            w1b[] w1bVarArr4 = w1bVarArr3;
            z2 = true;
            while (i16 < 4) {
                w1bVarArr4[i16].setVisibility(8);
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
            w1b w1bVar5 = (w1b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (w1bVar5.getParent() != linearLayout) {
                ViewParent parent = w1bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(w1bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    w1bVar5.animate().cancel();
                    w1bVar5.clearAnimation();
                    w1bVar5.setTranslationX(0.0f);
                    w1bVar5.setTranslationY(0.0f);
                    w1bVar5.setTranslationZ(0.0f);
                    w1bVar5.setAlpha(0.0f);
                    w1bVar5.setScaleX(1.0f);
                    w1bVar5.setScaleY(1.0f);
                    w1bVar5.setRotation(0.0f);
                    w1bVar5.setRotationX(0.0f);
                    w1bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(w1bVar5, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            w1bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < e2bVarArr.length; i21++) {
            e2b e2bVar4 = e2bVarArr[i21];
            if (e2bVar4 != null) {
                TL_stars.StarGift starGift5 = e2bVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= e2bVarArr.length) {
                                break;
                            }
                            e2b e2bVar5 = e2bVarArr[i23];
                            if (e2bVar5 != null) {
                                starGift = e2bVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        e2b e2bVar6 = e2bVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = e2bVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        e2bVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = e2bVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        e2bVar4.n = false;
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
            e2b[] e2bVarArr = this.n;
            if (i >= e2bVarArr.length) {
                return null;
            }
            e2b e2bVar = e2bVarArr[i];
            if (e2bVar != null) {
                TL_stars.StarGift starGift = e2bVar.h;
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
            e2b[] e2bVarArr = this.n;
            if (i >= e2bVarArr.length) {
                return i2;
            }
            e2b e2bVar = e2bVarArr[i];
            if (e2bVar != null) {
                TL_stars.StarGift starGift = e2bVar.h;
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
            e2b[] e2bVarArr = this.n;
            if (i >= e2bVarArr.length) {
                return i2;
            }
            e2b e2bVar = e2bVarArr[i];
            if (e2bVar != null) {
                TL_stars.StarGift starGift = e2bVar.h;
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

    public void setOnAddGift(zkc zkcVar) {
        this.g0 = zkcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(blc blcVar) {
        this.f0 = blcVar;
    }
}
