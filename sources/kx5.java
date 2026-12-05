// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kx5 extends sd9 {
    public final /* synthetic */ qx5 c;

    public kx5(qx5 qx5Var) {
        this.c = qx5Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        qx5 qx5Var = this.c;
        if (qx5Var.c2 == null) {
            return (TLObject) qx5Var.U1.get(i - qx5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) qx5Var.d2.get(i - qx5Var.O1);
        boolean D = uh3.D(dialog.id);
        int i2 = qx5Var.a;
        return D ? kh7.s1(i2).X1(Long.valueOf(dialog.id)) : kh7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // yd9
    public final int b() {
        return this.c.S1;
    }

    @Override // yd9
    public final int d(int i) {
        qx5 qx5Var = this.c;
        if (i == qx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= qx5Var.O1 && i < qx5Var.P1) {
            return 3;
        }
        if (i == qx5Var.R1) {
            return 4;
        }
        return i == qx5Var.Q1 ? 5 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            dh5 dh5Var = (dh5) view;
            TLObject E = E(i);
            Object object = dh5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            qx5 qx5Var = this.c;
            dh5Var.e(E, null, null, i != qx5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                lm6 lm6Var = qx5Var.J1;
                if (lm6Var == null || lm6Var.h(j2) < 0) {
                    dh5Var.c(qx5Var.V1.h(j2) >= 0, j == j2);
                    dh5Var.setCheckBoxEnabled(true);
                } else {
                    dh5Var.c(true, false);
                    dh5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            qx5 qx5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        tn6 tn6Var = new tn6(context);
                        tn6Var.b(R.drawable.msg_link, 7, ag6.M0(2131742983, null), true);
                        int i3 = lvb.n5;
                        tn6Var.a(i3, i3);
                        view2 = tn6Var;
                    } else {
                        rg5 rg5Var = new rg5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        rg5Var.setLayoutParams(new ge9(-1, -1));
                        rg5Var.e.setVisibility(8);
                        kw3 kw3Var = qx5Var.c2;
                        ywa ywaVar = rg5Var.d;
                        if (kw3Var != null) {
                            ywaVar.setText(ag6.M0(2131750683, null));
                        } else {
                            ywaVar.setText(ag6.M0(2131747901, null));
                        }
                        rg5Var.setAnimateLayoutChange(true);
                        view2 = rg5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new dd9(view2);
            }
            view = new dh5(context, 1, 0, qx5Var.c2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new dd9(view2);
    }
}
