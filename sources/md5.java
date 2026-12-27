// default package

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class md5 {
    public static final boolean[] a = new boolean[4];
    public static final ld5[] b = new ld5[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, jt2 jt2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            jt2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                jt2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                F.O();
            }
            an.i3(new il7(i, j, j2, i2, jt2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity, iv0 iv0Var, k10 k10Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        rrc rrcVar = new rrc();
        rrcVar.password = w2cVar != null ? w2cVar : new v2c();
        rrcVar.period = 60;
        connectionsManager.sendRequest(rrcVar, new fd5(connectionsManager, twoStepVerificationActivity, eVar, j, iv0Var, k10Var, currentAccount, w2cVar));
    }

    public static boolean c(int i) {
        return wp7.w1(i).r4.C0.f;
    }

    public static void d(ld5 ld5Var) {
        int i = ld5Var.a;
        ld5[] ld5VarArr = b;
        if (ld5VarArr[i] != ld5Var || ld5Var.h) {
            return;
        }
        if (System.currentTimeMillis() - ld5Var.e > 600000) {
            ld5VarArr[i] = null;
            q28.f(i).k(q28.F3, new Object[0]);
        } else {
            fdd fddVar = new fdd();
            fddVar.ton = true;
            fddVar.peer = new TLRPC.TL_inputPeerSelf();
            fddVar.offset = "";
            fddVar.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(fddVar, new sg(ld5Var, (byte) 28));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(wp7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            gr2 gr2Var = new gr2(i, 0);
            gr2Var.c(an.M(16.0f));
            if (i2 >= 0) {
                gr2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(gr2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, iv0 iv0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = oo6.a0(null, null, 2131749156, c.y(j, false));
        df dfVar = alertDialog$Builder.a;
        dfVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, fqd.p6);
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131749164, null), new hv0((Object) eVar, j, (Object) iv0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) oo6.M0(2131742210, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) an.X2(oo6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) an.X2(oo6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) oo6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = oo6.M0(2131751220, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        twoStepVerificationActivity.showDialog(dfVar);
        return true;
    }
}
