// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ong {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, gjd gjdVar, wue wueVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, gjdVar, wueVar);
            return;
        }
        sy0 sy0Var = new sy0(1, wueVar, (Context) activity, false);
        sy0Var.F(ave.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i4 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i4, wueVar));
        xve M2 = bwe.M(i4);
        frameLayout.setBackground(I);
        bwe.j(frameLayout, I, M2, null, wueVar);
        linearLayout.addView(frameLayout, g2i.t(80, 80, 1, 0, 16, 0, 16));
        d79 d79Var = new d79(activity);
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        d79Var.f(i3, i2, i2, null);
        d79Var.d();
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            d79Var.setScaleX(0.86f);
            d79Var.setScaleY(0.86f);
        } else {
            d79Var.setTranslationY(pm.M(2.0f));
        }
        frameLayout.addView(d79Var, g2i.r(-1, -1, 17));
        String r = tLObject instanceof s8d ? iif.r((s8d) tLObject) : tLObject instanceof iqb ? ((iqb) tLObject).title : "";
        String e = wj0.h().e(gjdVar.amount, gjdVar.currency);
        String str4 = r;
        String e2 = wj0.h().e(gjdVar.crypto_amount, gjdVar.crypto_currency);
        if (i == 0) {
            String a0 = rf6.a0(null, null, 2131750395, c50.i("@", str));
            str2 = rf6.a0(null, null, 2131750403, rf6.Q(gjdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : zo6.o("(", e, ")"));
            f = zo6.q(gg7.w1(zhf.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = rf6.a0(null, null, 2131750434, oc8.g().f("+" + str));
            String a03 = rf6.a0(null, null, 2131750435, rf6.Q(gjdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : zo6.o("(", e, ")"));
            f = oc8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        gi giVar = f != null ? new gi(f, i, sy0Var, wueVar) : null;
        SpannableStringBuilder S2 = pm.S2(str3, -1, 0, giVar, null);
        SpannableString spannableString = new SpannableString("TON");
        fn2 fn2Var = new fn2(R.drawable.mini_gram_16, 0);
        fn2Var.d = false;
        fn2Var.I = pm.M(13.0f);
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = pm.L2(pm.X2(str2), spannableString, "TON");
        aa6 aa6Var = new aa6(activity, null);
        aa6Var.setTypeface(pm.o());
        aa6Var.setGravity(17);
        int i5 = ave.d5;
        bwe.X(aa6Var, i5, wueVar);
        bwe.G(aa6Var, ave.i6, wueVar);
        aa6Var.setTextSize(1, 16.0f);
        aa6Var.setText(S2);
        linearLayout.addView(aa6Var, g2i.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = pm.M(28.0f);
        int M4 = pm.M(28.0f);
        int i6 = ave.Li;
        ShapeDrawable a04 = ave.a0(M3, M4, ave.u0(i6, wueVar));
        xve M5 = bwe.M(i6);
        frameLayout2.setBackground(a04);
        bwe.j(frameLayout2, a04, M5, null, wueVar);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(28.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(tLObject);
        wf0Var.g(tLObject, nd0Var);
        frameLayout2.addView(wf0Var, g2i.e(28, 28, 51));
        TextView textView = new TextView(activity);
        bwe.X(textView, i5, wueVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(wx3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, g2i.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, g2i.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        bwe.X(textView2, i5, wueVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, g2i.t(-1, -2, 1, 32, 0, 32, 19));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131750402, null), false, true);
        k61Var.setOnClickListener(new ug3(activity, gjdVar, (byte) 15));
        linearLayout.addView(k61Var, g2i.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (giVar != null) {
            k61 k61Var2 = new k61(wueVar, activity, true);
            k61Var2.setRoundRadius(24);
            k61Var2.e();
            k61Var2.i(rf6.M0(i == 0 ? 2131750414 : 2131750436, null), false, true);
            k61Var2.setOnClickListener(new ug3(giVar, sy0Var, (byte) 16));
            linearLayout.addView(k61Var2, g2i.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        sy0Var.Q = linearLayout;
        sy0Var.show();
    }

    public static jt4 b(Activity activity, String str, gjd gjdVar, final wue wueVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = zhf.w0;
        gg7.w1(i2).o4(gjdVar.users, false);
        gg7.w1(i2).h4(gjdVar.chats, false);
        if (cjf.c(i2, str)) {
            long e = cjf.e(i2, str);
            if (gjdVar.bot_allowed) {
                if (e == 0) {
                    cjf.a(i2, str);
                } else {
                    cjf.b(i2, str, e);
                }
            } else if (e != 0) {
                cjf.f(i2, 5000L, str, 0);
            }
        }
        final jt4 jt4Var = new jt4(1, wueVar, activity, false);
        jt4Var.k1 = gjdVar;
        jt4Var.F(ave.b5);
        jt4Var.w0 = false;
        LinearLayout n = of4.n(activity, 1);
        final String q = zo6.q(gg7.w1(zhf.w0).S2, "/", str, new StringBuilder());
        mt4 mt4Var = new mt4(activity, str, gjdVar.backdrop);
        n.addView(mt4Var, g2i.o(-1, ws7.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(ave.d0(553648127, 1, -1));
        imageView.setContentDescription(rf6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        ul0 ul0Var = new ul0(i2, (Object) str, (Serializable) zArr, (Dialog) jt4Var, (Object) mt4Var, (Object) activity, (Object) wueVar, (Object) gjdVar, (byte) 2);
        ul0Var.run();
        if (!zArr[0]) {
            bjf.c(i2, str, jt4Var, ul0Var);
        }
        imageView.setOnClickListener(new ft4(jt4Var, imageView, wueVar, zArr, i2, str, activity, gjdVar));
        mt4Var.addView(imageView, g2i.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        wj0 h = wj0.h();
        long j = gjdVar.amount;
        String str2 = gjdVar.currency;
        String f = wj0.f(str2, h.g(str2), j, true);
        boolean z = "TON".equals(gjdVar.crypto_currency) || "GRAM".equals(gjdVar.crypto_currency);
        long j2 = gjdVar.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? vei.f(vei.d(j2), false) : h.e(j2, gjdVar.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new nq4(ave.t6, wueVar), length, spannableStringBuilder2.length(), 33);
        }
        mqe mqeVar = new mqe(activity, wueVar);
        lqe[] lqeVarArr = new lqe[1];
        if (TextUtils.isEmpty(gjdVar.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = gjdVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = zxa.V0(mqeVar, rf6.M0(2131749963, null), str3, 15.0f, -0.6f, wueVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), pm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: gt4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    wue wueVar2 = wueVar;
                    jt4 jt4Var2 = jt4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            pm.g(str4);
                            os2.v(null, 2131742609, new j41(jt4Var2.c, wueVar2), R.raw.copy, 36);
                            break;
                        default:
                            pm.g(str4);
                            new j41(jt4Var2.c, wueVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        mqeVar.g(rf6.M0(2131750401, null), rf6.f0(gjdVar.purchase_date), lqeVarArr, null);
        lqeVarArr[b].setMinWidth(pm.M(102.33f));
        mqeVar.g(rf6.M0(2131750416, null), spannableStringBuilder, null, null);
        n.addView(mqeVar, g2i.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        aa6 aa6Var = new aa6(activity, wueVar);
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, ave.s6, wueVar);
        bwe.G(aa6Var, ave.D6, wueVar);
        n.addView(aa6Var, g2i.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131750414, null), false, true);
        k61Var.setOnClickListener(new View.OnClickListener() { // from class: gt4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                wue wueVar2 = wueVar;
                jt4 jt4Var2 = jt4Var;
                String str4 = q;
                switch (b22) {
                    case 0:
                        pm.g(str4);
                        os2.v(null, 2131742609, new j41(jt4Var2.c, wueVar2), R.raw.copy, 36);
                        break;
                    default:
                        pm.g(str4);
                        new j41(jt4Var2.c, wueVar2).k(false).j();
                        break;
                }
            }
        });
        n.addView(k61Var, g2i.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        ua7 ua7Var = new ua7((Object) jt4Var, (Object) mt4Var, i, (Object) aa6Var, (Object) wueVar, (byte) 14);
        jt4Var.l1 = ua7Var;
        ua7Var.run();
        jt4Var.Q = n;
        jt4Var.show();
        Pattern pattern = bjf.a;
        bjf.c = new WeakReference(jt4Var);
        bjf.d = str;
        return jt4Var;
    }

    public static int[] c(int i) {
        int c = k41.c(a[i % 19][1]);
        int[] iArr = c < 0 ? null : new int[]{k41.b[c], k41.c[c], k41.d[c], k41.e[c]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
