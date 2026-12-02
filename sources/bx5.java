// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bx5 extends lc9 {
    public final /* synthetic */ hx5 c;

    public bx5(hx5 hx5Var) {
        this.c = hx5Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        hx5 hx5Var = this.c;
        if (hx5Var.c2 == null) {
            return (TLObject) hx5Var.U1.get(i - hx5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) hx5Var.d2.get(i - hx5Var.O1);
        boolean D = uh3.D(dialog.id);
        int i2 = hx5Var.a;
        return D ? zg7.s1(i2).X1(Long.valueOf(dialog.id)) : zg7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // sc9
    public final int b() {
        return this.c.S1;
    }

    @Override // sc9
    public final int d(int i) {
        hx5 hx5Var = this.c;
        if (i == hx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= hx5Var.O1 && i < hx5Var.P1) {
            return 3;
        }
        if (i == hx5Var.R1) {
            return 4;
        }
        return i == hx5Var.Q1 ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            vg5 vg5Var = (vg5) view;
            TLObject E = E(i);
            Object object = vg5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            hx5 hx5Var = this.c;
            vg5Var.e(E, null, null, i != hx5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                am6 am6Var = hx5Var.J1;
                if (am6Var == null || am6Var.h(j2) < 0) {
                    vg5Var.c(hx5Var.V1.h(j2) >= 0, j == j2);
                    vg5Var.setCheckBoxEnabled(true);
                } else {
                    vg5Var.c(true, false);
                    vg5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            hx5 hx5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        in6 in6Var = new in6(context);
                        in6Var.b(R.drawable.msg_link, 7, pf6.M0(2131743028, null), true);
                        int i3 = xtb.n5;
                        in6Var.a(i3, i3);
                        view2 = in6Var;
                    } else {
                        jg5 jg5Var = new jg5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        jg5Var.setLayoutParams(new bd9(-1, -1));
                        jg5Var.e.setVisibility(8);
                        iw3 iw3Var = hx5Var.c2;
                        lva lvaVar = jg5Var.d;
                        if (iw3Var != null) {
                            lvaVar.setText(pf6.M0(2131750683, null));
                        } else {
                            lvaVar.setText(pf6.M0(2131747941, null));
                        }
                        jg5Var.setAnimateLayoutChange(true);
                        view2 = jg5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new wb9(view2);
            }
            view = new vg5(context, 1, 0, hx5Var.c2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new wb9(view2);
    }
}
