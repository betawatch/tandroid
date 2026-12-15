// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sz5 extends fg9 {
    public final /* synthetic */ zz5 c;

    public sz5(zz5 zz5Var) {
        this.c = zz5Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        zz5 zz5Var = this.c;
        if (zz5Var.c2 == null) {
            return (TLObject) zz5Var.U1.get(i - zz5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) zz5Var.d2.get(i - zz5Var.O1);
        boolean D = si3.D(dialog.id);
        int i2 = zz5Var.a;
        return D ? oj7.s1(i2).X1(Long.valueOf(dialog.id)) : oj7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // lg9
    public final int b() {
        return this.c.S1;
    }

    @Override // lg9
    public final int d(int i) {
        zz5 zz5Var = this.c;
        if (i == zz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= zz5Var.O1 && i < zz5Var.P1) {
            return 3;
        }
        if (i == zz5Var.R1) {
            return 4;
        }
        return i == zz5Var.Q1 ? 5 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            mj5 mj5Var = (mj5) view;
            TLObject E = E(i);
            Object object = mj5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            zz5 zz5Var = this.c;
            mj5Var.e(E, null, null, i != zz5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                wo6 wo6Var = zz5Var.J1;
                if (wo6Var == null || wo6Var.h(j2) < 0) {
                    mj5Var.c(zz5Var.V1.h(j2) >= 0, j == j2);
                    mj5Var.setCheckBoxEnabled(true);
                } else {
                    mj5Var.c(true, false);
                    mj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            zz5 zz5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        eq6 eq6Var = new eq6(context, null);
                        eq6Var.b(R.drawable.msg_link, 7, ki6.M0(2131742944, null), true);
                        int i3 = gyb.h5;
                        eq6Var.a(i3, i3);
                        view2 = eq6Var;
                    } else {
                        bj5 bj5Var = new bj5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        bj5Var.setLayoutParams(new tg9(-1, -1));
                        bj5Var.e.setVisibility(8);
                        hx3 hx3Var = zz5Var.c2;
                        nza nzaVar = bj5Var.d;
                        if (hx3Var != null) {
                            nzaVar.setText(ki6.M0(2131750685, null));
                        } else {
                            nzaVar.setText(ki6.M0(2131747869, null));
                        }
                        bj5Var.setAnimateLayoutChange(true);
                        view2 = bj5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new qf9(view2);
            }
            view = new mj5(context, 1, 0, zz5Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new qf9(view2);
    }
}
