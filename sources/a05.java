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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class a05 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, bqd bqdVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        if (i == 0) {
            b(activity, str, tL_collectibleInfo, bqdVar);
            return;
        }
        d01 d01Var = new d01(1, bqdVar, (Context) activity, false);
        d01Var.G(fqd.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(80.0f);
        int i4 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i4, bqdVar));
        drd M2 = hrd.M(i4);
        frameLayout.setBackground(I);
        hrd.j(frameLayout, I, M2, null, bqdVar);
        linearLayout.addView(frameLayout, hyg.t(80, 80, 1, 0, 16, 0, 16));
        ti9 ti9Var = new ti9(activity);
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        ti9Var.f(i3, i2, i2, null);
        ti9Var.d();
        ti9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            ti9Var.setScaleX(0.86f);
            ti9Var.setScaleY(0.86f);
        } else {
            ti9Var.setTranslationY(an.M(2.0f));
        }
        frameLayout.addView(ti9Var, hyg.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? nee.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = vk0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = vk0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = oo6.a0(null, null, 2131750395, w50.i("@", str));
            str2 = oo6.a0(null, null, 2131750403, oo6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : cz6.n("(", e, ")"));
            f = cz6.p(wp7.w1(aee.w0).S2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = oo6.a0(null, null, 2131750434, wm8.g().f("+" + str));
            String a03 = oo6.a0(null, null, 2131750435, oo6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : cz6.n("(", e, ")"));
            f = wm8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        fi fiVar = f != null ? new fi(f, i, d01Var, bqdVar) : null;
        SpannableStringBuilder S2 = an.S2(str3, -1, 0, fiVar, null);
        SpannableString spannableString = new SpannableString("TON");
        gr2 gr2Var = new gr2(R.drawable.mini_gram_16, 0);
        gr2Var.d = false;
        gr2Var.I = an.M(13.0f);
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder L2 = an.L2(an.X2(str2), spannableString, "TON");
        nj6 nj6Var = new nj6(activity, null);
        nj6Var.setTypeface(an.o());
        nj6Var.setGravity(17);
        int i5 = fqd.d5;
        hrd.X(nj6Var, i5, bqdVar);
        hrd.G(nj6Var, fqd.i6, bqdVar);
        nj6Var.setTextSize(1, 16.0f);
        nj6Var.setText(S2);
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = an.M(28.0f);
        int M4 = an.M(28.0f);
        int i6 = fqd.Li;
        ShapeDrawable a04 = fqd.a0(M3, M4, fqd.u0(i6, bqdVar));
        drd M5 = hrd.M(i6);
        frameLayout2.setBackground(a04);
        hrd.j(frameLayout2, a04, M5, null, bqdVar);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        vg0Var.g(tLObject, je0Var);
        frameLayout2.addView(vg0Var, hyg.e(28, 28, 51));
        TextView textView = new TextView(activity);
        hrd.X(textView, i5, bqdVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(o24.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, hyg.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, hyg.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        hrd.X(textView2, i5, bqdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(L2);
        linearLayout.addView(textView2, hyg.t(-1, -2, 1, 32, 0, 32, 19));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        y71Var.i(oo6.M0(2131750402, null), false, true);
        y71Var.setOnClickListener(new pk3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(y71Var, hyg.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fiVar != null) {
            y71 y71Var2 = new y71(bqdVar, activity, true);
            y71Var2.setRoundRadius(24);
            y71Var2.e();
            y71Var2.i(oo6.M0(i == 0 ? 2131750414 : 2131750436, null), false, true);
            y71Var2.setOnClickListener(new pk3(fiVar, d01Var, (byte) 17));
            linearLayout.addView(y71Var2, hyg.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        d01Var.Q = linearLayout;
        d01Var.show();
    }

    public static vz4 b(Activity activity, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, final bqd bqdVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        final byte b;
        int i2 = aee.w0;
        wp7.w1(i2).q4(tL_collectibleInfo.users, false);
        wp7.w1(i2).j4(tL_collectibleInfo.chats, false);
        if (ife.c(i2, str)) {
            long e = ife.e(i2, str);
            if (tL_collectibleInfo.bot_allowed) {
                if (e == 0) {
                    ife.a(i2, str);
                } else {
                    ife.b(i2, str, e);
                }
            } else if (e != 0) {
                ife.f(i2, 5000L, str, 0);
            }
        }
        final vz4 vz4Var = new vz4(1, bqdVar, activity, false);
        vz4Var.k1 = tL_collectibleInfo;
        vz4Var.G(fqd.b5);
        vz4Var.w0 = false;
        LinearLayout m = jl4.m(activity, 1);
        final String p = cz6.p(wp7.w1(aee.w0).S2, "/", str, new StringBuilder());
        zz4 zz4Var = new zz4(activity, str, tL_collectibleInfo.backdrop);
        m.addView(zz4Var, hyg.o(-1, q28.b3));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(fqd.d0(553648127, 1, -1));
        imageView.setContentDescription(oo6.M0(2131754834, null));
        boolean[] zArr = new boolean[1];
        wm0 wm0Var = new wm0(i2, (Object) str, (Serializable) zArr, (Dialog) vz4Var, (Object) zz4Var, (Object) activity, (Object) bqdVar, (Object) tL_collectibleInfo, (byte) 2);
        wm0Var.run();
        if (!zArr[0]) {
            gfe.c(i2, str, vz4Var, wm0Var);
        }
        imageView.setOnClickListener(new rz4(vz4Var, imageView, bqdVar, zArr, i2, str, activity, tL_collectibleInfo));
        zz4Var.addView(imageView, hyg.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        vk0 h = vk0.h();
        long j = tL_collectibleInfo.amount;
        String str2 = tL_collectibleInfo.currency;
        String f = vk0.f(str2, h.g(str2), j, true);
        boolean z = "TON".equals(tL_collectibleInfo.crypto_currency) || "GRAM".equals(tL_collectibleInfo.crypto_currency);
        long j2 = tL_collectibleInfo.crypto_amount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z ? f0f.f(f0f.d(j2), false) : h.e(j2, tL_collectibleInfo.crypto_currency));
        if (!TextUtils.isEmpty(f)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append((CharSequence) f);
            spannableStringBuilder2.setSpan(new yw4(fqd.t6, bqdVar), length, spannableStringBuilder2.length(), 33);
        }
        nld nldVar = new nld(activity, bqdVar);
        mld[] mldVarArr = new mld[1];
        if (TextUtils.isEmpty(tL_collectibleInfo.owner_address)) {
            spannableStringBuilder = spannableStringBuilder2;
            i = i2;
            b = 0;
        } else {
            final String str3 = tL_collectibleInfo.owner_address;
            spannableStringBuilder = spannableStringBuilder2;
            TableRow V0 = hdb.V0(nldVar, oo6.M0(2131749963, null), str3, 15.0f, -0.6f, bqdVar);
            View childAt = V0.getChildAt(0);
            i = i2;
            childAt.setPadding(childAt.getPaddingLeft(), an.M(1.0f) + childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom());
            b = 0;
            V0.setOnClickListener(new View.OnClickListener() { // from class: sz4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    bqd bqdVar2 = bqdVar;
                    vz4 vz4Var2 = vz4Var;
                    String str4 = str3;
                    switch (b2) {
                        case 0:
                            an.g(str4);
                            rw2.v(null, 2131742646, new w51(vz4Var2.c, bqdVar2), R.raw.copy, 36);
                            break;
                        default:
                            an.g(str4);
                            new w51(vz4Var2.c, bqdVar2).k(false).j();
                            break;
                    }
                }
            });
        }
        nldVar.g(oo6.M0(2131750401, null), oo6.f0(tL_collectibleInfo.purchase_date), mldVarArr, null);
        mldVarArr[b].setMinWidth(an.M(102.33f));
        nldVar.g(oo6.M0(2131750416, null), spannableStringBuilder, null, null);
        m.addView(nldVar, hyg.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
        nj6 nj6Var = new nj6(activity, bqdVar);
        nj6Var.setTextSize(1, 12.0f);
        nj6Var.setGravity(17);
        hrd.X(nj6Var, fqd.s6, bqdVar);
        hrd.G(nj6Var, fqd.D6, bqdVar);
        m.addView(nj6Var, hyg.k(14.0f, 12.0f, 14.0f, 2.0f, -1, -2));
        final byte b2 = 1;
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        y71Var.i(oo6.M0(2131750414, null), false, true);
        y71Var.setOnClickListener(new View.OnClickListener() { // from class: sz4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                bqd bqdVar2 = bqdVar;
                vz4 vz4Var2 = vz4Var;
                String str4 = p;
                switch (b22) {
                    case 0:
                        an.g(str4);
                        rw2.v(null, 2131742646, new w51(vz4Var2.c, bqdVar2), R.raw.copy, 36);
                        break;
                    default:
                        an.g(str4);
                        new w51(vz4Var2.c, bqdVar2).k(false).j();
                        break;
                }
            }
        });
        m.addView(y71Var, hyg.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
        ek7 ek7Var = new ek7((Object) vz4Var, (Object) zz4Var, i, (Object) nj6Var, (Object) bqdVar, (byte) 14);
        vz4Var.l1 = ek7Var;
        ek7Var.run();
        vz4Var.Q = m;
        vz4Var.show();
        Pattern pattern = gfe.a;
        gfe.c = new WeakReference(vz4Var);
        gfe.d = str;
        return vz4Var;
    }

    public static int[] c(int i) {
        int c = x51.c(a[i % 19][1]);
        int[] iArr = c < 0 ? null : new int[]{x51.b[c], x51.c[c], x51.d[c], x51.e[c]};
        return iArr != null ? iArr : new int[]{-8614926, -10788903, -12960344, -2301697};
    }
}
