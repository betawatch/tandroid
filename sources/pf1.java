// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pf1 extends lc9 {
    public final /* synthetic */ wf1 c;

    public pf1(wf1 wf1Var) {
        this.c = wf1Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 4;
    }

    @Override // sc9
    public final int b() {
        wf1 wf1Var = this.c;
        mc9 mc9Var = wf1Var.b;
        ArrayList arrayList = wf1Var.w;
        if (mc9Var != null) {
            ArrayList arrayList2 = mc9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                mc9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                wf1Var.b.L2.add(Long.valueOf(ol.v2(3, arrayList.size() + 3)));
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
        wf1 wf1Var = this.c;
        long j = wf1Var.y;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            ((gj5) view).setText(pf6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745213 : 2131743283, null));
            return;
        }
        if (i2 == 2) {
            ((grb) view).setText(pf6.M0(j != 0 ? 2131752910 : 2131743282, null));
            return;
        }
        if (i2 == 3) {
            wf1Var.n = true;
            qf1 qf1Var = (qf1) view;
            wf1Var.E = qf1Var;
            qf1Var.a.setText(wf1Var.r);
            wf1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) wf1Var.w.get(i - 4);
        sf1 sf1Var = (sf1) view;
        if (tL_username.editable) {
            wf1Var.F = sf1Var;
        } else if (wf1Var.F == sf1Var) {
            wf1Var.F = null;
        }
        sf1Var.a(tL_username, i < b() - 2, false, wf1Var.y);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        wf1 wf1Var = this.c;
        if (i == 0) {
            return new wb9(new gj5(wf1Var.getParentActivity()));
        }
        if (i == 1) {
            vf1 vf1Var = new vf1(wf1Var, wf1Var.getParentActivity());
            vf1Var.setTag(-33024);
            return new wb9(vf1Var);
        }
        if (i == 2) {
            return new wb9(new grb(wf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new wb9(new qf1(wf1Var, wf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new wb9(new of1(this, wf1Var.getParentActivity(), wf1Var.getResourceProvider()));
    }
}
