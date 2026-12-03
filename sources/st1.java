// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class st1 implements mu1 {
    public final /* synthetic */ cw1 a;
    public final /* synthetic */ cw1 b;

    public st1(cw1 cw1Var, cw1 cw1Var2) {
        this.b = cw1Var;
        this.a = cw1Var2;
    }

    @Override // mu1
    public final void b(boolean z, boolean z2) {
        p21 p21Var;
        int i;
        cw1 cw1Var = this.b;
        if (!z) {
            u87 u87Var = (u87) cw1Var.X4.get(Integer.valueOf(cw1Var.Z4));
            if (u87Var == null) {
                u87Var = (u87) cw1Var.G6[0].get(cw1Var.Z4);
            }
            cw1Var.Ic(u87Var);
            return;
        }
        ArrayList arrayList = new ArrayList(cw1Var.V4);
        ArrayList arrayList2 = new ArrayList(cw1Var.X4.values());
        u31 u31Var = null;
        if (z2) {
            i = ((e) cw1Var).currentAccount;
            SharedPreferences sharedPreferences = ah7.s1(i).Z3;
            if (cw1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + cw1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + cw1Var.l6, ((Integer) cw1Var.V4.get(0)).intValue()).commit();
            }
            cw1Var.gd(0, true);
        } else {
            cw1Var.getNotificationCenter().k(es7.t0, Long.valueOf(cw1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        u31 u31Var2 = cw1Var.P3;
        if (u31Var2 != null) {
            u31Var2.b();
        }
        cw1Var.Q3 = true;
        int i2 = cw1Var.R3 + 1;
        cw1Var.R3 = i2;
        boolean z3 = cw1Var.x4;
        cw1 cw1Var2 = this.a;
        int b7 = z3 ? cw1Var2.b7() : cw1Var.b7();
        if (!cw1Var.x4) {
            cw1Var2 = cw1Var;
        }
        ArrayList arrayList3 = new ArrayList(cw1Var2.V4);
        waa waaVar = new waa(this, z2, arrayList, arrayList2, b7, i2);
        rt1 rt1Var = new rt1(this, z2, arrayList3, i2);
        aw1 aw1Var = cw1Var.Da;
        if (cw1Var.getParentActivity() == null) {
            rt1Var.run();
        } else {
            if (z2) {
                r31 r31Var = new r31(cw1Var.getParentActivity(), aw1Var);
                r31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                r31Var.b.setText(qf6.M0(2131746938, null));
                r31Var.c.setText(qf6.M0(2131746937, null));
                p21Var = r31Var;
            } else {
                b31 b31Var = new b31(cw1Var.getParentActivity(), aw1Var);
                b31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                b31Var.b.setText(qf6.G(b7, "MessagesUnpinned", new Object[0]));
                p21Var = b31Var;
            }
            s31 s31Var = new s31(aw1Var, cw1Var.getParentActivity(), true);
            s31Var.b = waaVar;
            s31Var.c = rt1Var;
            p21Var.setButton(s31Var);
            u31Var = u31.g(cw1Var, p21Var, 5000);
        }
        cw1Var.P3 = u31Var;
    }

    @Override // mu1
    public final void h(String str) {
        this.b.sa(str, false);
    }

    @Override // mu1
    public final void j(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
