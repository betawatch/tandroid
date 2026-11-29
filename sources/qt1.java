// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qt1 implements ju1 {
    public final /* synthetic */ zv1 a;
    public final /* synthetic */ zv1 b;

    public qt1(zv1 zv1Var, zv1 zv1Var2) {
        this.b = zv1Var;
        this.a = zv1Var2;
    }

    @Override // ju1
    public final void E(boolean z, boolean z2) {
        q21 q21Var;
        int i;
        zv1 zv1Var = this.b;
        if (!z) {
            s67 s67Var = (s67) zv1Var.X4.get(Integer.valueOf(zv1Var.Z4));
            if (s67Var == null) {
                s67Var = (s67) zv1Var.G6[0].get(zv1Var.Z4);
            }
            zv1Var.Kc(s67Var);
            return;
        }
        ArrayList arrayList = new ArrayList(zv1Var.V4);
        ArrayList arrayList2 = new ArrayList(zv1Var.X4.values());
        v31 v31Var = null;
        if (z2) {
            i = ((e) zv1Var).currentAccount;
            SharedPreferences sharedPreferences = ye7.t1(i).X3;
            if (zv1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + zv1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + zv1Var.l6, ((Integer) zv1Var.V4.get(0)).intValue()).commit();
            }
            zv1Var.hd(0, true);
        } else {
            zv1Var.getNotificationCenter().k(op7.t0, Long.valueOf(zv1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        v31 v31Var2 = zv1Var.P3;
        if (v31Var2 != null) {
            v31Var2.b();
        }
        zv1Var.Q3 = true;
        int i2 = zv1Var.R3 + 1;
        zv1Var.R3 = i2;
        boolean z3 = zv1Var.x4;
        zv1 zv1Var2 = this.a;
        int c7 = z3 ? zv1Var2.c7() : zv1Var.c7();
        if (!zv1Var.x4) {
            zv1Var2 = zv1Var;
        }
        ArrayList arrayList3 = new ArrayList(zv1Var2.V4);
        d8a d8aVar = new d8a(this, z2, arrayList, arrayList2, c7, i2);
        pt1 pt1Var = new pt1(this, z2, arrayList3, i2);
        xv1 xv1Var = zv1Var.Ca;
        if (zv1Var.getParentActivity() == null) {
            pt1Var.run();
        } else {
            if (z2) {
                s31 s31Var = new s31(zv1Var.getParentActivity(), xv1Var);
                s31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                s31Var.b.setText(nd6.M0(2131746919, null));
                s31Var.c.setText(nd6.M0(2131746918, null));
                q21Var = s31Var;
            } else {
                c31 c31Var = new c31(zv1Var.getParentActivity(), xv1Var);
                c31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                c31Var.b.setText(nd6.G(c7, "MessagesUnpinned", new Object[0]));
                q21Var = c31Var;
            }
            t31 t31Var = new t31(xv1Var, zv1Var.getParentActivity(), true);
            t31Var.b = d8aVar;
            t31Var.c = pt1Var;
            q21Var.setButton(t31Var);
            v31Var = v31.g(zv1Var, q21Var, 5000);
        }
        zv1Var.P3 = v31Var;
    }

    @Override // ju1
    public final void N(String str) {
        this.b.ta(str, false);
    }

    @Override // ju1
    public final void a0(int i) {
        this.b.J(i, 0, 0, 0, true, true);
    }
}
