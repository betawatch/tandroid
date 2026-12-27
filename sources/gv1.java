// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gv1 implements aw1 {
    public final /* synthetic */ rx1 a;
    public final /* synthetic */ rx1 b;

    public gv1(rx1 rx1Var, rx1 rx1Var2) {
        this.b = rx1Var;
        this.a = rx1Var2;
    }

    @Override // aw1
    public final void l(boolean z, boolean z2) {
        l41 l41Var;
        int i;
        rx1 rx1Var = this.b;
        if (!z) {
            vh7 vh7Var = (vh7) rx1Var.c5.get(Integer.valueOf(rx1Var.e5));
            if (vh7Var == null) {
                vh7Var = (vh7) rx1Var.L6[0].get(rx1Var.e5);
            }
            rx1Var.Zc(vh7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(rx1Var.a5);
        ArrayList arrayList2 = new ArrayList(rx1Var.c5.values());
        q51 q51Var = null;
        if (z2) {
            i = ((e) rx1Var).currentAccount;
            SharedPreferences sharedPreferences = kq7.w1(i).c4;
            if (rx1Var.a5.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + rx1Var.q6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + rx1Var.q6, ((Integer) rx1Var.a5.get(0)).intValue()).commit();
            }
            rx1Var.zd(0, true);
        } else {
            rx1Var.getNotificationCenter().k(e38.v0, Long.valueOf(rx1Var.q6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        q51 q51Var2 = rx1Var.T3;
        if (q51Var2 != null) {
            q51Var2.b();
        }
        rx1Var.U3 = true;
        int i2 = rx1Var.V3 + 1;
        rx1Var.V3 = i2;
        boolean z3 = rx1Var.B4;
        rx1 rx1Var2 = this.a;
        int l7 = z3 ? rx1Var2.l7() : rx1Var.l7();
        if (!rx1Var.B4) {
            rx1Var2 = rx1Var;
        }
        ArrayList arrayList3 = new ArrayList(rx1Var2.a5);
        sna snaVar = new sna(this, z2, arrayList, arrayList2, l7, i2);
        fv1 fv1Var = new fv1(this, z2, arrayList3, i2);
        px1 px1Var = rx1Var.Na;
        if (rx1Var.getParentActivity() == null) {
            fv1Var.run();
        } else {
            if (z2) {
                n51 n51Var = new n51(rx1Var.getParentActivity(), px1Var);
                n51Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                n51Var.b.setText(qo6.M0(2131746788, null));
                n51Var.c.setText(qo6.M0(2131746787, null));
                l41Var = n51Var;
            } else {
                x41 x41Var = new x41(rx1Var.getParentActivity(), px1Var);
                x41Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                x41Var.b.setText(qo6.G(l7, "MessagesUnpinned", new Object[0]));
                l41Var = x41Var;
            }
            o51 o51Var = new o51(px1Var, rx1Var.getParentActivity(), true);
            o51Var.b = snaVar;
            o51Var.c = fv1Var;
            l41Var.setButton(o51Var);
            q51Var = q51.g(rx1Var, l41Var, 5000);
        }
        rx1Var.T3 = q51Var;
    }

    @Override // aw1
    public final void m(String str) {
        this.b.Da(str, false);
    }

    @Override // aw1
    public final void n(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }
}
