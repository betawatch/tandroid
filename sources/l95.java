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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class l95 {
    public static final boolean[] a = new boolean[4];
    public static final k95[] b = new k95[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, wq2 wq2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            wq2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                wq2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                F.O();
            }
            nm.i3(new ag7(i, j, j2, i2, wq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity, iu0 iu0Var, v00 v00Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        znd zndVar = new znd();
        zndVar.password = p5cVar != null ? p5cVar : new o5c();
        zndVar.period = 60;
        connectionsManager.sendRequest(zndVar, new e95(connectionsManager, twoStepVerificationActivity, eVar, j, iu0Var, v00Var, currentAccount, p5cVar));
    }

    public static boolean c(int i) {
        return mk7.w1(i).r4.D0.f;
    }

    public static void d(k95 k95Var) {
        int i = k95Var.a;
        k95[] k95VarArr = b;
        if (k95VarArr[i] != k95Var || k95Var.h) {
            return;
        }
        if (System.currentTimeMillis() - k95Var.e > 600000) {
            k95VarArr[i] = null;
            ex7.f(i).k(ex7.F3, new Object[0]);
        } else {
            k9e k9eVar = new k9e();
            k9eVar.ton = true;
            k9eVar.peer = new p8c();
            k9eVar.offset = "";
            k9eVar.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(k9eVar, new fg(k95Var, (byte) 27));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(mk7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            to2 to2Var = new to2(i, 0);
            to2Var.c(nm.M(16.0f));
            if (i2 >= 0) {
                to2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(to2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, iu0 iu0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = fj6.a0(null, null, 2131749156, c.y(j, false));
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, yle.p6);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131749164, null), new hu0((Object) eVar, j, (Object) iu0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) fj6.M0(2131742175, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) nm.X2(fj6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) nm.X2(fj6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) fj6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = fj6.M0(2131751220, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        twoStepVerificationActivity.showDialog(zeVar);
        return true;
    }
}
