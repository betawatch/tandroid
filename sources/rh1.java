// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rh1 extends tn9 {
    public final /* synthetic */ yh1 c;

    public rh1(yh1 yh1Var) {
        this.c = yh1Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 4;
    }

    @Override // zn9
    public final int b() {
        yh1 yh1Var = this.c;
        un9 un9Var = yh1Var.b;
        ArrayList arrayList = yh1Var.w;
        if (un9Var != null) {
            ArrayList arrayList2 = un9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                un9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                yh1Var.b.O2.add(Long.valueOf(cn.y2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        yh1 yh1Var = this.c;
        long j = yh1Var.y;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            ((tr5) view).setText(uo6.M0(i == 0 ? j != 0 ? 2131752928 : 2131745054 : 2131743091, null));
            return;
        }
        if (i2 == 2) {
            ((m4c) view).setText(uo6.M0(j != 0 ? 2131752880 : 2131743090, null));
            return;
        }
        if (i2 == 3) {
            yh1Var.n = true;
            sh1 sh1Var = (sh1) view;
            yh1Var.H = sh1Var;
            sh1Var.a.setText(yh1Var.r);
            yh1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) yh1Var.w.get(i - 4);
        uh1 uh1Var = (uh1) view;
        if (tL_username.editable) {
            yh1Var.I = uh1Var;
        } else if (yh1Var.I == uh1Var) {
            yh1Var.I = null;
        }
        uh1Var.a(tL_username, i < b() - 2, false, yh1Var.y);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        yh1 yh1Var = this.c;
        if (i == 0) {
            return new en9(new tr5(yh1Var.getParentActivity()));
        }
        if (i == 1) {
            xh1 xh1Var = new xh1(yh1Var, yh1Var.getParentActivity());
            xh1Var.setTag(-33024);
            return new en9(xh1Var);
        }
        if (i == 2) {
            return new en9(new m4c(yh1Var.getParentActivity()));
        }
        if (i == 3) {
            return new en9(new sh1(yh1Var, yh1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new en9(new qh1(this, yh1Var.getParentActivity(), yh1Var.getResourceProvider()));
    }
}
