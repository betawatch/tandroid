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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class hv4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, k0cVar);
            return;
        }
        ry0 ry0Var = new ry0(1, k0cVar, (Context) activity, false);
        ry0Var.H(p0c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i4 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i4, k0cVar));
        n1c M2 = r1c.M(i4);
        frameLayout.setBackground(I);
        r1c.j(frameLayout, I, M2, null, k0cVar);
        linearLayout.addView(frameLayout, n6f.t(80, 80, 1, 0, 16, 0, 16));
        fd9 fd9Var = new fd9(activity);
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        fd9Var.f(i3, i2, i2, null);
        fd9Var.d();
        fd9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            fd9Var.setScaleX(0.86f);
            fd9Var.setScaleY(0.86f);
        } else {
            fd9Var.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView(fd9Var, n6f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? moc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = wi6.a0(null, null, 2131750429, o40.j("@", str));
            str2 = wi6.a0(null, null, 2131750437, wi6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ho4.x("(", e, ")"));
            f = j47.o(pk7.u1(znc.t0).P2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = wi6.a0(null, null, 2131750467, mh8.g().f("+" + str));
            String a03 = wi6.a0(null, null, 2131750468, wi6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ho4.x("(", e, ")"));
            f = mh8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        fh fhVar = f != null ? new fh(f, i, ry0Var, k0cVar) : null;
        SpannableStringBuilder R2 = bm.R2(str3, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        gp2 gp2Var = new gp2(R.drawable.mini_gram_16, 0);
        gp2Var.d = false;
        gp2Var.F = bm.M(13.0f);
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder K2 = bm.K2(bm.W2(str2), spannableString, "TON");
        ud6 ud6Var = new ud6(activity, null);
        ud6Var.setTypeface(bm.o());
        ud6Var.setGravity(17);
        int i5 = p0c.d5;
        r1c.X(ud6Var, i5, k0cVar);
        r1c.G(ud6Var, p0c.i6, k0cVar);
        ud6Var.setTextSize(1, 16.0f);
        ud6Var.setText(R2);
        linearLayout.addView(ud6Var, n6f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i6 = p0c.Li;
        ShapeDrawable a04 = p0c.a0(M3, M4, p0c.u0(i6, k0cVar));
        n1c M5 = r1c.M(i6);
        frameLayout2.setBackground(a04);
        r1c.j(frameLayout2, a04, M5, null, k0cVar);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout2.addView(mf0Var, n6f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        r1c.X(textView, i5, k0cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(sy3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, n6f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, n6f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        r1c.X(textView2, i5, k0cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(K2);
        linearLayout.addView(textView2, n6f.t(-1, -2, 1, 32, 0, 32, 19));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131750436, null), false, true);
        l61Var.setOnClickListener(new bh3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(l61Var, n6f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            l61 l61Var2 = new l61(k0cVar, activity, true);
            l61Var2.setRoundRadius(24);
            l61Var2.e();
            l61Var2.i(wi6.M0(i == 0 ? 2131750448 : 2131750469, null), false, true);
            l61Var2.setOnClickListener(new bh3(fhVar, ry0Var, (byte) 17));
            linearLayout.addView(l61Var2, n6f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ry0Var.N = linearLayout;
        ry0Var.show();
    }

    public static void b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final k0c k0cVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = znc.t0;
        pk7.u1(i2).m4(tL_collectibleInfo.users, false);
        pk7.u1(i2).f4(tL_collectibleInfo.chats, false);
        if (fpc.c(i2, str)) {
            long e = fpc.e(i2, str);
            if (tL_collectibleInfo.bot_allowed) {
                if (e == 0) {
                    fpc.a(i2, str);
                } else {
                    fpc.b(i2, str, e);
                }
            } else if (e != 0) {
                fpc.f(i2, 5000L, str, 0);
            }
        }
        final cv4 cv4Var = new cv4(1, k0cVar, activity, false);
        cv4Var.h1 = tL_collectibleInfo;
        cv4Var.H(p0c.b5);
        cv4Var.t0 = false;
        LinearLayout k = xu2.k(activity, 1);
        final String o = j47.o(pk7.u1(znc.t0).P2, "/", str, new StringBuilder());
        gv4 gv4Var = new gv4(activity, str, tL_collectibleInfo.backdrop);
        k.addView(gv4Var, n6f.o(-1, xw7.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(p0c.d0(553648127, 1, -1));
        imageView.setContentDescription(wi6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        jl0 jl0Var = new jl0(i2, (Object) str, (Serializable) zArr, (Dialog) cv4Var, (Object) gv4Var, (Object) activity, (Object) k0cVar, (Object) tL_collectibleInfo, (byte) 2);
        jl0Var.run();
        if (!zArr[0]) {
            epc.c(i2, str, cv4Var, jl0Var);
        }
        imageView.setOnClickListener(new yu4(cv4Var, imageView, k0cVar, zArr, i2, str, activity, tL_collectibleInfo));
        gv4Var.addView(imageView, n6f.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        mj0 h = mj0.h();
        long j = tL_collectibleInfo.amount;
        String str2 = tL_collectibleInfo.currency;
        String f = mj0.f(str2, h.g(str2), j, true);
        boolean z = "TON".equals(tL_collectibleInfo.crypto_currency) || "GRAM".equals(tL_collectibleInfo.crypto_currency);
        long j2 = tL_collectibleInfo.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? x8d.f(x8d.d(j2), false) : h.e(j2, tL_collectibleInfo.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new fs4(p0c.t6, k0cVar), length, spannableStringBuilder2.length(), 33);
        }
        vvb vvbVar = new vvb(activity, k0cVar);
        uvb[] uvbVarArr = new uvb[1];
        if (TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = o6b.V0(vvbVar, wi6.M0(2131749997, null), str3, 15.0f, -0.6f, k0cVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), bm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: zu4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    k0c k0cVar2 = k0cVar;
                    cv4 cv4Var2 = cv4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            bm.g(str4);
                            xu2.u(null, 2131742674, new j41(cv4Var2.c, k0cVar2), R.raw.copy, 36);
                            break;
                        default:
                            bm.g(str4);
                            new j41(cv4Var2.c, k0cVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        vvbVar.g(wi6.M0(2131750435, null), wi6.f0(tL_collectibleInfo.purchase_date), uvbVarArr, null);
        uvbVarArr[b].setMinWidth(bm.M(102.33f));
        vvbVar.g(wi6.M0(2131750450, null), spannableStringBuilder, null, null);
        k.addView(vvbVar, n6f.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        ud6 ud6Var = new ud6(activity, k0cVar);
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, p0c.s6, k0cVar);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        k.addView(ud6Var, n6f.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(wi6.M0(2131750448, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: zu4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                k0c k0cVar2 = k0cVar;
                cv4 cv4Var2 = cv4Var;
                String str4 = o;
                switch (b22) {
                    case 0:
                        bm.g(str4);
                        xu2.u(null, 2131742674, new j41(cv4Var2.c, k0cVar2), R.raw.copy, 36);
                        break;
                    default:
                        bm.g(str4);
                        new j41(cv4Var2.c, k0cVar2).k(false).j();
                        break;
                }
            }
        });
        k.addView(l61Var, n6f.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        ef7 ef7Var = new ef7((Object) cv4Var, (Object) gv4Var, i, (Object) ud6Var, (Object) k0cVar, (byte) 14);
        cv4Var.i1 = ef7Var;
        ef7Var.run();
        cv4Var.N = k;
        cv4Var.show();
        Pattern pattern = epc.a;
        epc.c = new WeakReference(cv4Var);
        epc.d = str;
    }

    public static int[] c(int i) {
        int b = we0.b(a[i % 19][1]);
        int[] iArr = b < 0 ? null : new int[]{we0.b[b], we0.c[b], we0.d[b], we0.e[b]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
