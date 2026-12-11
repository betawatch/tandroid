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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b2b extends FrameLayout {
    public final r1b[] E;
    public final zm F;
    public final s1b G;
    public final LinearLayout H;
    public final io I;
    public final io J;
    public final ca9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public u25[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public xl5 U;
    public final int[] V;
    public final int[] W;
    public final ewb a;
    public int a0;
    public final a2b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final f6a[] d;
    public String d0;
    public final f6a e;
    public ArrayList e0;
    public final x1b f;
    public skc f0;
    public qkc g0;
    public final v1b h;
    public Runnable h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public ca9 m0;
    public final z1b[] n;
    public SpannableStringBuilder n0;
    public final xxa r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final r1b[] y;

    public b2b(Context context, ewb ewbVar) {
        super(context);
        f6a[] f6aVarArr;
        int i = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{jwb.r1(0.08f, -1), jwb.r1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = ewbVar;
        a2b a2bVar = new a2b();
        this.b = a2bVar;
        Drawable e = j10.e(context, R.drawable.filled_forge);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        a2bVar.g = e;
        setBackground(a2bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, b1f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.outline_question_mark);
        imageView.setBackground(new p2b(am.M(24.0f), jwb.r1(0.08f, -1)));
        frameLayout.addView(imageView, b1f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new q1b(this, (byte) 0));
        n7f.a(imageView);
        ImageView k = ah4.k(context, R.drawable.msg_close);
        k.setBackground(new p2b(am.M(24.0f), jwb.r1(0.08f, -1)));
        frameLayout.addView(k, b1f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        byte b = 1;
        k.setOnClickListener(new q1b(this, b));
        n7f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(jh6.M0(2131749699, null));
        addView(textView, b1f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, b1f.e(-1, -1, ru7.D1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, b1f.e(-1, -1, ru7.D1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, b1f.e(-1, -1, ru7.D1));
        xxa xxaVar = new xxa(context);
        this.r = xxaVar;
        xxaVar.setGravity(17);
        xxaVar.setTextSize(1, 13.0f);
        xxaVar.setTextColor(-1);
        frameLayout2.addView(xxaVar, b1f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        r63 r63Var = r63.h;
        layoutTransition.setInterpolator(2, r63Var);
        layoutTransition.setInterpolator(3, r63Var);
        layoutTransition.setInterpolator(0, r63Var);
        layoutTransition.setInterpolator(1, r63Var);
        layoutTransition.setInterpolator(4, r63Var);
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
        layoutTransition2.setInterpolator(2, r63Var);
        layoutTransition2.setInterpolator(3, r63Var);
        layoutTransition2.setInterpolator(0, r63Var);
        layoutTransition2.setInterpolator(1, r63Var);
        layoutTransition2.setInterpolator(4, r63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new r1b[4];
        this.E = new r1b[4];
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout3 = this.w;
            r1b[] r1bVarArr = this.y;
            r1b r1bVar = new r1b(context);
            r1bVarArr[i2] = r1bVar;
            linearLayout3.addView(r1bVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i2].setOnClickListener(new q1b(this, b2));
        }
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout4 = this.w;
            r1b[] r1bVarArr2 = this.E;
            r1b r1bVar2 = new r1b(context);
            r1bVarArr2[i3] = r1bVar2;
            linearLayout4.addView(r1bVar2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i3].setOnClickListener(new q1b(this, b3));
        }
        this.n = new z1b[4];
        this.d = new f6a[6];
        int i4 = 0;
        while (true) {
            f6aVarArr = this.d;
            if (i4 >= i) {
                break;
            }
            byte b4 = i4 == 5 ? b : (byte) 0;
            f6a f6aVar = new f6a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new p2b(am.M(24.0f), jwb.r1(0.08f, -1)));
            f6aVar.addView(frameLayout5, b1f.d(-1, -1.0f, ru7.D1, 2.0f, 2.0f, 2.0f, 2.0f));
            lf0 lf0Var = new lf0(context);
            lf0Var.setImageResource(R.drawable.large_forge);
            lf0Var.setAlpha(b4 != 0 ? 1.0f : 0.45f);
            int i5 = b4 != 0 ? 42 : 64;
            frameLayout5.addView(lf0Var, b1f.e(i5, i5, 17));
            if (b4 != 0) {
                lf0Var.setTranslationX(am.M(-4.0f));
                w1b w1bVar = new w1b(context);
                f6aVar.c = w1bVar;
                w1bVar.e = am.M(37.0f);
                w1bVar.a.setStrokeWidth(am.O(4.66f));
                frameLayout5.addView(w1bVar, b1f.e(90, 90, 17));
                io ioVar = new io(context, false, false, false);
                f6aVar.b = ioVar;
                ioVar.getDrawable().r(false, true);
                ioVar.setTypeface(am.o());
                ioVar.setTextColor(-1);
                ioVar.setTextSize(am.M(14.0f));
                ioVar.setGravity(17);
                ioVar.setText("0%");
                frameLayout5.addView(ioVar, b1f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            f6aVarArr[i4] = f6aVar;
            i4++;
            i = 6;
            b = 1;
        }
        this.e = f6aVarArr[5];
        x1b x1bVar = new x1b(context);
        this.f = x1bVar;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        addView(x1bVar, b1f.d(ru7.W4, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        v1b v1bVar = new v1b(context, this.d);
        this.h = v1bVar;
        addView(v1bVar, b1f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        zm zmVar = new zm(context);
        this.F = zmVar;
        zmVar.setTextSize(1, 12.0f);
        zmVar.setTypeface(am.o());
        zmVar.setText(am.H2(jh6.M0(2131749695, null), false, am.M(1.0f), am.M(1.0f)));
        zmVar.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
        zmVar.setGravity(17);
        zmVar.setTextColor(-1);
        zmVar.setAlpha(this.e0 != null ? 1.0f : 0.25f);
        zmVar.setBackground(new p2b(am.M(14.0f), jwb.r1(0.08f, -1)));
        n7f.b(zmVar, 0.02f, 1.2f);
        this.R.addView(zmVar, b1f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        zmVar.setOnClickListener(new gx8(this, ewbVar, (byte) 23));
        this.R.addView(this.w, b1f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, b1f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        s1b s1bVar = new s1b();
        this.G = s1bVar;
        linearLayout5.setBackground(s1bVar);
        s1bVar.a(jwb.r1(0.08f, -1), jwb.r1(0.08f, -1));
        n7f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, b1f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new q1b(this, (byte) 4));
        io ioVar2 = new io(context, false, false, false);
        this.I = ioVar2;
        ioVar2.setTypeface(am.o());
        ioVar2.setGravity(17);
        ioVar2.setTextColor(jwb.r1(0.75f, -1));
        ioVar2.setText(jh6.M0(2131749738, null));
        ioVar2.setTextSize(am.M(14.0f));
        linearLayout5.addView(ioVar2, b1f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        io ioVar3 = new io(context, false, false, false);
        this.J = ioVar3;
        ioVar3.getDrawable().r(true, false);
        ioVar3.setGravity(17);
        ioVar3.setTextColor(jwb.r1(0.75f, -1));
        ioVar3.setText(am.V2(jh6.a0(null, null, 2131749707, "0%")));
        ioVar3.setTextSize(am.M(12.0f));
        linearLayout5.addView(ioVar3, b1f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ca9 ca9Var = new ca9(context);
        this.K = ca9Var;
        ca9Var.setAutoRepeat(true);
        ca9Var.f(R.raw.gift_crafting, 30, 30, null);
        linearLayout6.addView(ca9Var, b1f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(am.o());
        textView2.setGravity(17);
        textView2.setText(jh6.M0(2131749715, null));
        linearLayout6.addView(textView2, b1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, b1f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(jwb.r1(0.5f, -1));
        textView3.setTypeface(am.o());
        textView3.setGravity(17);
        TextView l = zr8.l(this.S, textView3, b1f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(am.o());
        l.setGravity(17);
        l.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
        l.setBackground(new p2b(am.M(14.0f), jwb.r1(0.08f, -1)));
        TextView l2 = zr8.l(this.S, l, b1f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(jwb.r1(0.5f, -1));
        gp9.q(l2, 17, null, 2131749716);
        TextView l3 = zr8.l(this.S, l2, b1f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(jh6.M0(2131749729, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(am.o());
        l3.setGravity(17);
        TextView l4 = zr8.l(this.T, l3, b1f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, b1f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, b1f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        d(true);
    }

    public final void a(int i, long j, TLRPC.Document document, String str) {
        z1b[] z1bVarArr;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.i0 = false;
        this.k0 = false;
        int i2 = 0;
        while (true) {
            z1bVarArr = this.n;
            if (i2 >= z1bVarArr.length) {
                break;
            }
            z1b z1bVar = z1bVarArr[i2];
            if (z1bVar != null) {
                am.E2(z1bVar);
            }
            i2++;
        }
        v1b v1bVar = this.h;
        View[] viewArr = v1bVar.a;
        u1b u1bVar = v1bVar.I;
        if (u1bVar != null) {
            u1bVar.e = true;
            u1bVar.l = false;
            u1bVar.a.I = null;
            v1bVar.I = null;
        }
        ValueAnimator valueAnimator = v1bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            v1bVar.H = null;
        }
        v1bVar.G = -1;
        v1bVar.F = 0.0f;
        v1bVar.w.clear();
        v1bVar.x.clear();
        v1bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            v1bVar.E[i3] = 0.0f;
        }
        v1bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            v1bVar.addView(viewArr[i4], b1f.e(ru7.s1, ru7.s1, 17));
        }
        Matrix.setIdentityM(v1bVar.c, 0);
        v1bVar.e = 0.0f;
        v1bVar.d = 0.0f;
        v1bVar.f = true;
        z1b z1bVar2 = new z1b(getContext());
        z1bVarArr[0] = z1bVar2;
        addView(z1bVar2, b1f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar3 = new z1b(getContext());
        z1bVarArr[1] = z1bVar3;
        addView(z1bVar3, b1f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        z1b z1bVar4 = new z1b(getContext());
        z1bVarArr[2] = z1bVar4;
        addView(z1bVar4, b1f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar5 = new z1b(getContext());
        z1bVarArr[3] = z1bVar5;
        addView(z1bVar5, b1f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < z1bVarArr.length; i5++) {
            n7f.a(z1bVarArr[i5]);
            z1bVarArr[i5].setClickable(true);
            z1bVarArr[i5].setOnClickListener(new q1b(this, (byte) 5));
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
        x1b x1bVar = this.f;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        String M0 = jh6.M0(2131749738, null);
        io ioVar = this.I;
        ioVar.setText(M0);
        ioVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        oz4.c(i).j(j, new oo1(this, j, j, (byte) 2));
    }

    public final void b(r1b r1bVar) {
        if (r1bVar.d != null) {
            c(r1bVar, am.V2(jh6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftBackdropChance", r1bVar.d.name)));
        } else if (r1bVar.e != null) {
            c(r1bVar, am.V2(jh6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftSymbolChance", r1bVar.e.name)));
        }
    }

    public final void c(r1b r1bVar, SpannableStringBuilder spannableStringBuilder) {
        xl5 xl5Var = this.U;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.U = null;
        }
        if (this.i0 || this.k0) {
            return;
        }
        View view = r1bVar.getParent() instanceof View ? (View) r1bVar.getParent() : null;
        float x = r1bVar.getX() + (view != null ? view.getX() : 0.0f);
        float y = r1bVar.getY() + (view != null ? view.getY() : 0.0f);
        xl5 xl5Var2 = new xl5(getContext(), 3);
        this.U = xl5Var2;
        xl5Var2.q(true);
        this.U.u(spannableStringBuilder);
        xl5 xl5Var3 = this.U;
        xl5Var3.h = xl5.a(xl5Var3.getText(), this.U.getTextPaint());
        xl5 xl5Var4 = this.U;
        xl5Var4.L = Layout.Alignment.ALIGN_CENTER;
        xl5Var4.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        addView(this.U, b1f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.U.setTranslationY(y - am.M(100.0f));
        this.U.p(0.0f, ((r1bVar.getWidth() / 2.0f) + x) - am.M(2.0f));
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
        z1b[] z1bVarArr;
        HashMap hashMap;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop;
        int i2;
        HashMap hashMap2;
        boolean z2;
        r1b[] r1bVarArr;
        TL_stars.starGiftAttributePattern stargiftattributepattern;
        LinearLayout linearLayout;
        boolean z3;
        TL_stars.StarGift starGift;
        int i3;
        int giftsSelectedCount = getGiftsSelectedCount();
        float giftsSuccessChance = getGiftsSuccessChance() / 10.0f;
        f6a f6aVar = this.e;
        io ioVar = (io) f6aVar.b;
        boolean z4 = true;
        if (ioVar != null) {
            ioVar.c(Math.round(giftsSuccessChance) + "%", z, true);
            w1b w1bVar = (w1b) f6aVar.c;
            float f = giftsSuccessChance / 100.0f;
            w1bVar.d = f;
            if (!z) {
                w1bVar.b.e(true, f);
            }
            w1bVar.invalidate();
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
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131749737, null));
            am.L2(spannableStringBuilder2, this.n0, "+");
            ioVar2.setText(spannableStringBuilder2);
        } else {
            ioVar2.setText(am.V2(jh6.a0(null, null, 2131749707, ec.K0(getGiftsSuccessChance()))));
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
            xxa xxaVar = this.r;
            if (firstGift != null) {
                SpannableString spannableString = new SpannableString("x");
                i = 3;
                spannableString.setSpan(new an(this.c0, xxaVar.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
                xxaVar.setText(TextUtils.concat(am.V2(jh6.M0(2131749703, null)), "\n", spannableString, " ", am.V2(jh6.a0(null, null, 2131749702, this.d0, jh6.E(firstGift.num, ',')))));
            } else {
                i = 3;
                SpannableString spannableString2 = new SpannableString("x");
                spannableString2.setSpan(new an(this.c0, xxaVar.getPaint().getFontMetricsInt()), 0, spannableString2.length(), 33);
                xxaVar.setText(TextUtils.concat(am.V2(jh6.M0(2131749701, null)), "\n", spannableString2, " ", am.V2(jh6.a0(null, null, 2131749700, this.d0))));
            }
        } else {
            i = 3;
        }
        int[][] iArr3 = li7.s1(this.a0).Y3;
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            z1bVarArr = this.n;
            if (i7 >= z1bVarArr.length) {
                break;
            }
            z1b z1bVar = z1bVarArr[i7];
            if (z1bVar != null) {
                TL_stars.StarGift starGift2 = z1bVar.h;
                if ((starGift2 != null ? starGift2 : null) != null) {
                    i8++;
                    if (starGift2 == null) {
                        starGift2 = null;
                    }
                    TL_stars.starGiftAttributePattern stargiftattributepattern2 = (TL_stars.starGiftAttributePattern) o5b.i(starGift2.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) o5b.i(starGift2.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    hashMap3.put(Integer.valueOf(stargiftattributebackdrop2.backdrop_id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap3, Integer.valueOf(stargiftattributebackdrop2.backdrop_id), 0)).intValue() + 1));
                    hashMap4.put(Long.valueOf(stargiftattributepattern2.document.id), Integer.valueOf(((Integer) Map.-EL.getOrDefault(hashMap4, Long.valueOf(stargiftattributepattern2.document.id), 0)).intValue() + 1));
                }
            }
            i7++;
        }
        boolean isEmpty = hashMap3.isEmpty();
        r1b[] r1bVarArr2 = this.y;
        if (isEmpty) {
            r1b r1bVar = r1bVarArr2[0];
            r1bVar.a(null);
            r1bVar.c(true, 0.0f);
            arrayList.add(r1bVar);
            for (int i9 = 1; i9 < 4; i9++) {
                r1bVarArr2[i9].setVisibility(8);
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
                    if (i12 >= z1bVarArr.length) {
                        stargiftattributebackdrop = null;
                        break;
                    }
                    z1b z1bVar2 = z1bVarArr[i12];
                    if (z1bVar2 != null) {
                        TL_stars.StarGift starGift3 = z1bVar2.h;
                        if ((starGift3 != null ? starGift3 : null) != null) {
                            if (starGift3 == null) {
                                starGift3 = null;
                            }
                            stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(starGift3.attributes, TL_stars.starGiftAttributeBackdrop.class);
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
                    r1b r1bVar2 = r1bVarArr2[i11];
                    r1bVar2.a(stargiftattributebackdrop);
                    i2 = size;
                    int[] iArr4 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    int i13 = intValue2 - 1;
                    hashMap2 = hashMap4;
                    r1bVar2.c(z5, iArr4[Utilities.j(i13, iArr4.length - 1, 0)] / 1000.0f);
                    arrayList.add(r1bVar2);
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
                r1bVarArr2[i14].setVisibility(8);
            }
        }
        boolean isEmpty2 = hashMap.isEmpty();
        r1b[] r1bVarArr3 = this.E;
        if (isEmpty2) {
            r1b r1bVar3 = r1bVarArr3[0];
            r1bVar3.b(null);
            r1bVar3.c(true, 0.0f);
            arrayList.add(r1bVar3);
            for (int i15 = 1; i15 < 4; i15++) {
                r1bVarArr3[i15].setVisibility(8);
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
                    if (i18 >= z1bVarArr.length) {
                        r1bVarArr = r1bVarArr3;
                        stargiftattributepattern = null;
                        break;
                    }
                    z1b z1bVar3 = z1bVarArr[i18];
                    if (z1bVar3 != null) {
                        TL_stars.StarGift starGift4 = z1bVar3.h;
                        if ((starGift4 != null ? starGift4 : null) != null) {
                            if (starGift4 == null) {
                                starGift4 = null;
                            }
                            TL_stars.starGiftAttributePattern stargiftattributepattern3 = (TL_stars.starGiftAttributePattern) o5b.i(starGift4.attributes, TL_stars.starGiftAttributePattern.class);
                            if (stargiftattributepattern3 != null) {
                                r1bVarArr = r1bVarArr3;
                                if (stargiftattributepattern3.document.id == longValue) {
                                    stargiftattributepattern = stargiftattributepattern3;
                                    break;
                                } else {
                                    i18++;
                                    r1bVarArr3 = r1bVarArr;
                                }
                            }
                        }
                    }
                    r1bVarArr = r1bVarArr3;
                    i18++;
                    r1bVarArr3 = r1bVarArr;
                }
                if (stargiftattributepattern != null) {
                    int i19 = i16 + 1;
                    r1b r1bVar4 = r1bVarArr[i16];
                    r1bVar4.b(stargiftattributepattern);
                    int[] iArr5 = iArr3[Utilities.j(i8 - 1, iArr3.length - 1, 0)];
                    r1bVar4.c(true, iArr5[Utilities.j(intValue3 - 1, iArr5.length - 1, 0)] / 1000.0f);
                    arrayList.add(r1bVar4);
                    i16 = i19;
                }
                r1bVarArr3 = r1bVarArr;
            }
            r1b[] r1bVarArr4 = r1bVarArr3;
            z2 = true;
            while (i16 < 4) {
                r1bVarArr4[i16].setVisibility(8);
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
            r1b r1bVar5 = (r1b) arrayList.get(i20);
            if (!this.s || i20 < arrayList.size() / 2.0f) {
                linearLayout = this.w;
            }
            if (r1bVar5.getParent() != linearLayout) {
                ViewParent parent = r1bVar5.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                    boolean z6 = layoutTransition != null ? z2 : false;
                    i3 = i;
                    if (z6) {
                        layoutTransition.disableTransitionType(i3);
                    }
                    viewGroup.removeView(r1bVar5);
                    if (z6) {
                        layoutTransition.enableTransitionType(i3);
                    }
                    r1bVar5.animate().cancel();
                    r1bVar5.clearAnimation();
                    r1bVar5.setTranslationX(0.0f);
                    r1bVar5.setTranslationY(0.0f);
                    r1bVar5.setTranslationZ(0.0f);
                    r1bVar5.setAlpha(0.0f);
                    r1bVar5.setScaleX(1.0f);
                    r1bVar5.setScaleY(1.0f);
                    r1bVar5.setRotation(0.0f);
                    r1bVar5.setRotationX(0.0f);
                    r1bVar5.setRotationY(0.0f);
                } else {
                    i3 = i;
                }
                linearLayout.addView(r1bVar5, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            } else {
                i3 = i;
            }
            r1bVar5.setVisibility(0);
            i20++;
            i = i3;
        }
        linearLayout.animate().alpha(this.s ? 1.0f : 0.0f);
        this.F.animate().alpha(this.s ? 0.0f : this.e0 != null ? 1.0f : 0.25f);
        boolean z7 = z2;
        for (int i21 = 0; i21 < z1bVarArr.length; i21++) {
            z1b z1bVar4 = z1bVarArr[i21];
            if (z1bVar4 != null) {
                TL_stars.StarGift starGift5 = z1bVar4.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null) {
                    int i22 = R.drawable.msg_close;
                    if (z7) {
                        int i23 = i21 + 1;
                        while (true) {
                            if (i23 >= z1bVarArr.length) {
                                break;
                            }
                            z1b z1bVar5 = z1bVarArr[i23];
                            if (z1bVar5 != null) {
                                starGift = z1bVar5.h;
                                if ((starGift != null ? starGift : null) != null) {
                                }
                            }
                            i23++;
                        }
                        starGift = null;
                        z1b z1bVar6 = z1bVarArr[i21];
                        boolean z8 = (starGift == null || TextUtils.isEmpty(starGift.gift_address)) ? false : z2;
                        ImageView imageView = z1bVar6.f;
                        imageView.setScaleX(0.8f);
                        imageView.setScaleY(0.8f);
                        z1bVar6.n = z8;
                        if (z8) {
                            i22 = R.drawable.mini_replace2;
                        }
                        imageView.setImageResource(i22);
                        z3 = false;
                    } else {
                        ImageView imageView2 = z1bVar4.f;
                        imageView2.setScaleX(0.8f);
                        imageView2.setScaleY(0.8f);
                        z3 = false;
                        z1bVar4.n = false;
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
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return null;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.h;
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
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return i2;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.h;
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
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return i2;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift = z1bVar.h;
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

    public void setOnAddGift(qkc qkcVar) {
        this.g0 = qkcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(skc skcVar) {
        this.f0 = skcVar;
    }
}
