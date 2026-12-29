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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class cw4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, dbd dbdVar, ule uleVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, dbdVar, uleVar);
            return;
        }
        dz0 dz0Var = new dz0(1, uleVar, (Context) activity, false);
        dz0Var.F(yle.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i4 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i4, uleVar));
        wme M2 = ane.M(i4);
        frameLayout.setBackground(I);
        ane.j(frameLayout, I, M2, null, uleVar);
        linearLayout.addView(frameLayout, euh.t(80, 80, 1, 0, 16, 0, 16));
        lc9 lc9Var = new lc9(activity);
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        lc9Var.f(i3, i2, i2, null);
        lc9Var.d();
        lc9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            lc9Var.setScaleX(0.86f);
            lc9Var.setScaleY(0.86f);
        } else {
            lc9Var.setTranslationY(nm.M(2.0f));
        }
        frameLayout.addView(lc9Var, euh.r(-1, -1, 17));
        String r = tLObject instanceof k2d ? faf.r((k2d) tLObject) : tLObject instanceof bxb ? ((bxb) tLObject).title : "";
        String e = ck0.h().e(dbdVar.amount, dbdVar.currency);
        String str4 = r;
        String e2 = ck0.h().e(dbdVar.crypto_amount, dbdVar.crypto_currency);
        if (i == 0) {
            String a0 = fj6.a0(null, null, 2131750395, h50.i("@", str));
            str2 = fj6.a0(null, null, 2131750403, fj6.Q(dbdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : zt6.o("(", e, ")"));
            f = zt6.q(mk7.w1(t9f.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = fj6.a0(null, null, 2131750434, kh8.g().f("+" + str));
            String a03 = fj6.a0(null, null, 2131750435, fj6.Q(dbdVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : zt6.o("(", e, ")"));
            f = kh8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        di diVar = f != null ? new di(f, i, dz0Var, uleVar) : null;
        SpannableStringBuilder S2 = nm.S2(str3, -1, 0, diVar, null);
        SpannableString spannableString = new SpannableString("TON");
        to2 to2Var = new to2(R.drawable.mini_gram_16, 0);
        to2Var.d = false;
        to2Var.I = nm.M(13.0f);
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = nm.L2(nm.X2(str2), spannableString, "TON");
        od6 od6Var = new od6(activity, null);
        od6Var.setTypeface(nm.o());
        od6Var.setGravity(17);
        int i5 = yle.d5;
        ane.X(od6Var, i5, uleVar);
        ane.G(od6Var, yle.i6, uleVar);
        od6Var.setTextSize(1, 16.0f);
        od6Var.setText(S2);
        linearLayout.addView(od6Var, euh.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = nm.M(28.0f);
        int M4 = nm.M(28.0f);
        int i6 = yle.Li;
        ShapeDrawable a04 = yle.a0(M3, M4, yle.u0(i6, uleVar));
        wme M5 = ane.M(i6);
        frameLayout2.setBackground(a04);
        ane.j(frameLayout2, a04, M5, null, uleVar);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        cg0Var.g(tLObject, sd0Var);
        frameLayout2.addView(cg0Var, euh.e(28, 28, 51));
        TextView textView = new TextView(activity);
        ane.X(textView, i5, uleVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(oz3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, euh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, euh.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ane.X(textView2, i5, uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, euh.t(-1, -2, 1, 32, 0, 32, 19));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131750402, null), false, true);
        w61Var.setOnClickListener(new vh3(activity, dbdVar, (byte) 16));
        linearLayout.addView(w61Var, euh.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (diVar != null) {
            w61 w61Var2 = new w61(uleVar, activity, true);
            w61Var2.setRoundRadius(24);
            w61Var2.e();
            w61Var2.i(fj6.M0(i == 0 ? 2131750414 : 2131750436, null), false, true);
            w61Var2.setOnClickListener(new vh3(diVar, dz0Var, (byte) 17));
            linearLayout.addView(w61Var2, euh.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        dz0Var.Q = linearLayout;
        dz0Var.show();
    }

    public static xv4 b(Activity activity, String str, dbd dbdVar, final ule uleVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = t9f.w0;
        mk7.w1(i2).o4(dbdVar.users, false);
        mk7.w1(i2).h4(dbdVar.chats, false);
        if (zaf.c(i2, str)) {
            long e = zaf.e(i2, str);
            if (dbdVar.bot_allowed) {
                if (e == 0) {
                    zaf.a(i2, str);
                } else {
                    zaf.b(i2, str, e);
                }
            } else if (e != 0) {
                zaf.f(i2, 5000L, str, 0);
            }
        }
        final xv4 xv4Var = new xv4(1, uleVar, activity, false);
        xv4Var.k1 = dbdVar;
        xv4Var.F(yle.b5);
        xv4Var.w0 = false;
        LinearLayout m = sh4.m(activity, 1);
        final String q = zt6.q(mk7.w1(t9f.w0).S2, "/", str, new StringBuilder());
        bw4 bw4Var = new bw4(activity, str, dbdVar.backdrop);
        m.addView(bw4Var, euh.o(-1, ex7.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(yle.d0(553648127, 1, -1));
        imageView.setContentDescription(fj6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        am0 am0Var = new am0(i2, (Object) str, (Serializable) zArr, (Dialog) xv4Var, (Object) bw4Var, (Object) activity, (Object) uleVar, (Object) dbdVar, (byte) 2);
        am0Var.run();
        if (!zArr[0]) {
            yaf.c(i2, str, xv4Var, am0Var);
        }
        imageView.setOnClickListener(new tv4(xv4Var, imageView, uleVar, zArr, i2, str, activity, dbdVar));
        bw4Var.addView(imageView, euh.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ck0 h = ck0.h();
        long j = dbdVar.amount;
        String str2 = dbdVar.currency;
        String f = ck0.f(str2, h.g(str2), j, true);
        boolean z = "TON".equals(dbdVar.crypto_currency) || "GRAM".equals(dbdVar.crypto_currency);
        long j2 = dbdVar.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? awf.f(awf.d(j2), false) : h.e(j2, dbdVar.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new bt4(yle.t6, uleVar), length, spannableStringBuilder2.length(), 33);
        }
        jhe jheVar = new jhe(activity, uleVar);
        ihe[] iheVarArr = new ihe[1];
        if (TextUtils.isEmpty(dbdVar.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = dbdVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = v4b.V0(jheVar, fj6.M0(2131749963, null), str3, 15.0f, -0.6f, uleVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), nm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: uv4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    ule uleVar2 = uleVar;
                    xv4 xv4Var2 = xv4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            nm.g(str4);
                            eu2.v(null, 2131742611, new v41(xv4Var2.c, uleVar2), R.raw.copy, 36);
                            break;
                        default:
                            nm.g(str4);
                            new v41(xv4Var2.c, uleVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        jheVar.g(fj6.M0(2131750401, null), fj6.f0(dbdVar.purchase_date), iheVarArr, null);
        iheVarArr[b].setMinWidth(nm.M(102.33f));
        jheVar.g(fj6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(jheVar, euh.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        od6 od6Var = new od6(activity, uleVar);
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, yle.s6, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        m.addView(od6Var, euh.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131750414, null), false, true);
        w61Var.setOnClickListener(new View.OnClickListener() { // from class: uv4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ule uleVar2 = uleVar;
                xv4 xv4Var2 = xv4Var;
                String str4 = q;
                switch (b22) {
                    case 0:
                        nm.g(str4);
                        eu2.v(null, 2131742611, new v41(xv4Var2.c, uleVar2), R.raw.copy, 36);
                        break;
                    default:
                        nm.g(str4);
                        new v41(xv4Var2.c, uleVar2).k(false).j();
                        break;
                }
            }
        });
        m.addView(w61Var, euh.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        xe7 xe7Var = new xe7((Object) xv4Var, (Object) bw4Var, i, (Object) od6Var, (Object) uleVar, (byte) 14);
        xv4Var.l1 = xe7Var;
        xe7Var.run();
        xv4Var.Q = m;
        xv4Var.show();
        yaf.c = new WeakReference(xv4Var);
        yaf.d = str;
        return xv4Var;
    }

    public static int[] c(int i) {
        int c = w41.c(a[i % 19][1]);
        int[] iArr = c < 0 ? null : new int[]{w41.b[c], w41.c[c], w41.d[c], w41.e[c]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
