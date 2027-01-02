// default package

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class u45 {
    public static final boolean[] a = new boolean[4];
    public static final t45[] b = new t45[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, lo2 lo2Var) {
        c F = c.F(i);
        if (F.C() >= j) {
            lo2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                lo2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                F.O();
            }
            pm.i3(new m97(i, j, j2, i2, lo2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, ut0 ut0Var, s00 s00Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        gxd gxdVar = new gxd();
        gxdVar.password = yybVar != null ? yybVar : new xyb();
        gxdVar.period = 60;
        connectionsManager.sendRequest(gxdVar, new n45(connectionsManager, twoStepVerificationActivity, eVar, j, ut0Var, s00Var, currentAccount, yybVar));
    }

    public static boolean c(int i) {
        return rd7.w1(i).r4.D0.f;
    }

    public static void d(t45 t45Var) {
        int i = t45Var.a;
        t45[] t45VarArr = b;
        if (t45VarArr[i] != t45Var || t45Var.h) {
            return;
        }
        if (System.currentTimeMillis() - t45Var.e > 600000) {
            t45VarArr[i] = null;
            jq7.f(i).k(jq7.F3, new Object[0]);
        } else {
            tie tieVar = new tie();
            tieVar.ton = true;
            tieVar.peer = new a3c();
            tieVar.offset = "";
            tieVar.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tieVar, new jg(t45Var, (byte) 27));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(rd7.w1(i).d4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            jm2 jm2Var = new jm2(i, 0);
            jm2Var.c(pm.M(16.0f));
            if (i2 >= 0) {
                jm2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(jm2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, ut0 ut0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = md6.a0(null, null, 2131749156, c.y(j, false));
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131749157, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, eve.p6);
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131749164, null), new tt0((Object) eVar, j, (Object) ut0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(bvb bvbVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (bvbVar == null || (str = bvbVar.text) == null || !(str.startsWith("PASSWORD_TOO_FRESH_") || bvbVar.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) md6.M0(2131742111, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) pm.X2(md6.M0(2131751223, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) pm.X2(md6.M0(2131751222, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) md6.M0(2131751221, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = md6.M0(2131751220, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        twoStepVerificationActivity.showDialog(bfVar);
        return true;
    }
}
