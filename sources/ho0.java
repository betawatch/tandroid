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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class ho0 {
    public static void a(de deVar, boolean z) {
        hza hzaVar = deVar.f;
        if (hzaVar != null) {
            hzaVar.setTextSize(1, 20.0f);
        }
        tx3 tx3Var = deVar.n;
        if (tx3Var != null) {
            tx3Var.setTextSize(1, 14.0f);
        }
        tx3 tx3Var2 = deVar.n;
        if (tx3Var2 != null) {
            tx3Var2.setLineSpacing(bm.M(2.5f), 1.0f);
        }
        if (z) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) deVar.u0.getLayoutParams()).topMargin = bm.M(-14.0f);
    }

    public static String b(xa7 xa7Var) {
        if (xa7Var == null) {
            return "";
        }
        String Z0 = xa7Var.Z0();
        if (Z0 != null) {
            return Z0;
        }
        TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(-xa7.C1(xa7Var.k.peer_id)));
        return M0 != null ? M0.title : "";
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, rxb rxbVar, Runnable runnable) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            return;
        }
        if (!str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
            j(frameLayout.getContext(), tL_error);
            return;
        }
        String format = fi6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
        SpannableStringBuilder Q2 = bm.Q2(fi6.M0(2131749433, "GiftPremiumActivateErrorText"), vxb.pj, 0, runnable, null);
        new m41(frameLayout, rxbVar).I(R.raw.chats_infotip, fi6.M0(2131749432, null), bm.J2(Q2, bm.V2("**" + format + "**"), "%1$s")).j();
        try {
            frameLayout.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, rxb rxbVar) {
        int i;
        String str2;
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = fi6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = fi6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = fi6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = fi6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        String M0 = fi6.M0(2131753481, "BoostingGiveAwayAbout");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.K(z ? "BoostingStarsGiveawayHowItWorksText" : "BoostingStarsGiveawayHowItWorksTextGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, z ? "BoostingGiveawayHowItWorksText" : "BoostingGiveawayHowItWorksTextGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str4;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = fi6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i3 = i;
            String G3 = fi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i3]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[i3] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (!tL_payments_giveawayInfo.participating) {
            String str5 = tL_payments_giveawayInfo.disallowed_country;
            if (str5 != null && !str5.isEmpty()) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131753389, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                a37.s(null, null, z ? 2131753391 : 2131753390, new Object[]{M02 != null ? M02.title : ""}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                a37.s("BoostingGiveawayNotEligible", null, 2131753392, new Object[]{fi6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                a37.s("BoostingGiveawayTakePart", null, 2131753353, new Object[]{str, str2}, spannableStringBuilder);
            }
        } else if (z2) {
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
        } else {
            a37.s("BoostingGiveawayParticipant", null, 2131753388, new Object[]{str}, spannableStringBuilder);
        }
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(fi6.M0(2131747473, "OK"), new gja((byte) 3));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, rxb rxbVar) {
        String str2;
        int i;
        String M0;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = fi6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = fi6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = fi6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = fi6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        String M02 = fi6.M0(2131753465, "BoostingGiveawayEnd");
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 1;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.K(z ? "BoostingStarsGiveawayHowItWorksTextEnd" : "BoostingStarsGiveawayHowItWorksTextEndGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, z ? "BoostingGiveawayHowItWorksTextEnd" : "BoostingGiveawayHowItWorksTextEndGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[i] = str4;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = fi6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = fi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i2, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i3 = tL_payments_giveawayInfoResults.activated_count;
        if (i3 > 0) {
            spannableStringBuilder.append((CharSequence) bm.V2(fi6.G(i3, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = fi6.M0(2131753470, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i4 = vxb.j7;
            xyb.X(textView, i4, rxbVar);
            ShapeDrawable Z = vxb.Z(bm.M(10.0f), bm.M(10.0f), vxb.p1(0.1f, vxb.u0(i4, rxbVar)));
            tyb K = xyb.K(0.1f, i4);
            textView.setBackground(Z);
            xyb.j(textView, Z, K, null, rxbVar);
            textView.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            deVar.c = textView;
            deVar.U = spannableStringBuilder;
            alertDialog$Builder.j(fi6.M0(2131752000, "Close"), new gja((byte) 3));
            a(alertDialog$Builder.o(), true);
            return;
        }
        deVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = fi6.M0(2131753344, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(fi6.M0(2131753346, "BoostingGiveawayViewPrize"), new mh0(tL_payments_giveawayInfoResults, (byte) 7));
            }
            alertDialog$Builder.g(fi6.M0(2131752000, "Close"), new gja((byte) 3));
        } else {
            M0 = fi6.M0(2131753345, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(fi6.M0(2131752000, "Close"), new gja((byte) 3));
        }
        tx3 tx3Var = new tx3(activity);
        ov7.i(tx3Var);
        xyb.X(tx3Var, vxb.d5, rxbVar);
        tx3Var.setTextSize(1, 14.0f);
        tx3Var.setGravity(17);
        tx3Var.setText(M0);
        int M = bm.M(8.0f);
        int M2 = bm.M(8.0f);
        int i5 = vxb.hi;
        ShapeDrawable Z2 = vxb.Z(M, M2, vxb.u0(i5, rxbVar));
        tyb M3 = xyb.M(i5);
        tx3Var.setBackground(Z2);
        xyb.j(tx3Var, Z2, M3, null, rxbVar);
        tx3Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(9.0f));
        deVar.d = tx3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        bm.g3(new fh(m41.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = fi6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = fi6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = fi6.G(i2, "Hours", new Object[0]);
            } else {
                str = fi6.G(i2, "Hours", new Object[0]) + " " + fi6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = fi6.M0(2131752540, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(fi6.a0("CantBoostTooOftenDescription", null, 2131752539, str));
        alertDialog$Builder.j(fi6.M0(2131747473, null), new ao0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder V2;
        byte b = 0;
        if (j == wkc.h(wkc.t0).n) {
            V2 = bm.V2(fi6.M0(2131753485, null));
        } else {
            boolean y = ri3.y(j);
            int i = wkc.t0;
            V2 = y ? bm.V2(fi6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, ij7.s1(i).M0(Long.valueOf(-j)).title)) : bm.V2(fi6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, klc.k(ij7.s1(i).X1(Long.valueOf(j)), true)));
        }
        bm.g3(new xn0(V2, b), 450L);
    }

    public static void i(long j, vy0 vy0Var) {
        TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M02 = fi6.M0(2131753325, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = bm.V2(fi6.G(xo0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(fi6.M0(2131749436, "GiftPremium"), new co0(vy0Var));
        alertDialog$Builder.j(fi6.M0(2131752000, "Close"), new gja((byte) 3));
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
