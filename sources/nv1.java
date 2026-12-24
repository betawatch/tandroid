// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nv1 implements hw1 {
    public final /* synthetic */ yx1 a;
    public final /* synthetic */ yx1 b;

    public nv1(yx1 yx1Var, yx1 yx1Var2) {
        this.b = yx1Var;
        this.a = yx1Var2;
    }

    @Override // hw1
    public final void A(int i) {
        this.b.l(i, 0, true, 0, true, 0);
    }

    @Override // hw1
    public final void m(boolean z, boolean z2) {
        r41 r41Var;
        int i;
        yx1 yx1Var = this.b;
        if (!z) {
            fi7 fi7Var = (fi7) yx1Var.b5.get(Integer.valueOf(yx1Var.d5));
            if (fi7Var == null) {
                fi7Var = (fi7) yx1Var.K6[0].get(yx1Var.d5);
            }
            yx1Var.Vc(fi7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(yx1Var.Z4);
        ArrayList arrayList2 = new ArrayList(yx1Var.b5.values());
        w51 w51Var = null;
        if (z2) {
            i = ((e) yx1Var).currentAccount;
            SharedPreferences sharedPreferences = pq7.v1(i).c4;
            if (yx1Var.Z4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + yx1Var.p6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + yx1Var.p6, ((Integer) yx1Var.Z4.get(0)).intValue()).commit();
            }
            yx1Var.ud(0, true);
        } else {
            yx1Var.getNotificationCenter().k(j38.v0, Long.valueOf(yx1Var.p6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        w51 w51Var2 = yx1Var.T3;
        if (w51Var2 != null) {
            w51Var2.b();
        }
        yx1Var.U3 = true;
        int i2 = yx1Var.V3 + 1;
        yx1Var.V3 = i2;
        boolean z3 = yx1Var.B4;
        yx1 yx1Var2 = this.a;
        int i7 = z3 ? yx1Var2.i7() : yx1Var.i7();
        if (!yx1Var.B4) {
            yx1Var2 = yx1Var;
        }
        ArrayList arrayList3 = new ArrayList(yx1Var2.Z4);
        aoa aoaVar = new aoa(this, z2, arrayList, arrayList2, i7, i2);
        mv1 mv1Var = new mv1(this, z2, arrayList3, i2);
        wx1 wx1Var = yx1Var.Ma;
        if (yx1Var.getParentActivity() == null) {
            mv1Var.run();
        } else {
            if (z2) {
                t51 t51Var = new t51(yx1Var.getParentActivity(), wx1Var);
                t51Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                t51Var.b.setText(xo6.M0(2131746785, null));
                t51Var.c.setText(xo6.M0(2131746784, null));
                r41Var = t51Var;
            } else {
                d51 d51Var = new d51(yx1Var.getParentActivity(), wx1Var);
                d51Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                d51Var.b.setText(xo6.G(i7, "MessagesUnpinned", new Object[0]));
                r41Var = d51Var;
            }
            u51 u51Var = new u51(wx1Var, yx1Var.getParentActivity(), true);
            u51Var.b = aoaVar;
            u51Var.c = mv1Var;
            r41Var.setButton(u51Var);
            w51Var = w51.g(yx1Var, r41Var, 5000);
        }
        yx1Var.T3 = w51Var;
    }

    @Override // hw1
    public final void u(String str) {
        this.b.za(str, false);
    }
}
