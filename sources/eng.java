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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class eng {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, kjd kjdVar, ave aveVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, kjdVar, aveVar);
            return;
        }
        ny0 ny0Var = new ny0(1, aveVar, (Context) activity, false);
        ny0Var.G(eve.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(80.0f);
        int i4 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i4, aveVar));
        bwe M2 = fwe.M(i4);
        frameLayout.setBackground(I);
        fwe.j(frameLayout, I, M2, null, aveVar);
        linearLayout.addView(frameLayout, f2i.t(80, 80, 1, 0, 16, 0, 16));
        p39 p39Var = new p39(activity);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        p39Var.f(i3, i2, i2, null);
        p39Var.d();
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            p39Var.setScaleX(0.86f);
            p39Var.setScaleY(0.86f);
        } else {
            p39Var.setTranslationY(pm.M(2.0f));
        }
        frameLayout.addView(p39Var, f2i.r(-1, -1, 17));
        String r = tLObject instanceof w8d ? hif.r((w8d) tLObject) : tLObject instanceof jlb ? ((jlb) tLObject).title : "";
        String e = vj0.h().e(kjdVar.amount, kjdVar.currency);
        String str4 = r;
        String e2 = vj0.h().e(kjdVar.crypto_amount, kjdVar.crypto_currency);
        if (i == 0) {
            String a0 = md6.a0(null, null, 2131750395, b50.i("@", str));
            str2 = md6.a0(null, null, 2131750403, md6.Q(kjdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : tm6.p("(", e, ")"));
            f = tm6.r(rd7.w1(yhf.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = md6.a0(null, null, 2131750434, x98.g().f("+" + str));
            String a03 = md6.a0(null, null, 2131750435, md6.Q(kjdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : tm6.p("(", e, ")"));
            f = x98.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        hi hiVar = f != null ? new hi(f, i, ny0Var, aveVar) : null;
        SpannableStringBuilder S2 = pm.S2(str3, -1, 0, hiVar, null);
        SpannableString spannableString = new SpannableString("TON");
        jm2 jm2Var = new jm2(R.drawable.mini_gram_16, 0);
        jm2Var.d = false;
        jm2Var.I = pm.M(13.0f);
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = pm.L2(pm.X2(str2), spannableString, "TON");
        x76 x76Var = new x76(activity, null);
        x76Var.setTypeface(pm.o());
        x76Var.setGravity(17);
        int i5 = eve.d5;
        fwe.X(x76Var, i5, aveVar);
        fwe.G(x76Var, eve.i6, aveVar);
        x76Var.setTextSize(1, 16.0f);
        x76Var.setText(S2);
        linearLayout.addView(x76Var, f2i.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = pm.M(28.0f);
        int M4 = pm.M(28.0f);
        int i6 = eve.Li;
        ShapeDrawable a04 = eve.a0(M3, M4, eve.u0(i6, aveVar));
        bwe M5 = fwe.M(i6);
        frameLayout2.setBackground(a04);
        fwe.j(frameLayout2, a04, M5, null, aveVar);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(28.0f));
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        vf0Var.h(tLObject, md0Var);
        frameLayout2.addView(vf0Var, f2i.e(28, 28, 51));
        TextView textView = new TextView(activity);
        fwe.X(textView, i5, aveVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(lw3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, f2i.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, f2i.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        fwe.X(textView2, i5, aveVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, f2i.t(-1, -2, 1, 32, 0, 32, 19));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131750402, null), false, true);
        e61Var.setOnClickListener(new sf3(activity, kjdVar, (byte) 15));
        linearLayout.addView(e61Var, f2i.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (hiVar != null) {
            e61 e61Var2 = new e61(aveVar, activity, true);
            e61Var2.setRoundRadius(24);
            e61Var2.e();
            e61Var2.i(md6.M0(i == 0 ? 2131750414 : 2131750436, null), false, true);
            e61Var2.setOnClickListener(new sf3(hiVar, ny0Var, (byte) 16));
            linearLayout.addView(e61Var2, f2i.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ny0Var.Q = linearLayout;
        ny0Var.show();
    }

    public static pr4 b(Activity activity, String str, kjd kjdVar, final ave aveVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = yhf.w0;
        rd7.w1(i2).o4(kjdVar.users, false);
        rd7.w1(i2).h4(kjdVar.chats, false);
        if (bjf.c(i2, str)) {
            long e = bjf.e(i2, str);
            if (kjdVar.bot_allowed) {
                if (e == 0) {
                    bjf.a(i2, str);
                } else {
                    bjf.b(i2, str, e);
                }
            } else if (e != 0) {
                bjf.f(i2, 5000L, str, 0);
            }
        }
        final pr4 pr4Var = new pr4(1, aveVar, activity, false);
        pr4Var.k1 = kjdVar;
        pr4Var.G(eve.b5);
        pr4Var.w0 = false;
        LinearLayout n = vd4.n(activity, 1);
        final String r = tm6.r(rd7.w1(yhf.w0).S2, "/", str, new StringBuilder());
        sr4 sr4Var = new sr4(activity, str, kjdVar.backdrop);
        n.addView(sr4Var, f2i.o(-1, jq7.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(eve.d0(553648127, 1, -1));
        imageView.setContentDescription(md6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        rl0 rl0Var = new rl0(i2, (Object) str, (Serializable) zArr, (Dialog) pr4Var, (Object) sr4Var, (Object) activity, (Object) aveVar, (Object) kjdVar, (byte) 2);
        rl0Var.run();
        if (!zArr[0]) {
            ajf.c(i2, str, pr4Var, rl0Var);
        }
        imageView.setOnClickListener(new lr4(pr4Var, imageView, aveVar, zArr, i2, str, activity, kjdVar));
        sr4Var.addView(imageView, f2i.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        vj0 h = vj0.h();
        long j = kjdVar.amount;
        String str2 = kjdVar.currency;
        String f = vj0.f(j, str2, h.g(str2), true);
        boolean z = "TON".equals(kjdVar.crypto_currency) || "GRAM".equals(kjdVar.crypto_currency);
        long j2 = kjdVar.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? mfi.f(mfi.d(j2), false) : h.e(j2, kjdVar.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new to4(eve.t6, aveVar), length, spannableStringBuilder2.length(), 33);
        }
        rqe rqeVar = new rqe(activity, aveVar);
        qqe[] qqeVarArr = new qqe[1];
        if (TextUtils.isEmpty(kjdVar.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = kjdVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = bta.V0(rqeVar, md6.M0(2131749963, null), str3, 15.0f, -0.6f, aveVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), pm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: mr4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    ave aveVar2 = aveVar;
                    pr4 pr4Var2 = pr4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            pm.g(str4);
                            sr2.u(null, 2131742547, new d41(pr4Var2.c, aveVar2), R.raw.copy, 36);
                            break;
                        default:
                            pm.g(str4);
                            new d41(pr4Var2.c, aveVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        rqeVar.g(md6.M0(2131750401, null), md6.f0(kjdVar.purchase_date), qqeVarArr, null);
        qqeVarArr[b].setMinWidth(pm.M(102.33f));
        rqeVar.g(md6.M0(2131750416, null), spannableStringBuilder, null, null);
        n.addView(rqeVar, f2i.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        x76 x76Var = new x76(activity, aveVar);
        x76Var.setTextSize(1, 12.0f);
        x76Var.setGravity(17);
        fwe.X(x76Var, eve.s6, aveVar);
        fwe.G(x76Var, eve.D6, aveVar);
        n.addView(x76Var, f2i.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131750414, null), false, true);
        e61Var.setOnClickListener(new View.OnClickListener() { // from class: mr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ave aveVar2 = aveVar;
                pr4 pr4Var2 = pr4Var;
                String str4 = r;
                switch (b22) {
                    case 0:
                        pm.g(str4);
                        sr2.u(null, 2131742547, new d41(pr4Var2.c, aveVar2), R.raw.copy, 36);
                        break;
                    default:
                        pm.g(str4);
                        new d41(pr4Var2.c, aveVar2).k(false).j();
                        break;
                }
            }
        });
        n.addView(e61Var, f2i.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        h87 h87Var = new h87((Object) pr4Var, (Object) sr4Var, i, (Object) x76Var, (Object) aveVar, (byte) 14);
        pr4Var.l1 = h87Var;
        h87Var.run();
        pr4Var.Q = n;
        pr4Var.show();
        Pattern pattern = ajf.a;
        ajf.c = new WeakReference(pr4Var);
        ajf.d = str;
        return pr4Var;
    }

    public static int[] c(int i) {
        int c = e41.c(a[i % 19][1]);
        int[] iArr = c < 0 ? null : new int[]{e41.b[c], e41.c[c], e41.d[c], e41.e[c]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
