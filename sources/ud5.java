// default package

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ud5 {
    public static final boolean[] a = new boolean[4];
    public static final td5[] b = new td5[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, st2 st2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            st2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                st2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                F.O();
            }
            cn.h3(new sd5(i, j, j2, i2, st2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, nv0 nv0Var, m10 m10Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        tLMethod_account_getTmpPassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        tLMethod_account_getTmpPassword.period = 60;
        connectionsManager.sendRequest(tLMethod_account_getTmpPassword, new md5(connectionsManager, twoStepVerificationActivity, eVar, j, nv0Var, m10Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return pq7.v1(i).r4.B0.f;
    }

    public static void d(td5 td5Var) {
        int i = td5Var.a;
        td5[] td5VarArr = b;
        if (td5VarArr[i] != td5Var || td5Var.h) {
            return;
        }
        if (System.currentTimeMillis() - td5Var.e > 600000) {
            td5VarArr[i] = null;
            j38.f(i).k(j38.F3, new Object[0]);
        } else {
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = true;
            tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tLMethod_payments_getStarsTransactions.offset = "";
            tLMethod_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsTransactions, new ug(td5Var, (byte) 28));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(pq7.v1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            pr2 pr2Var = new pr2(i, 0);
            pr2Var.c(cn.M(16.0f));
            if (i2 >= 0) {
                pr2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(pr2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, nv0 nv0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = xo6.a0(null, null, 2131749153, c.y(j, false));
        ef efVar = alertDialog$Builder.a;
        efVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131749154, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, l8c.p6);
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131749161, null), new mv0((Object) eVar, j, (Object) nv0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) xo6.M0(2131742207, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) cn.W2(xo6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) cn.W2(xo6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) xo6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = xo6.M0(2131751220, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = spannableStringBuilder;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        twoStepVerificationActivity.showDialog(efVar);
        return true;
    }
}
