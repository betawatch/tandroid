// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cf1 extends tb9 {
    public final /* synthetic */ jf1 c;

    public cf1(jf1 jf1Var) {
        this.c = jf1Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 4;
    }

    @Override // cc9
    public final int b() {
        jf1 jf1Var = this.c;
        ub9 ub9Var = jf1Var.b;
        ArrayList arrayList = jf1Var.w;
        if (ub9Var != null) {
            ArrayList arrayList2 = ub9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ub9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                jf1Var.b.L2.add(Long.valueOf(gl.v2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // cc9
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

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        jf1 jf1Var = this.c;
        long j = jf1Var.y;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            ((li5) view).setText(ue6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745213 : 2131743284, null));
            return;
        }
        if (i2 == 2) {
            ((nqb) view).setText(ue6.M0(j != 0 ? 2131752910 : 2131743283, null));
            return;
        }
        if (i2 == 3) {
            jf1Var.n = true;
            df1 df1Var = (df1) view;
            jf1Var.E = df1Var;
            df1Var.a.setText(jf1Var.r);
            jf1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) jf1Var.w.get(i - 4);
        ff1 ff1Var = (ff1) view;
        if (tL_username.editable) {
            jf1Var.F = ff1Var;
        } else if (jf1Var.F == ff1Var) {
            jf1Var.F = null;
        }
        ff1Var.a(tL_username, i < b() - 2, false, jf1Var.y);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        jf1 jf1Var = this.c;
        if (i == 0) {
            return new eb9(new li5(jf1Var.getParentActivity()));
        }
        if (i == 1) {
            if1 if1Var = new if1(jf1Var, jf1Var.getParentActivity());
            if1Var.setTag(-33024);
            return new eb9(if1Var);
        }
        if (i == 2) {
            return new eb9(new nqb(jf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new eb9(new df1(jf1Var, jf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new eb9(new bf1(this, jf1Var.getParentActivity(), jf1Var.getResourceProvider()));
    }
}
