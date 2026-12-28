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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bw4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, j8d j8dVar, wie wieVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, j8dVar, wieVar);
            return;
        }
        dz0 dz0Var = new dz0(1, wieVar, (Context) activity, false);
        dz0Var.F(aje.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(80.0f);
        int i4 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i4, wieVar));
        yje M2 = cke.M(i4);
        frameLayout.setBackground(I);
        cke.j(frameLayout, I, M2, null, wieVar);
        linearLayout.addView(frameLayout, nqh.t(80, 80, 1, 0, 16, 0, 16));
        sa9 sa9Var = new sa9(activity);
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        sa9Var.f(i3, i2, i2, null);
        sa9Var.d();
        sa9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            sa9Var.setScaleX(0.86f);
            sa9Var.setScaleY(0.86f);
        } else {
            sa9Var.setTranslationY(nm.M(2.0f));
        }
        frameLayout.addView(sa9Var, nqh.r(-1, -1, 17));
        String r = tLObject instanceof qzc ? n6f.r((qzc) tLObject) : tLObject instanceof tub ? ((tub) tLObject).title : "";
        String e = ck0.h().e(j8dVar.amount, j8dVar.currency);
        String str4 = r;
        String e2 = ck0.h().e(j8dVar.crypto_amount, j8dVar.crypto_currency);
        if (i == 0) {
            String a0 = ki6.a0(null, null, 2131750395, h50.i("@", str));
            str2 = ki6.a0(null, null, 2131750403, ki6.Q(j8dVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ss6.o("(", e, ")"));
            f = ss6.q(gj7.w1(b6f.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = ki6.a0(null, null, 2131750434, sf8.g().f("+" + str));
            String a03 = ki6.a0(null, null, 2131750435, ki6.Q(j8dVar.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ss6.o("(", e, ")"));
            f = sf8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        di diVar = f != null ? new di(f, i, dz0Var, wieVar) : null;
        SpannableStringBuilder S2 = nm.S2(str3, -1, 0, diVar, null);
        SpannableString spannableString = new SpannableString("TON");
        so2 so2Var = new so2(R.drawable.mini_gram_16, 0);
        so2Var.d = false;
        so2Var.I = nm.M(13.0f);
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = nm.L2(nm.X2(str2), spannableString, "TON");
        kd6 kd6Var = new kd6(activity, null);
        kd6Var.setTypeface(nm.o());
        kd6Var.setGravity(17);
        int i5 = aje.d5;
        cke.X(kd6Var, i5, wieVar);
        cke.G(kd6Var, aje.i6, wieVar);
        kd6Var.setTextSize(1, 16.0f);
        kd6Var.setText(S2);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = nm.M(28.0f);
        int M4 = nm.M(28.0f);
        int i6 = aje.Li;
        ShapeDrawable a04 = aje.a0(M3, M4, aje.u0(i6, wieVar));
        yje M5 = cke.M(i6);
        frameLayout2.setBackground(a04);
        cke.j(frameLayout2, a04, M5, null, wieVar);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        cg0Var.g(tLObject, sd0Var);
        frameLayout2.addView(cg0Var, nqh.e(28, 28, 51));
        TextView textView = new TextView(activity);
        cke.X(textView, i5, wieVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(nz3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, nqh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, nqh.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        cke.X(textView2, i5, wieVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, nqh.t(-1, -2, 1, 32, 0, 32, 19));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131750402, null), false, true);
        v61Var.setOnClickListener(new uh3(activity, j8dVar, (byte) 16));
        linearLayout.addView(v61Var, nqh.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (diVar != null) {
            v61 v61Var2 = new v61(wieVar, activity, true);
            v61Var2.setRoundRadius(24);
            v61Var2.e();
            v61Var2.i(ki6.M0(i == 0 ? 2131750414 : 2131750436, null), false, true);
            v61Var2.setOnClickListener(new uh3(diVar, dz0Var, (byte) 17));
            linearLayout.addView(v61Var2, nqh.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        dz0Var.Q = linearLayout;
        dz0Var.show();
    }

    public static wv4 b(Activity activity, String str, j8d j8dVar, final wie wieVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = b6f.w0;
        gj7.w1(i2).q4(j8dVar.users, false);
        gj7.w1(i2).j4(j8dVar.chats, false);
        if (h7f.c(i2, str)) {
            long e = h7f.e(i2, str);
            if (j8dVar.bot_allowed) {
                if (e == 0) {
                    h7f.a(i2, str);
                } else {
                    h7f.b(i2, str, e);
                }
            } else if (e != 0) {
                h7f.f(i2, 5000L, str, 0);
            }
        }
        final wv4 wv4Var = new wv4(1, wieVar, activity, false);
        wv4Var.k1 = j8dVar;
        wv4Var.F(aje.b5);
        wv4Var.w0 = false;
        LinearLayout m = rh4.m(activity, 1);
        final String q = ss6.q(gj7.w1(b6f.w0).S2, "/", str, new StringBuilder());
        aw4 aw4Var = new aw4(activity, str, j8dVar.backdrop);
        m.addView(aw4Var, nqh.o(-1, yv7.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(aje.d0(553648127, 1, -1));
        imageView.setContentDescription(ki6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        am0 am0Var = new am0(i2, (Object) str, (Serializable) zArr, (Dialog) wv4Var, (Object) aw4Var, (Object) activity, (Object) wieVar, (Object) j8dVar, (byte) 2);
        am0Var.run();
        if (!zArr[0]) {
            f7f.c(i2, str, wv4Var, am0Var);
        }
        imageView.setOnClickListener(new sv4(wv4Var, imageView, wieVar, zArr, i2, str, activity, j8dVar));
        aw4Var.addView(imageView, nqh.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ck0 h = ck0.h();
        long j = j8dVar.amount;
        String str2 = j8dVar.currency;
        String f = ck0.f(str2, h.g(str2), j, true);
        boolean z = "TON".equals(j8dVar.crypto_currency) || "GRAM".equals(j8dVar.crypto_currency);
        long j2 = j8dVar.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? gsf.f(gsf.d(j2), false) : h.e(j2, j8dVar.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new at4(aje.t6, wieVar), length, spannableStringBuilder2.length(), 33);
        }
        nee neeVar = new nee(activity, wieVar);
        mee[] meeVarArr = new mee[1];
        if (TextUtils.isEmpty(j8dVar.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = j8dVar.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = c3b.V0(neeVar, ki6.M0(2131749963, null), str3, 15.0f, -0.6f, wieVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), nm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: tv4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    wie wieVar2 = wieVar;
                    wv4 wv4Var2 = wv4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            nm.g(str4);
                            du2.v(null, 2131742646, new u41(wv4Var2.c, wieVar2), R.raw.copy, 36);
                            break;
                        default:
                            nm.g(str4);
                            new u41(wv4Var2.c, wieVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        neeVar.g(ki6.M0(2131750401, null), ki6.f0(j8dVar.purchase_date), meeVarArr, null);
        meeVarArr[b].setMinWidth(nm.M(102.33f));
        neeVar.g(ki6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(neeVar, nqh.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        kd6 kd6Var = new kd6(activity, wieVar);
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setGravity(17);
        cke.X(kd6Var, aje.s6, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        m.addView(kd6Var, nqh.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131750414, null), false, true);
        v61Var.setOnClickListener(new View.OnClickListener() { // from class: tv4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                wie wieVar2 = wieVar;
                wv4 wv4Var2 = wv4Var;
                String str4 = q;
                switch (b22) {
                    case 0:
                        nm.g(str4);
                        du2.v(null, 2131742646, new u41(wv4Var2.c, wieVar2), R.raw.copy, 36);
                        break;
                    default:
                        nm.g(str4);
                        new u41(wv4Var2.c, wieVar2).k(false).j();
                        break;
                }
            }
        });
        m.addView(v61Var, nqh.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        qd7 qd7Var = new qd7((Object) wv4Var, (Object) aw4Var, i, (Object) kd6Var, (Object) wieVar, (byte) 14);
        wv4Var.l1 = qd7Var;
        qd7Var.run();
        wv4Var.Q = m;
        wv4Var.show();
        f7f.c = new WeakReference(wv4Var);
        f7f.d = str;
        return wv4Var;
    }

    public static int[] c(int i) {
        int c = v41.c(a[i % 19][1]);
        int[] iArr = c < 0 ? null : new int[]{v41.b[c], v41.c[c], v41.d[c], v41.e[c]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
