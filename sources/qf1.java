// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qf1 extends lc9 {
    public final /* synthetic */ xf1 c;

    public qf1(xf1 xf1Var) {
        this.c = xf1Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 4;
    }

    @Override // sc9
    public final int b() {
        xf1 xf1Var = this.c;
        mc9 mc9Var = xf1Var.b;
        ArrayList arrayList = xf1Var.w;
        if (mc9Var != null) {
            ArrayList arrayList2 = mc9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                mc9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xf1Var.b.L2.add(Long.valueOf(pl.w2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        return i != b() - 1 ? 4 : 2;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        xf1 xf1Var = this.c;
        long j = xf1Var.y;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            ((hj5) view).setText(qf6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745210 : 2131743280, null));
            return;
        }
        if (i2 == 2) {
            ((grb) view).setText(qf6.M0(j != 0 ? 2131752910 : 2131743279, null));
            return;
        }
        if (i2 == 3) {
            xf1Var.n = true;
            rf1 rf1Var = (rf1) view;
            xf1Var.E = rf1Var;
            rf1Var.a.setText(xf1Var.r);
            xf1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) xf1Var.w.get(i - 4);
        tf1 tf1Var = (tf1) view;
        if (tL_username.editable) {
            xf1Var.F = tf1Var;
        } else if (xf1Var.F == tf1Var) {
            xf1Var.F = null;
        }
        tf1Var.a(tL_username, i < b() - 2, false, xf1Var.y);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        xf1 xf1Var = this.c;
        if (i == 0) {
            return new wb9(new hj5(xf1Var.getParentActivity()));
        }
        if (i == 1) {
            wf1 wf1Var = new wf1(xf1Var, xf1Var.getParentActivity());
            wf1Var.setTag(-33024);
            return new wb9(wf1Var);
        }
        if (i == 2) {
            return new wb9(new grb(xf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new wb9(new rf1(xf1Var, xf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new wb9(new pf1(this, xf1Var.getParentActivity(), xf1Var.getResourceProvider()));
    }
}
