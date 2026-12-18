// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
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
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class cz4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, f6cVar);
            return;
        }
        jz0 jz0Var = new jz0(1, f6cVar, (Context) activity, false);
        jz0Var.G(j6c.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cm.M(80.0f);
        int i4 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i4, f6cVar));
        i7c M2 = m7c.M(i4);
        frameLayout.setBackground(H);
        m7c.j(frameLayout, H, M2, null, f6cVar);
        linearLayout.addView(frameLayout, zdf.t(80, 80, 1, 0, 16, 0, 16));
        ei9 ei9Var = new ei9(activity);
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        ei9Var.f(i3, i2, i2, null);
        ei9Var.d();
        ei9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            ei9Var.setScaleX(0.86f);
            ei9Var.setScaleY(0.86f);
        } else {
            ei9Var.setTranslationY(cm.M(2.0f));
        }
        frameLayout.addView(ei9Var, zdf.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? muc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = yj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = yj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = on6.a0(null, null, 2131750442, y40.i("@", str));
            str2 = on6.a0(null, null, 2131750450, on6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ny6.m("(", e, ")"));
            f = ny6.o(ep7.s1(ztc.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = on6.a0(null, null, 2131750471, om8.g().f("+" + str));
            String a03 = on6.a0(null, null, 2131750472, on6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ny6.m("(", e, ")"));
            f = om8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        gh ghVar = f != null ? new gh(f, i, jz0Var, f6cVar) : null;
        SpannableStringBuilder Q2 = cm.Q2(str3, -1, 0, ghVar, null);
        SpannableString spannableString = new SpannableString("TON");
        mq2 mq2Var = new mq2(R.drawable.mini_gram_16, 0);
        mq2Var.d = false;
        mq2Var.I = cm.M(13.0f);
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = cm.J2(cm.V2(str2), spannableString, "TON");
        mi6 mi6Var = new mi6(activity, null);
        mi6Var.setTypeface(cm.o());
        mi6Var.setGravity(17);
        int i5 = j6c.d5;
        m7c.X(mi6Var, i5, f6cVar);
        m7c.G(mi6Var, j6c.i6, f6cVar);
        mi6Var.setTextSize(1, 16.0f);
        mi6Var.setText(Q2);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = cm.M(28.0f);
        int M4 = cm.M(28.0f);
        int i6 = j6c.Li;
        ShapeDrawable Z = j6c.Z(M3, M4, j6c.u0(i6, f6cVar));
        i7c M5 = m7c.M(i6);
        frameLayout2.setBackground(Z);
        m7c.j(frameLayout2, Z, M5, null, f6cVar);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(28.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        xf0Var.g(tLObject, ld0Var);
        frameLayout2.addView(xf0Var, zdf.e(28, 28, 51));
        TextView textView = new TextView(activity);
        m7c.X(textView, i5, f6cVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(m14.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, zdf.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, zdf.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        m7c.X(textView2, i5, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, zdf.t(-1, -2, 1, 32, 0, 32, 19));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        f71Var.i(on6.M0(2131750449, null), false, true);
        f71Var.setOnClickListener(new tj3(activity, tL_collectibleInfo, (byte) 17));
        linearLayout.addView(f71Var, zdf.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (ghVar != null) {
            f71 f71Var2 = new f71(f6cVar, activity, true);
            f71Var2.setRoundRadius(24);
            f71Var2.e();
            f71Var2.i(on6.M0(i == 0 ? 2131750461 : 2131750473, null), false, true);
            f71Var2.setOnClickListener(new tj3(ghVar, jz0Var, (byte) 16));
            linearLayout.addView(f71Var2, zdf.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        jz0Var.Q = linearLayout;
        jz0Var.show();
    }

    public static jz0 b(final Context context, final String str, final TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        jz0 jz0Var;
        TL_wallet.nftItem nftitem;
        boolean z;
        p1c[] p1cVarArr;
        int i;
        String str2;
        final int i2 = ztc.w0;
        ep7.s1(i2).k4(tL_collectibleInfo.users, false);
        ep7.s1(i2).d4(tL_collectibleInfo.chats, false);
        jz0 jz0Var2 = new jz0(1, f6cVar, context, false);
        jz0Var2.G(j6c.b5);
        jz0Var2.w0 = false;
        LinearLayout k = le9.k(context, 1);
        String o = ny6.o(ep7.s1(ztc.w0).S2, "/", str, new StringBuilder());
        bz4 bz4Var = new bz4(context, str, tL_collectibleInfo.backdrop);
        k.addView(bz4Var, zdf.o(-1, v18.b3));
        final ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(j6c.c0(553648127, 1, -1));
        imageView.setContentDescription(on6.M0(2131754834, null));
        Pattern pattern = bvc.a;
        boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet || bvc.e(i2, str) != null;
        TL_wallet.nftItem e = bvc.e(i2, str);
        if (e != null) {
            hm4 hm4Var = new hm4(jz0Var2, e, (byte) 18);
            jz0Var = jz0Var2;
            nftitem = e;
            uy4 uy4Var = new uy4(context, i2, jz0Var, str, tL_collectibleInfo, f6cVar, (byte) 1);
            vy4 vy4Var = new vy4(context, tL_collectibleInfo, (byte) 1);
            LinearLayout linearLayout = new LinearLayout(bz4Var.getContext());
            linearLayout.setOrientation(0);
            z = true;
            boolean z3 = false;
            int[] iArr = {R.drawable.filled_gift_transfer, R.drawable.filled_user_transfer, R.drawable.filled_gift_sell_on};
            String[] strArr = {on6.M0(2131742414, null), on6.M0(2131750469, null), on6.M0(2131742518, null)};
            Runnable[] runnableArr = {hm4Var, uy4Var, vy4Var};
            bz4Var.w = new je9[3];
            int i3 = 0;
            while (true) {
                je9[] je9VarArr = bz4Var.w;
                if (i3 >= je9VarArr.length) {
                    break;
                }
                Runnable runnable = runnableArr[i3];
                String[] strArr2 = strArr;
                je9VarArr[i3] = new je9(bz4Var.getContext());
                bz4Var.w[i3].a(iArr[i3], strArr2[i3], z3);
                je9 je9Var = bz4Var.w[i3];
                je9Var.b = 11.0f;
                ((TextView) je9Var.d).setTranslationY(cm.M(-1.0f));
                je9 je9Var2 = bz4Var.w[i3];
                int[] iArr2 = bz4Var.L;
                je9Var2.setBackground(j6c.W(lq2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                bz4Var.w[i3].setOnClickListener(new lq3(runnable, (byte) 4));
                nkf.b(bz4Var.w[i3], 0.075f, 1.5f);
                LinearLayout.LayoutParams p = zdf.p(0, 56, 1.0f, v18.D1);
                p.rightMargin = i3 != bz4Var.w.length + (-1) ? cm.M(7.33f) : 0;
                linearLayout.addView(bz4Var.w[i3], p);
                i3++;
                strArr = strArr2;
                z3 = false;
            }
            bz4Var.addView(linearLayout, zdf.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
            bz4Var.x = 9.67f;
            bz4Var.b();
            bz4Var.getLayoutParams().height = cm.M(268.0f);
        } else {
            jz0Var = jz0Var2;
            nftitem = e;
            z = true;
        }
        final jz0 jz0Var3 = jz0Var;
        final boolean z4 = z2;
        final TL_wallet.nftItem nftitem2 = nftitem;
        final f6c f6cVar2 = f6cVar;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: wy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jz0 jz0Var4 = jz0.this;
                az0 az0Var = jz0Var4.c;
                f6c f6cVar3 = f6cVar2;
                ImageView imageView2 = imageView;
                y56 I = y56.I(az0Var, f6cVar3, imageView2);
                boolean z5 = z4 && nftitem2 == null;
                String M0 = on6.M0(2131750469, null);
                Context context2 = context;
                int i4 = i2;
                String str3 = str;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo2 = tL_collectibleInfo;
                I.l(R.drawable.menu_transfer, M0, new uy4(context2, i4, jz0Var4, str3, tL_collectibleInfo2, f6cVar3, (byte) 0), z5);
                I.b(R.drawable.msg_openin, on6.M0(2131750441, null), new vy4(context2, tL_collectibleInfo2, (byte) 0), false);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                jz0Var4.v0(imageView2, I, true);
            }
        });
        bz4Var.addView(imageView, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        yj0 h = yj0.h();
        long j = tL_collectibleInfo.amount;
        String str3 = tL_collectibleInfo.currency;
        String f = yj0.f(str3, h.g(str3), j, z);
        boolean z5 = "TON".equals(tL_collectibleInfo.crypto_currency) || "GRAM".equals(tL_collectibleInfo.crypto_currency);
        long j2 = tL_collectibleInfo.crypto_amount;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z5 ? yfd.f(yfd.d(j2), false) : h.e(j2, tL_collectibleInfo.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder.setSpan(new bw4(j6c.t6, f6cVar2), length, spannableStringBuilder.length(), 33);
        }
        q1c q1cVar = new q1c(context, f6cVar2);
        p1c[] p1cVarArr2 = new p1c[1];
        if (TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            p1cVarArr = p1cVarArr2;
            i = i2;
            str2 = o;
        } else {
            final String str4 = tL_collectibleInfo.owner_address;
            p1cVarArr = p1cVarArr2;
            TableRow T0 = pcb.T0(q1cVar, on6.M0(2131750010, null), str4, 15.0f, -0.6f, f6cVar);
            f6cVar2 = f6cVar;
            View childAt = T0.getChildAt(0);
            i = i2;
            str2 = o;
            childAt.setPadding(childAt.getPaddingLeft(), cm.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            final byte b = 0;
            T0.setOnClickListener(new View.OnClickListener() { // from class: xy4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    f6c f6cVar3 = f6cVar2;
                    jz0 jz0Var4 = jz0Var3;
                    String str5 = str4;
                    switch (b2) {
                        case 0:
                            cm.g(str5);
                            xv2.v(null, 2131742719, new d51(jz0Var4.c, f6cVar3), R.raw.copy, 36);
                            break;
                        default:
                            cm.g(str5);
                            new d51(jz0Var4.c, f6cVar3).k(false).j();
                            break;
                    }
                }
            });
        }
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer != null) {
            long n = gl3.n(peer);
            ju juVar = new ju((Object) jz0Var3, n, (byte) 16);
            TLObject b2 = ep7.s1(i).b2(n);
            String k2 = b2 instanceof TLRPC.User ? muc.k((TLRPC.User) b2, true) : b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : "";
            LinearLayout linearLayout2 = new LinearLayout(bz4Var.getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            GradientDrawable gradientDrawable = new GradientDrawable();
            bz4Var.r = gradientDrawable;
            gradientDrawable.setCornerRadius(cm.M(10.0f));
            GradientDrawable gradientDrawable2 = bz4Var.r;
            int[] iArr3 = bz4Var.L;
            String str5 = k2;
            gradientDrawable2.setColor(lq2.f(0.25f, iArr3[1], iArr3[2]));
            linearLayout2.setBackground(bz4Var.r);
            linearLayout2.setOnClickListener(new kk3(juVar, (byte) 22));
            xf0 xf0Var = new xf0(bz4Var.getContext());
            xf0Var.setRoundRadius(cm.M(8.0f));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.k(b2);
            xf0Var.g(b2, ld0Var);
            linearLayout2.addView(xf0Var, zdf.s(16, 16, 16, 3.33f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(bz4Var.getContext());
            textView.setTextColor(-1);
            textView.setTextSize(1, 11.0f);
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setText(m14.m(cm.V2(on6.a0(null, null, 2131750464, str5)), textView.getPaint().getFontMetricsInt(), false, null, 0));
            textView.setTranslationY(-cm.M(1.0f));
            linearLayout2.addView(textView, zdf.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
            bz4Var.addView(linearLayout2, zdf.d(-2, 20.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f));
            bz4Var.s = linearLayout2;
            bz4Var.b();
        }
        q1cVar.g(on6.M0(2131750448, null), on6.f0(tL_collectibleInfo.purchase_date), p1cVarArr, null);
        p1cVarArr[0].setMinWidth(cm.M(102.33f));
        q1cVar.g(on6.M0(2131750463, null), spannableStringBuilder, null, null);
        k.addView(q1cVar, zdf.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        boolean z6 = tL_collectibleInfo.is_assigned_to_my_wallet;
        if (z6) {
            mi6 mi6Var = new mi6(context, f6cVar2);
            mi6Var.setTextSize(1, 12.0f);
            mi6Var.setGravity(17);
            m7c.X(mi6Var, j6c.s6, f6cVar2);
            m7c.G(mi6Var, j6c.D6, f6cVar2);
            mi6Var.setText(cm.G2(cm.Q2(on6.M0(tL_collectibleInfo.assigned_to == null ? 2131750456 : 2131750470, null), -1, 0, new wy0(jz0Var3, (byte) 4), f6cVar2), true));
            k.addView(mi6Var, zdf.k(14.0f, 12.0f, 14.0f, 0.0f, -1, -2));
        }
        final byte b3 = 1;
        f71 f2 = cyb.f(24, f6cVar2, context, true);
        f2.i(on6.M0(2131750461, null), false, true);
        final String str6 = str2;
        f2.setOnClickListener(new View.OnClickListener() { // from class: xy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                f6c f6cVar3 = f6cVar2;
                jz0 jz0Var4 = jz0Var3;
                String str52 = str6;
                switch (b22) {
                    case 0:
                        cm.g(str52);
                        xv2.v(null, 2131742719, new d51(jz0Var4.c, f6cVar3), R.raw.copy, 36);
                        break;
                    default:
                        cm.g(str52);
                        new d51(jz0Var4.c, f6cVar3).k(false).j();
                        break;
                }
            }
        });
        k.addView(f2, zdf.k(14.0f, z6 ? 16.0f : 14.0f, 14.0f, 8.0f, -1, 48));
        jz0Var3.Q = k;
        jz0Var3.show();
        return jz0Var3;
    }

    public static int[] c(int i) {
        int b = hf0.b(a[i % 19][1]);
        int[] iArr = b < 0 ? null : new int[]{hf0.b[b], hf0.c[b], hf0.d[b], hf0.e[b]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
