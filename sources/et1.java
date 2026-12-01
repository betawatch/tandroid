// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class et1 implements yt1 {
    public final /* synthetic */ ov1 a;
    public final /* synthetic */ ov1 b;

    public et1(ov1 ov1Var, ov1 ov1Var2) {
        this.b = ov1Var;
        this.a = ov1Var2;
    }

    @Override // yt1
    public final void b(boolean z, boolean z2) {
        c21 c21Var;
        int i;
        ov1 ov1Var = this.b;
        if (!z) {
            z77 z77Var = (z77) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4));
            if (z77Var == null) {
                z77Var = (z77) ov1Var.G6[0].get(ov1Var.Z4);
            }
            ov1Var.Ic(z77Var);
            return;
        }
        ArrayList arrayList = new ArrayList(ov1Var.V4);
        ArrayList arrayList2 = new ArrayList(ov1Var.X4.values());
        h31 h31Var = null;
        if (z2) {
            i = ((e) ov1Var).currentAccount;
            SharedPreferences sharedPreferences = fg7.s1(i).X3;
            if (ov1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + ov1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + ov1Var.l6, ((Integer) ov1Var.V4.get(0)).intValue()).commit();
            }
            ov1Var.fd(0, true);
        } else {
            ov1Var.getNotificationCenter().k(or7.t0, Long.valueOf(ov1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        h31 h31Var2 = ov1Var.P3;
        if (h31Var2 != null) {
            h31Var2.b();
        }
        ov1Var.Q3 = true;
        int i2 = ov1Var.R3 + 1;
        ov1Var.R3 = i2;
        boolean z3 = ov1Var.x4;
        ov1 ov1Var2 = this.a;
        int b7 = z3 ? ov1Var2.b7() : ov1Var.b7();
        if (!ov1Var.x4) {
            ov1Var2 = ov1Var;
        }
        ArrayList arrayList3 = new ArrayList(ov1Var2.V4);
        haa haaVar = new haa(this, z2, arrayList, arrayList2, b7, i2);
        dt1 dt1Var = new dt1(this, z2, arrayList3, i2);
        mv1 mv1Var = ov1Var.Da;
        if (ov1Var.getParentActivity() == null) {
            dt1Var.run();
        } else {
            if (z2) {
                e31 e31Var = new e31(ov1Var.getParentActivity(), mv1Var);
                e31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                e31Var.b.setText(ue6.M0(2131746941, null));
                e31Var.c.setText(ue6.M0(2131746940, null));
                c21Var = e31Var;
            } else {
                o21 o21Var = new o21(ov1Var.getParentActivity(), mv1Var);
                o21Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                o21Var.b.setText(ue6.G(b7, "MessagesUnpinned", new Object[0]));
                c21Var = o21Var;
            }
            f31 f31Var = new f31(mv1Var, ov1Var.getParentActivity(), true);
            f31Var.b = haaVar;
            f31Var.c = dt1Var;
            c21Var.setButton(f31Var);
            h31Var = h31.g(ov1Var, c21Var, 5000);
        }
        ov1Var.P3 = h31Var;
    }

    @Override // yt1
    public final void h(String str) {
        this.b.sa(str, false);
    }

    @Override // yt1
    public final void m(int i) {
        this.b.K(i, 0, 0, 0, true, true);
    }
}
