// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class of1 extends t99 {
    public final /* synthetic */ vf1 c;

    public of1(vf1 vf1Var) {
        this.c = vf1Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 4;
    }

    @Override // aa9
    public final int b() {
        vf1 vf1Var = this.c;
        u99 u99Var = vf1Var.b;
        ArrayList arrayList = vf1Var.w;
        if (u99Var != null) {
            ArrayList arrayList2 = u99Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                u99Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                vf1Var.b.L2.add(Long.valueOf(hm.u2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // aa9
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        vf1 vf1Var = this.c;
        long j = vf1Var.y;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            ((fh5) view).setText(nd6.M0(i == 0 ? j != 0 ? 2131752934 : 2131745194 : 2131743265, null));
            return;
        }
        if (i2 == 2) {
            ((job) view).setText(nd6.M0(j != 0 ? 2131752886 : 2131743264, null));
            return;
        }
        if (i2 == 3) {
            vf1Var.n = true;
            pf1 pf1Var = (pf1) view;
            vf1Var.E = pf1Var;
            pf1Var.a.setText(vf1Var.r);
            vf1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) vf1Var.w.get(i - 4);
        rf1 rf1Var = (rf1) view;
        if (tL_username.editable) {
            vf1Var.F = rf1Var;
        } else if (vf1Var.F == rf1Var) {
            vf1Var.F = null;
        }
        rf1Var.a(tL_username, i < b() - 2, false, vf1Var.y);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        vf1 vf1Var = this.c;
        if (i == 0) {
            return new e99(new fh5(vf1Var.getParentActivity()));
        }
        if (i == 1) {
            uf1 uf1Var = new uf1(vf1Var, vf1Var.getParentActivity());
            uf1Var.setTag(-33024);
            return new e99(uf1Var);
        }
        if (i == 2) {
            return new e99(new job(vf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new e99(new pf1(vf1Var, vf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new e99(new nf1(this, vf1Var.getParentActivity(), vf1Var.getResourceProvider()));
    }
}
