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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class q3h {
    public static void a(bf bfVar, boolean z) {
        coa coaVar = bfVar.f;
        if (coaVar != null) {
            coaVar.setTextSize(1, 20.0f);
        }
        qv3 qv3Var = bfVar.n;
        if (qv3Var != null) {
            qv3Var.setTextSize(1, 14.0f);
        }
        qv3 qv3Var2 = bfVar.n;
        if (qv3Var2 != null) {
            qv3Var2.setLineSpacing(pm.M(2.5f), 1.0f);
        }
        if (z) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) bfVar.x0.getLayoutParams()).topMargin = pm.M(-14.0f);
    }

    public static String b(n57 n57Var) {
        if (n57Var == null) {
            return "";
        }
        String c1 = n57Var.c1();
        if (c1 != null) {
            return c1;
        }
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-n57.G1(n57Var.k.peer_id)));
        return O0 != null ? O0.title : "";
    }

    public static void c(bvb bvbVar, FrameLayout frameLayout, ave aveVar, Runnable runnable) {
        String str;
        if (bvbVar == null || (str = bvbVar.text) == null) {
            return;
        }
        if (!str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
            j(frameLayout.getContext(), bvbVar);
            return;
        }
        String format = md6.D0().n0().format(new Date(Long.parseLong(bvbVar.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
        SpannableStringBuilder S2 = pm.S2(md6.M0(2131749366, "GiftPremiumActivateErrorText"), eve.pj, 0, runnable, null);
        new d41(frameLayout, aveVar).I(R.raw.chats_infotip, md6.M0(2131749365, null), pm.L2(S2, pm.X2("**" + format + "**"), "%1$s")).j();
        try {
            frameLayout.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public static void d(boolean z, String str, kqd kqdVar, sec secVar, Activity activity, ave aveVar) {
        int i;
        String str2;
        int i2 = secVar.quantity;
        String G = md6.G(secVar.months, "BoldMonths", new Object[0]);
        String format = md6.D0().s0().format(new Date(secVar.until_date * 1000));
        String format2 = md6.D0().o0().format(new Date(kqdVar.start_date * 1000));
        String format3 = md6.D0().t0().format(new Date(kqdVar.start_date * 1000));
        boolean z2 = secVar.channels.size() > 1;
        boolean z3 = (secVar.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
        String M0 = md6.M0(2131753449, "BoostingGiveAwayAbout");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.K(z ? "BoostingStarsGiveawayHowItWorksText" : "BoostingStarsGiveawayHowItWorksTextGroup", (int) secVar.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, z ? "BoostingGiveawayHowItWorksText" : "BoostingGiveawayHowItWorksTextGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = secVar.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = secVar.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str4;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (secVar.only_new_subscribers) {
            if (z2) {
                int size = secVar.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = md6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i3 = i;
            String G3 = md6.G(secVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i3]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[i3] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i2, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (!kqdVar.participating) {
            String str5 = kqdVar.disallowed_country;
            if (str5 != null && !str5.isEmpty()) {
                spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (kqdVar.admin_disallowed_chat_id != 0) {
                jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(kqdVar.admin_disallowed_chat_id));
                tm6.w(null, null, z ? 2131753359 : 2131753358, new Object[]{O0 != null ? O0.title : ""}, spannableStringBuilder);
            } else if (kqdVar.joined_too_early_date != 0) {
                tm6.w("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{md6.D0().t0().format(new Date(kqdVar.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) pm.X2(md6.G(secVar.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                tm6.w("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        } else if (z2) {
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(secVar.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
        } else {
            tm6.w("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
        }
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(md6.M0(2131747363, "OK"), new d7a((byte) 7));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, lqd lqdVar, sec secVar, Activity activity, ave aveVar) {
        String str2;
        int i;
        int i2;
        String M0;
        if (secVar.until_date == 0) {
            secVar.until_date = lqdVar.finish_date;
        }
        int i3 = secVar.quantity;
        String G = md6.G(secVar.months, "BoldMonths", new Object[0]);
        String format = md6.D0().s0().format(new Date(secVar.until_date * 1000));
        String format2 = md6.D0().o0().format(new Date(lqdVar.start_date * 1000));
        String format3 = md6.D0().t0().format(new Date(lqdVar.start_date * 1000));
        boolean z2 = secVar.channels.size() > 1;
        boolean z3 = (secVar.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, activity);
        String M02 = md6.M0(2131753433, "BoostingGiveawayEnd");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.K(z ? "BoostingStarsGiveawayHowItWorksTextEnd" : "BoostingStarsGiveawayHowItWorksTextEndGroup", (int) secVar.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, z ? "BoostingGiveawayHowItWorksTextEnd" : "BoostingGiveawayHowItWorksTextEndGroup", str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = secVar.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = secVar.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str4;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (secVar.only_new_subscribers) {
            if (z2) {
                int size = secVar.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = md6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = md6.G(secVar.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = lqdVar.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) pm.X2(md6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (lqdVar.refunded) {
            String M03 = md6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = eve.j7;
            fwe.X(textView, i5, aveVar);
            ShapeDrawable a0 = eve.a0(pm.M(10.0f), pm.M(10.0f), eve.q1(0.1f, eve.u0(i5, aveVar)));
            bwe K = fwe.K(0.1f, i5);
            textView.setBackground(a0);
            fwe.j(textView, a0, K, null, aveVar);
            textView.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
            bfVar.c = textView;
            bfVar.X = spannableStringBuilder;
            alertDialog$Builder.j(md6.M0(2131751964, "Close"), new d7a((byte) 7));
            a(alertDialog$Builder.o(), true);
            return;
        }
        bfVar.X = spannableStringBuilder;
        if (lqdVar.winner) {
            M0 = md6.M0(2131753312, null);
            if ((lqdVar.flags & 16) == 0) {
                alertDialog$Builder.j(md6.M0(2131753314, "BoostingGiveawayViewPrize"), new tf0(lqdVar, (byte) 9));
            }
            alertDialog$Builder.g(md6.M0(2131751964, "Close"), new d7a((byte) 7));
        } else {
            M0 = md6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(md6.M0(2131751964, "Close"), new d7a((byte) 7));
        }
        qv3 qv3Var = new qv3(activity);
        jq7.i(qv3Var);
        fwe.X(qv3Var, eve.d5, aveVar);
        qv3Var.setTextSize(1, 14.0f);
        qv3Var.setGravity(17);
        qv3Var.setText(M0);
        int M = pm.M(8.0f);
        int M2 = pm.M(8.0f);
        int i6 = eve.hi;
        ShapeDrawable a02 = eve.a0(M, M2, eve.u0(i6, aveVar));
        bwe M3 = fwe.M(i6);
        qv3Var.setBackground(a02);
        fwe.j(qv3Var, a02, M3, null, aveVar);
        qv3Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(9.0f));
        bfVar.d = qv3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, jlb jlbVar, boolean z) {
        if (eVar == null) {
            return;
        }
        pm.i3(new hi(d41.b0(eVar), z, jlbVar, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = md6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = md6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = md6.G(i2, "Hours", new Object[0]);
            } else {
                str = md6.G(i2, "Hours", new Object[0]) + " " + md6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = md6.M0(2131752508, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(md6.M0(2131747363, null), new gn0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder X2;
        byte b = 0;
        if (j == yhf.h(yhf.w0).n) {
            X2 = pm.X2(md6.M0(2131753453, null));
        } else {
            boolean y = pth.y(j);
            int i = yhf.w0;
            X2 = y ? pm.X2(md6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, rd7.w1(i).O0(Long.valueOf(-j)).title)) : pm.X2(md6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, hif.k(rd7.w1(i).b2(Long.valueOf(j)), true)));
        }
        pm.i3(new fo0(X2, b), 450L);
    }

    public static void i(long j, ny0 ny0Var) {
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = md6.M0(2131753293, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.G(cp0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(md6.M0(2131749369, "GiftPremium"), new jo0(ny0Var));
        alertDialog$Builder.j(md6.M0(2131751964, "Close"), new d7a((byte) 7));
        alertDialog$Builder.o();
    }

    public static void j(Context context, bvb bvbVar) {
        String str;
        if (bvbVar == null || (str = bvbVar.text) == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context, bvbVar.text, 1).show();
    }
}
