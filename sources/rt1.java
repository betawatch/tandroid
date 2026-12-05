// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rt1 implements lu1 {
    public final /* synthetic */ bw1 a;
    public final /* synthetic */ bw1 b;

    public rt1(bw1 bw1Var, bw1 bw1Var2) {
        this.b = bw1Var;
        this.a = bw1Var2;
    }

    @Override // lu1
    public final void b(boolean z, boolean z2) {
        p21 p21Var;
        int i;
        bw1 bw1Var = this.b;
        if (!z) {
            e97 e97Var = (e97) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4));
            if (e97Var == null) {
                e97Var = (e97) bw1Var.G6[0].get(bw1Var.Z4);
            }
            bw1Var.Jc(e97Var);
            return;
        }
        ArrayList arrayList = new ArrayList(bw1Var.V4);
        ArrayList arrayList2 = new ArrayList(bw1Var.X4.values());
        u31 u31Var = null;
        if (z2) {
            i = ((e) bw1Var).currentAccount;
            SharedPreferences sharedPreferences = kh7.s1(i).Z3;
            if (bw1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + bw1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + bw1Var.l6, ((Integer) bw1Var.V4.get(0)).intValue()).commit();
            }
            bw1Var.hd(0, true);
        } else {
            bw1Var.getNotificationCenter().k(rt7.v0, Long.valueOf(bw1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        u31 u31Var2 = bw1Var.P3;
        if (u31Var2 != null) {
            u31Var2.b();
        }
        bw1Var.Q3 = true;
        int i2 = bw1Var.R3 + 1;
        bw1Var.R3 = i2;
        boolean z3 = bw1Var.x4;
        bw1 bw1Var2 = this.a;
        int b7 = z3 ? bw1Var2.b7() : bw1Var.b7();
        if (!bw1Var.x4) {
            bw1Var2 = bw1Var;
        }
        ArrayList arrayList3 = new ArrayList(bw1Var2.V4);
        eca ecaVar = new eca(this, z2, arrayList, arrayList2, b7, i2);
        qt1 qt1Var = new qt1(this, z2, arrayList3, i2);
        zv1 zv1Var = bw1Var.Da;
        if (bw1Var.getParentActivity() == null) {
            qt1Var.run();
        } else {
            if (z2) {
                r31 r31Var = new r31(bw1Var.getParentActivity(), zv1Var);
                r31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                r31Var.b.setText(ag6.M0(2131746898, null));
                r31Var.c.setText(ag6.M0(2131746897, null));
                p21Var = r31Var;
            } else {
                b31 b31Var = new b31(bw1Var.getParentActivity(), zv1Var);
                b31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                b31Var.b.setText(ag6.G(b7, "MessagesUnpinned", new Object[0]));
                p21Var = b31Var;
            }
            s31 s31Var = new s31(zv1Var, bw1Var.getParentActivity(), true);
            s31Var.b = ecaVar;
            s31Var.c = qt1Var;
            p21Var.setButton(s31Var);
            u31Var = u31.g(bw1Var, p21Var, 5000);
        }
        bw1Var.P3 = u31Var;
    }

    @Override // lu1
    public final void h(String str) {
        this.b.sa(str, false);
    }

    @Override // lu1
    public final void l(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
