// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f06 extends jf9 {
    public final /* synthetic */ k06 c;

    public f06(k06 k06Var) {
        this.c = k06Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        k06 k06Var = this.c;
        if (k06Var.f2 == null) {
            return (TLObject) k06Var.X1.get(i - k06Var.R1);
        }
        yxb yxbVar = (yxb) k06Var.g2.get(i - k06Var.R1);
        boolean D = fj3.D(yxbVar.id);
        int i2 = k06Var.a;
        return D ? gj7.w1(i2).b2(Long.valueOf(yxbVar.id)) : gj7.w1(i2).O0(Long.valueOf(-yxbVar.id));
    }

    @Override // of9
    public final int b() {
        return this.c.V1;
    }

    @Override // of9
    public final int d(int i) {
        k06 k06Var = this.c;
        if (i == k06Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k06Var.R1 && i < k06Var.S1) {
            return 3;
        }
        if (i == k06Var.U1) {
            return 4;
        }
        return i == k06Var.T1 ? 5 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            qj5 qj5Var = (qj5) view;
            TLObject E = E(i);
            Object object = qj5Var.getObject();
            long j = object instanceof qzc ? ((qzc) object).id : object instanceof tub ? -((tub) object).id : 0L;
            k06 k06Var = this.c;
            qj5Var.e(E, null, null, i != k06Var.S1);
            long j2 = E instanceof qzc ? ((qzc) E).id : E instanceof tub ? -((tub) E).id : 0L;
            if (j2 != 0) {
                xo6 xo6Var = k06Var.M1;
                if (xo6Var == null || xo6Var.h(j2) < 0) {
                    qj5Var.c(k06Var.Y1.h(j2) >= 0, j == j2);
                    qj5Var.setCheckBoxEnabled(true);
                } else {
                    qj5Var.c(true, false);
                    qj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k06 k06Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        gq6 gq6Var = new gq6(context, null);
                        gq6Var.b(R.drawable.msg_link, 7, ki6.M0(2131742835, null), true);
                        int i3 = aje.h5;
                        gq6Var.a(i3, i3);
                        view2 = gq6Var;
                    } else {
                        gj5 gj5Var = new gj5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        gj5Var.setLayoutParams(new wf9(-1, -1));
                        gj5Var.e.setVisibility(8);
                        tu3 tu3Var = k06Var.f2;
                        vxa vxaVar = gj5Var.d;
                        if (tu3Var != null) {
                            vxaVar.setText(ki6.M0(2131750649, null));
                        } else {
                            vxaVar.setText(ki6.M0(2131747792, null));
                        }
                        gj5Var.setAnimateLayoutChange(true);
                        view2 = gj5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new ue9(view2);
            }
            view = new qj5(context, 1, 0, k06Var.f2 != null);
        } else {
            view = new ub((byte) 18, context, this);
        }
        view2 = view;
        return new ue9(view2);
    }
}
