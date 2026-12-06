// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class px5 extends be9 {
    public final /* synthetic */ vx5 c;

    public px5(vx5 vx5Var) {
        this.c = vx5Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        vx5 vx5Var = this.c;
        if (vx5Var.c2 == null) {
            return (TLObject) vx5Var.U1.get(i - vx5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) vx5Var.d2.get(i - vx5Var.O1);
        boolean D = ai3.D(dialog.id);
        int i2 = vx5Var.a;
        return D ? qh7.s1(i2).X1(Long.valueOf(dialog.id)) : qh7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // ie9
    public final int b() {
        return this.c.S1;
    }

    @Override // ie9
    public final int d(int i) {
        vx5 vx5Var = this.c;
        if (i == vx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= vx5Var.O1 && i < vx5Var.P1) {
            return 3;
        }
        if (i == vx5Var.R1) {
            return 4;
        }
        return i == vx5Var.Q1 ? 5 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            jh5 jh5Var = (jh5) view;
            TLObject E = E(i);
            Object object = jh5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            vx5 vx5Var = this.c;
            jh5Var.e(E, null, null, i != vx5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                qm6 qm6Var = vx5Var.J1;
                if (qm6Var == null || qm6Var.h(j2) < 0) {
                    jh5Var.c(vx5Var.V1.h(j2) >= 0, j == j2);
                    jh5Var.setCheckBoxEnabled(true);
                } else {
                    jh5Var.c(true, false);
                    jh5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            vx5 vx5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        zn6 zn6Var = new zn6(context, null);
                        zn6Var.b(R.drawable.msg_link, 7, fg6.M0(2131742984, null), true);
                        int i3 = svb.n5;
                        zn6Var.a(i3, i3);
                        view2 = zn6Var;
                    } else {
                        xg5 xg5Var = new xg5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        xg5Var.setLayoutParams(new qe9(-1, -1));
                        xg5Var.e.setVisibility(8);
                        ow3 ow3Var = vx5Var.c2;
                        hxa hxaVar = xg5Var.d;
                        if (ow3Var != null) {
                            hxaVar.setText(fg6.M0(2131750684, null));
                        } else {
                            hxaVar.setText(fg6.M0(2131747902, null));
                        }
                        xg5Var.setAnimateLayoutChange(true);
                        view2 = xg5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new md9(view2);
            }
            view = new jh5(context, 1, 0, vx5Var.c2 != null);
        } else {
            view = new vb((byte) 17, context, this);
        }
        view2 = view;
        return new md9(view2);
    }
}
