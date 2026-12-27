// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class tp0 {
    public static void a(df dfVar, boolean z) {
        y7b y7bVar = dfVar.f;
        if (y7bVar != null) {
            y7bVar.setTextSize(1, 20.0f);
        }
        s14 s14Var = dfVar.n;
        if (s14Var != null) {
            s14Var.setTextSize(1, 14.0f);
        }
        s14 s14Var2 = dfVar.n;
        if (s14Var2 != null) {
            s14Var2.setLineSpacing(an.M(2.5f), 1.0f);
        }
        if (z) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) dfVar.x0.getLayoutParams()).topMargin = an.M(-14.0f);
    }

    public static String b(hh7 hh7Var) {
        if (hh7Var == null) {
            return "";
        }
        String c1 = hh7Var.c1();
        if (c1 != null) {
            return c1;
        }
        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-hh7.F1(hh7Var.k.peer_id)));
        return O0 != null ? O0.title : "";
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, bqd bqdVar, Runnable runnable) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            return;
        }
        if (!str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
            j(frameLayout.getContext(), tL_error);
            return;
        }
        String format = oo6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
        SpannableStringBuilder S2 = an.S2(oo6.M0(2131749366, "GiftPremiumActivateErrorText"), fqd.pj, 0, runnable, null);
        new w51(frameLayout, bqdVar).I(R.raw.chats_infotip, oo6.M0(2131749365, null), an.L2(S2, an.X2("**" + format + "**"), "%1$s")).j();
        try {
            frameLayout.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, bqd bqdVar) {
        int i;
        String str2;
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = oo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = oo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = oo6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = oo6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, activity);
        String M0 = oo6.M0(2131753449, "BoostingGiveAwayAbout");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.K(z ? "BoostingStarsGiveawayHowItWorksText" : "BoostingStarsGiveawayHowItWorksTextGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, z ? "BoostingGiveawayHowItWorksText" : "BoostingGiveawayHowItWorksTextGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str4;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = oo6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i3 = i;
            String G3 = oo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i3]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[i3] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i2, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (!tL_payments_giveawayInfo.participating) {
            String str5 = tL_payments_giveawayInfo.disallowed_country;
            if (str5 != null && !str5.isEmpty()) {
                spannableStringBuilder.append((CharSequence) an.X2(oo6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                cz6.u(null, null, z ? 2131753359 : 2131753358, new Object[]{O0 != null ? O0.title : ""}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                cz6.u("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{oo6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) an.X2(oo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                cz6.u("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        } else if (z2) {
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
        } else {
            cz6.u("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
        }
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(oo6.M0(2131747396, "OK"), new pfa((byte) 8));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, bqd bqdVar) {
        String str2;
        int i;
        int i2;
        String M0;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = oo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = oo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = oo6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = oo6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, activity);
        String M02 = oo6.M0(2131753433, "BoostingGiveawayEnd");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.K(z ? "BoostingStarsGiveawayHowItWorksTextEnd" : "BoostingStarsGiveawayHowItWorksTextEndGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, z ? "BoostingGiveawayHowItWorksTextEnd" : "BoostingGiveawayHowItWorksTextEndGroup", str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str4;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = oo6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = oo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) an.X2(oo6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = oo6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(an.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = fqd.j7;
            hrd.X(textView, i5, bqdVar);
            ShapeDrawable a0 = fqd.a0(an.M(10.0f), an.M(10.0f), fqd.q1(0.1f, fqd.u0(i5, bqdVar)));
            drd K = hrd.K(0.1f, i5);
            textView.setBackground(a0);
            hrd.j(textView, a0, K, null, bqdVar);
            textView.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
            dfVar.c = textView;
            dfVar.X = spannableStringBuilder;
            alertDialog$Builder.j(oo6.M0(2131751964, "Close"), new pfa((byte) 8));
            a(alertDialog$Builder.o(), true);
            return;
        }
        dfVar.X = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = oo6.M0(2131753312, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(oo6.M0(2131753314, "BoostingGiveawayViewPrize"), new tg0(tL_payments_giveawayInfoResults, (byte) 9));
            }
            alertDialog$Builder.g(oo6.M0(2131751964, "Close"), new pfa((byte) 8));
        } else {
            M0 = oo6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(oo6.M0(2131751964, "Close"), new pfa((byte) 8));
        }
        s14 s14Var = new s14(activity);
        q28.i(s14Var);
        hrd.X(s14Var, fqd.d5, bqdVar);
        s14Var.setTextSize(1, 14.0f);
        s14Var.setGravity(17);
        s14Var.setText(M0);
        int M = an.M(8.0f);
        int M2 = an.M(8.0f);
        int i6 = fqd.hi;
        ShapeDrawable a02 = fqd.a0(M, M2, fqd.u0(i6, bqdVar));
        drd M3 = hrd.M(i6);
        s14Var.setBackground(a02);
        hrd.j(s14Var, a02, M3, null, bqdVar);
        s14Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(9.0f));
        dfVar.d = s14Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        an.i3(new fi(w51.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = oo6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = oo6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = oo6.G(i2, "Hours", new Object[0]);
            } else {
                str = oo6.G(i2, "Hours", new Object[0]) + " " + oo6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = oo6.M0(2131752508, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(oo6.M0(2131747396, null), new lo0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder X2;
        byte b = 0;
        if (j == aee.h(aee.w0).n) {
            X2 = an.X2(oo6.M0(2131753453, null));
        } else {
            boolean y = cm3.y(j);
            int i = aee.w0;
            X2 = y ? an.X2(oo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, wp7.w1(i).O0(Long.valueOf(-j)).title)) : an.X2(oo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, nee.k(wp7.w1(i).b2(Long.valueOf(j)), true)));
        }
        an.i3(new kp0(X2, b), 450L);
    }

    public static void i(long j, d01 d01Var) {
        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = oo6.M0(2131753293, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.G(jq0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(oo6.M0(2131749369, "GiftPremium"), new op0(d01Var));
        alertDialog$Builder.j(oo6.M0(2131751964, "Close"), new pfa((byte) 8));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context, tL_error.text, 1).show();
    }
}
