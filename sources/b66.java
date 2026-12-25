// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b66 extends tn9 {
    public final /* synthetic */ h66 c;

    public b66(h66 h66Var) {
        this.c = h66Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        h66 h66Var = this.c;
        if (h66Var.f2 == null) {
            return (TLObject) h66Var.X1.get(i - h66Var.R1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) h66Var.g2.get(i - h66Var.R1);
        boolean D = im3.D(dialog.id);
        int i2 = h66Var.a;
        return D ? cq7.w1(i2).b2(Long.valueOf(dialog.id)) : cq7.w1(i2).O0(Long.valueOf(-dialog.id));
    }

    @Override // zn9
    public final int b() {
        return this.c.V1;
    }

    @Override // zn9
    public final int d(int i) {
        h66 h66Var = this.c;
        if (i == h66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= h66Var.R1 && i < h66Var.S1) {
            return 3;
        }
        if (i == h66Var.U1) {
            return 4;
        }
        return i == h66Var.T1 ? 5 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            ip5 ip5Var = (ip5) view;
            TLObject E = E(i);
            Object object = ip5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            h66 h66Var = this.c;
            ip5Var.e(E, null, null, i != h66Var.S1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                jv6 jv6Var = h66Var.M1;
                if (jv6Var == null || jv6Var.h(j2) < 0) {
                    ip5Var.c(h66Var.Y1.h(j2) >= 0, j == j2);
                    ip5Var.setCheckBoxEnabled(true);
                } else {
                    ip5Var.c(true, false);
                    ip5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            h66 h66Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        sw6 sw6Var = new sw6(context, null);
                        sw6Var.b(R.drawable.msg_link, 7, uo6.M0(2131742835, null), true);
                        int i3 = d7c.h5;
                        sw6Var.a(i3, i3);
                        view2 = sw6Var;
                    } else {
                        xo5 xo5Var = new xo5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        xo5Var.setLayoutParams(new ho9(-1, -1));
                        xo5Var.e.setVisibility(8);
                        yx3 yx3Var = h66Var.f2;
                        f8b f8bVar = xo5Var.d;
                        if (yx3Var != null) {
                            f8bVar.setText(uo6.M0(2131750649, null));
                        } else {
                            f8bVar.setText(uo6.M0(2131747792, null));
                        }
                        xo5Var.setAnimateLayoutChange(true);
                        view2 = xo5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new en9(view2);
            }
            view = new ip5(context, 1, 0, h66Var.f2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new en9(view2);
    }
}
