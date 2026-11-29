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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class r35 {
    public static final boolean[] a = new boolean[4];
    public static final q35[] b = new q35[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, fq2 fq2Var) {
        c C = c.C(i);
        if (C.z() >= j) {
            fq2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                fq2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                C.J();
            }
            hm.d3(new p35(i, j, j2, i2, fq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, rt0 rt0Var, vz vzVar) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new i35(connectionsManager, twoStepVerificationActivity, eVar, j, rt0Var, vzVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return ye7.t1(i).m4.v0.f;
    }

    public static void d(q35 q35Var) {
        int i = q35Var.a;
        q35[] q35VarArr = b;
        if (q35VarArr[i] != q35Var || q35Var.h) {
            return;
        }
        byte b2 = 0;
        if (System.currentTimeMillis() - q35Var.e > 600000) {
            q35VarArr[i] = null;
            op7.f(i).k(op7.A3, new Object[0]);
            return;
        }
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = "";
        tL_payments_getStarsTransactions.limit = 10;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new o35(q35Var, b2));
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(ye7.t1(i).Y3.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            do2 do2Var = new do2(i, 0);
            do2Var.c(hm.L(16.0f));
            if (i2 >= 0) {
                do2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(do2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, rt0 rt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = nd6.a0(null, null, 2131749236, c.w(j, false));
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749237, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, brb.v6);
        ieVar.U = spannableStringBuilder;
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131749244, null), new qt0((Object) eVar, j, (Object) rt0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) nd6.M0(2131742463, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) hm.S2(nd6.M0(2131751233, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) hm.S2(nd6.M0(2131751232, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) nd6.M0(2131751231, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = nd6.M0(2131751230, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = spannableStringBuilder;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        twoStepVerificationActivity.showDialog(ieVar);
        return true;
    }
}
