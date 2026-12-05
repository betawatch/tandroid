// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pf1 extends sd9 {
    public final /* synthetic */ wf1 c;

    public pf1(wf1 wf1Var) {
        this.c = wf1Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 4;
    }

    @Override // yd9
    public final int b() {
        wf1 wf1Var = this.c;
        td9 td9Var = wf1Var.b;
        ArrayList arrayList = wf1Var.w;
        if (td9Var != null) {
            ArrayList arrayList2 = td9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                td9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                wf1Var.b.L2.add(Long.valueOf(pl.w2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        wf1 wf1Var = this.c;
        long j = wf1Var.y;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            ((pj5) view).setText(ag6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745170 : 2131743238, null));
            return;
        }
        if (i2 == 2) {
            ((tsb) view).setText(ag6.M0(j != 0 ? 2131752910 : 2131743237, null));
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

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        wf1 wf1Var = this.c;
        if (i == 0) {
            return new dd9(new pj5(wf1Var.getParentActivity()));
        }
        if (i == 1) {
            vf1 vf1Var = new vf1(wf1Var, wf1Var.getParentActivity());
            vf1Var.setTag(-33024);
            return new dd9(vf1Var);
        }
        if (i == 2) {
            return new dd9(new tsb(wf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new dd9(new qf1(wf1Var, wf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new dd9(new of1(this, wf1Var.getParentActivity(), wf1Var.getResourceProvider()));
    }
}
