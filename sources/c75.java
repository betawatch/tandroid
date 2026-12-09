// default package

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class c75 {
    public static final boolean[] a = new boolean[4];
    public static final b75[] b = new b75[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, zq2 zq2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            zq2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                zq2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                D.M();
            }
            bm.g3(new a75(i, j, j2, i2, zq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, zt0 zt0Var, g00 g00Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new t65(connectionsManager, twoStepVerificationActivity, eVar, j, zt0Var, g00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return xi7.s1(i).n4.x0.f;
    }

    public static void d(b75 b75Var) {
        int i = b75Var.a;
        b75[] b75VarArr = b;
        if (b75VarArr[i] != b75Var || b75Var.h) {
            return;
        }
        byte b2 = 0;
        if (System.currentTimeMillis() - b75Var.e > 600000) {
            b75VarArr[i] = null;
            dv7.f(i).k(dv7.C3, new Object[0]);
            return;
        }
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = "";
        tL_payments_getStarsTransactions.limit = 10;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new z65(b75Var, b2));
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(xi7.s1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            wo2 wo2Var = new wo2(i, 0);
            wo2Var.c(bm.M(16.0f));
            if (i2 >= 0) {
                wo2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(wo2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, zt0 zt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = kh6.a0(null, null, 2131749252, c.w(j, false));
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749253, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, nwb.v6);
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131749260, null), new yt0((Object) eVar, j, (Object) zt0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || !(str.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) kh6.M0(2131742355, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) bm.V2(kh6.M0(2131751258, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) bm.V2(kh6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) kh6.M0(2131751256, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = kh6.M0(2131751255, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        twoStepVerificationActivity.showDialog(deVar);
        return true;
    }
}
