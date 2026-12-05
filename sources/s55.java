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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class s55 {
    public static final boolean[] a = new boolean[4];
    public static final r55[] b = new r55[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, qq2 qq2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            qq2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                qq2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                D.M();
            }
            pl.f3(new q55(i, j, j2, i2, qq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, pt0 pt0Var, vz vzVar) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new j55(connectionsManager, twoStepVerificationActivity, eVar, j, pt0Var, vzVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return kh7.s1(i).n4.x0.f;
    }

    public static void d(r55 r55Var) {
        int i = r55Var.a;
        r55[] r55VarArr = b;
        if (r55VarArr[i] != r55Var || r55Var.h) {
            return;
        }
        byte b2 = 0;
        if (System.currentTimeMillis() - r55Var.e > 600000) {
            r55VarArr[i] = null;
            rt7.f(i).k(rt7.C3, new Object[0]);
            return;
        }
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = "";
        tL_payments_getStarsTransactions.limit = 10;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new p55(r55Var, b2));
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(kh7.s1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            no2 no2Var = new no2(i, 0);
            no2Var.c(pl.M(16.0f));
            if (i2 >= 0) {
                no2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(no2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, pt0 pt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = ag6.a0(null, null, 2131749260, c.w(j, false));
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131749261, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, lvb.v6);
        qdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.j(ag6.M0(2131749268, null), new ot0((Object) eVar, j, (Object) pt0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) ag6.M0(2131742363, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) pl.U2(ag6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) pl.U2(ag6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ag6.M0(2131751255, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = ag6.M0(2131751254, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        twoStepVerificationActivity.showDialog(qdVar);
        return true;
    }
}
