// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uy5 extends gf9 {
    public final /* synthetic */ az5 c;

    public uy5(az5 az5Var) {
        this.c = az5Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        az5 az5Var = this.c;
        if (az5Var.c2 == null) {
            return (TLObject) az5Var.U1.get(i - az5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) az5Var.d2.get(i - az5Var.O1);
        boolean D = gi3.D(dialog.id);
        int i2 = az5Var.a;
        return D ? xi7.s1(i2).X1(Long.valueOf(dialog.id)) : xi7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // mf9
    public final int b() {
        return this.c.S1;
    }

    @Override // mf9
    public final int d(int i) {
        az5 az5Var = this.c;
        if (i == az5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= az5Var.O1 && i < az5Var.P1) {
            return 3;
        }
        if (i == az5Var.R1) {
            return 4;
        }
        return i == az5Var.Q1 ? 5 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            ni5 ni5Var = (ni5) view;
            TLObject E = E(i);
            Object object = ni5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            az5 az5Var = this.c;
            ni5Var.e(E, null, null, i != az5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                wn6 wn6Var = az5Var.J1;
                if (wn6Var == null || wn6Var.h(j2) < 0) {
                    ni5Var.c(az5Var.V1.h(j2) >= 0, j == j2);
                    ni5Var.setCheckBoxEnabled(true);
                } else {
                    ni5Var.c(true, false);
                    ni5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            az5 az5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        gp6 gp6Var = new gp6(context, null);
                        gp6Var.b(R.drawable.msg_link, 7, kh6.M0(2131742975, null), true);
                        int i3 = nwb.n5;
                        gp6Var.a(i3, i3);
                        view2 = gp6Var;
                    } else {
                        bi5 bi5Var = new bi5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        bi5Var.setLayoutParams(new uf9(-1, -1));
                        bi5Var.e.setVisibility(8);
                        nw3 nw3Var = az5Var.c2;
                        dya dyaVar = bi5Var.d;
                        if (nw3Var != null) {
                            dyaVar.setText(kh6.M0(2131750684, null));
                        } else {
                            dyaVar.setText(kh6.M0(2131747893, null));
                        }
                        bi5Var.setAnimateLayoutChange(true);
                        view2 = bi5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new re9(view2);
            }
            view = new ni5(context, 1, 0, az5Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new re9(view2);
    }
}
