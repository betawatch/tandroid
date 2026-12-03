// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ax5 extends kc9 {
    public final /* synthetic */ gx5 c;

    public ax5(gx5 gx5Var) {
        this.c = gx5Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        gx5 gx5Var = this.c;
        if (gx5Var.c2 == null) {
            return (TLObject) gx5Var.U1.get(i - gx5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) gx5Var.d2.get(i - gx5Var.O1);
        boolean D = uh3.D(dialog.id);
        int i2 = gx5Var.a;
        return D ? yg7.s1(i2).X1(Long.valueOf(dialog.id)) : yg7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // rc9
    public final int b() {
        return this.c.S1;
    }

    @Override // rc9
    public final int d(int i) {
        gx5 gx5Var = this.c;
        if (i == gx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= gx5Var.O1 && i < gx5Var.P1) {
            return 3;
        }
        if (i == gx5Var.R1) {
            return 4;
        }
        return i == gx5Var.Q1 ? 5 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            ug5 ug5Var = (ug5) view;
            TLObject E = E(i);
            Object object = ug5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            gx5 gx5Var = this.c;
            ug5Var.e(E, null, null, i != gx5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                zl6 zl6Var = gx5Var.J1;
                if (zl6Var == null || zl6Var.h(j2) < 0) {
                    ug5Var.c(gx5Var.V1.h(j2) >= 0, j == j2);
                    ug5Var.setCheckBoxEnabled(true);
                } else {
                    ug5Var.c(true, false);
                    ug5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            gx5 gx5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        hn6 hn6Var = new hn6(context);
                        hn6Var.b(R.drawable.msg_link, 7, of6.M0(2131743028, null), true);
                        int i3 = wtb.n5;
                        hn6Var.a(i3, i3);
                        view2 = hn6Var;
                    } else {
                        ig5 ig5Var = new ig5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        ig5Var.setLayoutParams(new ad9(-1, -1));
                        ig5Var.e.setVisibility(8);
                        iw3 iw3Var = gx5Var.c2;
                        kva kvaVar = ig5Var.d;
                        if (iw3Var != null) {
                            kvaVar.setText(of6.M0(2131750683, null));
                        } else {
                            kvaVar.setText(of6.M0(2131747941, null));
                        }
                        ig5Var.setAnimateLayoutChange(true);
                        view2 = ig5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new vb9(view2);
            }
            view = new ug5(context, 1, 0, gx5Var.c2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new vb9(view2);
    }
}
