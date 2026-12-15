// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pz5 extends cg9 {
    public final /* synthetic */ wz5 c;

    public pz5(wz5 wz5Var) {
        this.c = wz5Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        wz5 wz5Var = this.c;
        if (wz5Var.c2 == null) {
            return (TLObject) wz5Var.U1.get(i - wz5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) wz5Var.d2.get(i - wz5Var.O1);
        boolean D = si3.D(dialog.id);
        int i2 = wz5Var.a;
        return D ? lj7.s1(i2).X1(Long.valueOf(dialog.id)) : lj7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // ig9
    public final int b() {
        return this.c.S1;
    }

    @Override // ig9
    public final int d(int i) {
        wz5 wz5Var = this.c;
        if (i == wz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= wz5Var.O1 && i < wz5Var.P1) {
            return 3;
        }
        if (i == wz5Var.R1) {
            return 4;
        }
        return i == wz5Var.Q1 ? 5 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            jj5 jj5Var = (jj5) view;
            TLObject E = E(i);
            Object object = jj5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            wz5 wz5Var = this.c;
            jj5Var.e(E, null, null, i != wz5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                to6 to6Var = wz5Var.J1;
                if (to6Var == null || to6Var.h(j2) < 0) {
                    jj5Var.c(wz5Var.V1.h(j2) >= 0, j == j2);
                    jj5Var.setCheckBoxEnabled(true);
                } else {
                    jj5Var.c(true, false);
                    jj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            wz5 wz5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        bq6 bq6Var = new bq6(context, null);
                        bq6Var.b(R.drawable.msg_link, 7, hi6.M0(2131742944, null), true);
                        int i3 = cyb.h5;
                        bq6Var.a(i3, i3);
                        view2 = bq6Var;
                    } else {
                        yi5 yi5Var = new yi5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        yi5Var.setLayoutParams(new qg9(-1, -1));
                        yi5Var.e.setVisibility(8);
                        gx3 gx3Var = wz5Var.c2;
                        kza kzaVar = yi5Var.d;
                        if (gx3Var != null) {
                            kzaVar.setText(hi6.M0(2131750685, null));
                        } else {
                            kzaVar.setText(hi6.M0(2131747869, null));
                        }
                        yi5Var.setAnimateLayoutChange(true);
                        view2 = yi5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new nf9(view2);
            }
            view = new jj5(context, 1, 0, wz5Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new nf9(view2);
    }
}
