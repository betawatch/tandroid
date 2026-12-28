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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class k95 {
    public static final boolean[] a = new boolean[4];
    public static final j95[] b = new j95[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, vq2 vq2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            vq2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                vq2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                F.O();
            }
            nm.i3(new te7(i, j, j2, i2, vq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, iu0 iu0Var, v00 v00Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        eld eldVar = new eld();
        eldVar.password = y2cVar != null ? y2cVar : new x2c();
        eldVar.period = 60;
        connectionsManager.sendRequest(eldVar, new d95(connectionsManager, twoStepVerificationActivity, eVar, j, iu0Var, v00Var, currentAccount, y2cVar));
    }

    public static boolean c(int i) {
        return gj7.w1(i).r4.C0.f;
    }

    public static void d(j95 j95Var) {
        int i = j95Var.a;
        j95[] j95VarArr = b;
        if (j95VarArr[i] != j95Var || j95Var.h) {
            return;
        }
        if (System.currentTimeMillis() - j95Var.e > 600000) {
            j95VarArr[i] = null;
            yv7.f(i).k(yv7.F3, new Object[0]);
        } else {
            n6e n6eVar = new n6e();
            n6eVar.ton = true;
            n6eVar.peer = new y5c();
            n6eVar.offset = "";
            n6eVar.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(n6eVar, new fg(j95Var, (byte) 27));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(gj7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            so2 so2Var = new so2(i, 0);
            so2Var.c(nm.M(16.0f));
            if (i2 >= 0) {
                so2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(so2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, iu0 iu0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = ki6.a0(null, null, 2131749156, c.y(j, false));
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, aje.p6);
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131749164, null), new hu0((Object) eVar, j, (Object) iu0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) ki6.M0(2131742210, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) nm.X2(ki6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) nm.X2(ki6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ki6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = ki6.M0(2131751220, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = spannableStringBuilder;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        twoStepVerificationActivity.showDialog(zeVar);
        return true;
    }
}
