// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fv1 implements zv1 {
    public final /* synthetic */ qx1 a;
    public final /* synthetic */ qx1 b;

    public fv1(qx1 qx1Var, qx1 qx1Var2) {
        this.b = qx1Var;
        this.a = qx1Var2;
    }

    @Override // zv1
    public final void l(boolean z, boolean z2) {
        k41 k41Var;
        int i;
        qx1 qx1Var = this.b;
        if (!z) {
            hh7 hh7Var = (hh7) qx1Var.c5.get(Integer.valueOf(qx1Var.e5));
            if (hh7Var == null) {
                hh7Var = (hh7) qx1Var.L6[0].get(qx1Var.e5);
            }
            qx1Var.Zc(hh7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(qx1Var.a5);
        ArrayList arrayList2 = new ArrayList(qx1Var.c5.values());
        p51 p51Var = null;
        if (z2) {
            i = ((e) qx1Var).currentAccount;
            SharedPreferences sharedPreferences = wp7.w1(i).c4;
            if (qx1Var.a5.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + qx1Var.q6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + qx1Var.q6, ((Integer) qx1Var.a5.get(0)).intValue()).commit();
            }
            qx1Var.zd(0, true);
        } else {
            qx1Var.getNotificationCenter().k(q28.v0, Long.valueOf(qx1Var.q6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        p51 p51Var2 = qx1Var.T3;
        if (p51Var2 != null) {
            p51Var2.b();
        }
        qx1Var.U3 = true;
        int i2 = qx1Var.V3 + 1;
        qx1Var.V3 = i2;
        boolean z3 = qx1Var.B4;
        qx1 qx1Var2 = this.a;
        int l7 = z3 ? qx1Var2.l7() : qx1Var.l7();
        if (!qx1Var.B4) {
            qx1Var2 = qx1Var;
        }
        ArrayList arrayList3 = new ArrayList(qx1Var2.a5);
        tma tmaVar = new tma(this, z2, arrayList, arrayList2, l7, i2);
        ev1 ev1Var = new ev1(this, z2, arrayList3, i2);
        ox1 ox1Var = qx1Var.Na;
        if (qx1Var.getParentActivity() == null) {
            ev1Var.run();
        } else {
            if (z2) {
                m51 m51Var = new m51(qx1Var.getParentActivity(), ox1Var);
                m51Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                m51Var.b.setText(oo6.M0(2131746788, null));
                m51Var.c.setText(oo6.M0(2131746787, null));
                k41Var = m51Var;
            } else {
                w41 w41Var = new w41(qx1Var.getParentActivity(), ox1Var);
                w41Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                w41Var.b.setText(oo6.G(l7, "MessagesUnpinned", new Object[0]));
                k41Var = w41Var;
            }
            n51 n51Var = new n51(ox1Var, qx1Var.getParentActivity(), true);
            n51Var.b = tmaVar;
            n51Var.c = ev1Var;
            k41Var.setButton(n51Var);
            p51Var = p51.g(qx1Var, k41Var, 5000);
        }
        qx1Var.T3 = p51Var;
    }

    @Override // zv1
    public final void m(String str) {
        this.b.Da(str, false);
    }

    @Override // zv1
    public final void n(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }
}
