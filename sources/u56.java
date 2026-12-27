// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u56 extends on9 {
    public final /* synthetic */ a66 c;

    public u56(a66 a66Var) {
        this.c = a66Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        a66 a66Var = this.c;
        if (a66Var.f2 == null) {
            return (TLObject) a66Var.X1.get(i - a66Var.R1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) a66Var.g2.get(i - a66Var.R1);
        boolean D = cm3.D(dialog.id);
        int i2 = a66Var.a;
        return D ? wp7.w1(i2).b2(Long.valueOf(dialog.id)) : wp7.w1(i2).O0(Long.valueOf(-dialog.id));
    }

    @Override // un9
    public final int b() {
        return this.c.V1;
    }

    @Override // un9
    public final int d(int i) {
        a66 a66Var = this.c;
        if (i == a66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= a66Var.R1 && i < a66Var.S1) {
            return 3;
        }
        if (i == a66Var.U1) {
            return 4;
        }
        return i == a66Var.T1 ? 5 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            bp5 bp5Var = (bp5) view;
            TLObject E = E(i);
            Object object = bp5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            a66 a66Var = this.c;
            bp5Var.e(E, null, null, i != a66Var.S1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                dv6 dv6Var = a66Var.M1;
                if (dv6Var == null || dv6Var.h(j2) < 0) {
                    bp5Var.c(a66Var.Y1.h(j2) >= 0, j == j2);
                    bp5Var.setCheckBoxEnabled(true);
                } else {
                    bp5Var.c(true, false);
                    bp5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            a66 a66Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        mw6 mw6Var = new mw6(context, null);
                        mw6Var.b(R.drawable.msg_link, 7, oo6.M0(2131742835, null), true);
                        int i3 = fqd.h5;
                        mw6Var.a(i3, i3);
                        view2 = mw6Var;
                    } else {
                        qo5 qo5Var = new qo5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        qo5Var.setLayoutParams(new co9(-1, -1));
                        qo5Var.e.setVisibility(8);
                        tx3 tx3Var = a66Var.f2;
                        y7b y7bVar = qo5Var.d;
                        if (tx3Var != null) {
                            y7bVar.setText(oo6.M0(2131750649, null));
                        } else {
                            y7bVar.setText(oo6.M0(2131747792, null));
                        }
                        qo5Var.setAnimateLayoutChange(true);
                        view2 = qo5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new zm9(view2);
            }
            view = new bp5(context, 1, 0, a66Var.f2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new zm9(view2);
    }
}
