// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cf1 extends sb9 {
    public final /* synthetic */ jf1 c;

    public cf1(jf1 jf1Var) {
        this.c = jf1Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 4;
    }

    @Override // bc9
    public final int b() {
        jf1 jf1Var = this.c;
        tb9 tb9Var = jf1Var.b;
        ArrayList arrayList = jf1Var.w;
        if (tb9Var != null) {
            ArrayList arrayList2 = tb9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                tb9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                jf1Var.b.L2.add(Long.valueOf(gl.v2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // bc9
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        jf1 jf1Var = this.c;
        long j = jf1Var.y;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            ((mi5) view).setText(ve6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745218 : 2131743289, null));
            return;
        }
        if (i2 == 2) {
            ((lqb) view).setText(ve6.M0(j != 0 ? 2131752910 : 2131743288, null));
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

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        jf1 jf1Var = this.c;
        if (i == 0) {
            return new db9(new mi5(jf1Var.getParentActivity()));
        }
        if (i == 1) {
            if1 if1Var = new if1(jf1Var, jf1Var.getParentActivity());
            if1Var.setTag(-33024);
            return new db9(if1Var);
        }
        if (i == 2) {
            return new db9(new lqb(jf1Var.getParentActivity()));
        }
        if (i == 3) {
            return new db9(new df1(jf1Var, jf1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new db9(new bf1(this, jf1Var.getParentActivity(), jf1Var.getResourceProvider()));
    }
}
