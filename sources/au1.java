// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class au1 implements uu1 {
    public final /* synthetic */ kw1 a;
    public final /* synthetic */ kw1 b;

    public au1(kw1 kw1Var, kw1 kw1Var2) {
        this.b = kw1Var;
        this.a = kw1Var2;
    }

    @Override // uu1
    public final void f(boolean z, boolean z2) {
        z21 z21Var;
        int i;
        kw1 kw1Var = this.b;
        if (!z) {
            pa7 pa7Var = (pa7) kw1Var.X4.get(Integer.valueOf(kw1Var.Z4));
            if (pa7Var == null) {
                pa7Var = (pa7) kw1Var.G6[0].get(kw1Var.Z4);
            }
            kw1Var.Kc(pa7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(kw1Var.V4);
        ArrayList arrayList2 = new ArrayList(kw1Var.X4.values());
        e41 e41Var = null;
        if (z2) {
            i = ((e) kw1Var).currentAccount;
            SharedPreferences sharedPreferences = xi7.s1(i).Z3;
            if (kw1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + kw1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + kw1Var.l6, ((Integer) kw1Var.V4.get(0)).intValue()).commit();
            }
            kw1Var.id(0, true);
        } else {
            kw1Var.getNotificationCenter().k(dv7.v0, Long.valueOf(kw1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        e41 e41Var2 = kw1Var.P3;
        if (e41Var2 != null) {
            e41Var2.b();
        }
        kw1Var.Q3 = true;
        int i2 = kw1Var.R3 + 1;
        kw1Var.R3 = i2;
        boolean z3 = kw1Var.x4;
        kw1 kw1Var2 = this.a;
        int b7 = z3 ? kw1Var2.b7() : kw1Var.b7();
        if (!kw1Var.x4) {
            kw1Var2 = kw1Var;
        }
        ArrayList arrayList3 = new ArrayList(kw1Var2.V4);
        jda jdaVar = new jda(this, z2, arrayList, arrayList2, b7, i2);
        zt1 zt1Var = new zt1(this, z2, arrayList3, i2);
        iw1 iw1Var = kw1Var.Da;
        if (kw1Var.getParentActivity() == null) {
            zt1Var.run();
        } else {
            if (z2) {
                b41 b41Var = new b41(kw1Var.getParentActivity(), iw1Var);
                b41Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                b41Var.b.setText(kh6.M0(2131746890, null));
                b41Var.c.setText(kh6.M0(2131746889, null));
                z21Var = b41Var;
            } else {
                l31 l31Var = new l31(kw1Var.getParentActivity(), iw1Var);
                l31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                l31Var.b.setText(kh6.G(b7, "MessagesUnpinned", new Object[0]));
                z21Var = l31Var;
            }
            c41 c41Var = new c41(iw1Var, kw1Var.getParentActivity(), true);
            c41Var.b = jdaVar;
            c41Var.c = zt1Var;
            z21Var.setButton(c41Var);
            e41Var = e41.g(kw1Var, z21Var, 5000);
        }
        kw1Var.P3 = e41Var;
    }

    @Override // uu1
    public final void k(String str) {
        this.b.sa(str, false);
    }

    @Override // uu1
    public final void p(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
