// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nz5 extends zf9 {
    public final /* synthetic */ uz5 c;

    public nz5(uz5 uz5Var) {
        this.c = uz5Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        uz5 uz5Var = this.c;
        if (uz5Var.c2 == null) {
            return (TLObject) uz5Var.U1.get(i - uz5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) uz5Var.d2.get(i - uz5Var.O1);
        boolean D = ri3.D(dialog.id);
        int i2 = uz5Var.a;
        return D ? ij7.s1(i2).X1(Long.valueOf(dialog.id)) : ij7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // fg9
    public final int b() {
        return this.c.S1;
    }

    @Override // fg9
    public final int d(int i) {
        uz5 uz5Var = this.c;
        if (i == uz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= uz5Var.O1 && i < uz5Var.P1) {
            return 3;
        }
        if (i == uz5Var.R1) {
            return 4;
        }
        return i == uz5Var.Q1 ? 5 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            hj5 hj5Var = (hj5) view;
            TLObject E = E(i);
            Object object = hj5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            uz5 uz5Var = this.c;
            hj5Var.e(E, null, null, i != uz5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                ro6 ro6Var = uz5Var.J1;
                if (ro6Var == null || ro6Var.h(j2) < 0) {
                    hj5Var.c(uz5Var.V1.h(j2) >= 0, j == j2);
                    hj5Var.setCheckBoxEnabled(true);
                } else {
                    hj5Var.c(true, false);
                    hj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            uz5 uz5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        zp6 zp6Var = new zp6(context, null);
                        zp6Var.b(R.drawable.msg_link, 7, fi6.M0(2131742944, null), true);
                        int i3 = vxb.h5;
                        zp6Var.a(i3, i3);
                        view2 = zp6Var;
                    } else {
                        wi5 wi5Var = new wi5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        wi5Var.setLayoutParams(new ng9(-1, -1));
                        wi5Var.e.setVisibility(8);
                        ex3 ex3Var = uz5Var.c2;
                        hza hzaVar = wi5Var.d;
                        if (ex3Var != null) {
                            hzaVar.setText(fi6.M0(2131750685, null));
                        } else {
                            hzaVar.setText(fi6.M0(2131747869, null));
                        }
                        wi5Var.setAnimateLayoutChange(true);
                        view2 = wi5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new kf9(view2);
            }
            view = new hj5(context, 1, 0, uz5Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new kf9(view2);
    }
}
