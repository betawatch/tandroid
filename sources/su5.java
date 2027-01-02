// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class su5 extends z79 {
    public final /* synthetic */ xu5 c;

    public su5(xu5 xu5Var) {
        this.c = xu5Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        xu5 xu5Var = this.c;
        if (xu5Var.f2 == null) {
            return (TLObject) xu5Var.X1.get(i - xu5Var.R1);
        }
        krb krbVar = (krb) xu5Var.g2.get(i - xu5Var.R1);
        boolean D = pth.D(krbVar.id);
        int i2 = xu5Var.a;
        return D ? rd7.w1(i2).b2(Long.valueOf(krbVar.id)) : rd7.w1(i2).O0(Long.valueOf(-krbVar.id));
    }

    @Override // d89
    public final int b() {
        return this.c.V1;
    }

    @Override // d89
    public final int d(int i) {
        xu5 xu5Var = this.c;
        if (i == xu5Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= xu5Var.R1 && i < xu5Var.S1) {
            return 3;
        }
        if (i == xu5Var.U1) {
            return 4;
        }
        return i == xu5Var.T1 ? 5 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            xe5 xe5Var = (xe5) view;
            TLObject E = E(i);
            Object object = xe5Var.getObject();
            long j = object instanceof w8d ? ((w8d) object).id : object instanceof jlb ? -((jlb) object).id : 0L;
            xu5 xu5Var = this.c;
            xe5Var.e(E, null, null, i != xu5Var.S1);
            long j2 = E instanceof w8d ? ((w8d) E).id : E instanceof jlb ? -((jlb) E).id : 0L;
            if (j2 != 0) {
                xj6 xj6Var = xu5Var.M1;
                if (xj6Var == null || xj6Var.h(j2) < 0) {
                    xe5Var.c(xu5Var.Y1.h(j2) >= 0, j == j2);
                    xe5Var.setCheckBoxEnabled(true);
                } else {
                    xe5Var.c(true, false);
                    xe5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            xu5 xu5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        fl6 fl6Var = new fl6(context, null);
                        fl6Var.b(R.drawable.msg_link, 7, md6.M0(2131742736, null), true);
                        int i3 = eve.h5;
                        fl6Var.a(i3, i3);
                        view2 = fl6Var;
                    } else {
                        ne5 ne5Var = new ne5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        ne5Var.setLayoutParams(new l89(-1, -1));
                        ne5Var.e.setVisibility(8);
                        ur3 ur3Var = xu5Var.f2;
                        coa coaVar = ne5Var.d;
                        if (ur3Var != null) {
                            coaVar.setText(md6.M0(2131750649, null));
                        } else {
                            coaVar.setText(md6.M0(2131747759, null));
                        }
                        ne5Var.setAnimateLayoutChange(true);
                        view2 = ne5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new k79(view2);
            }
            view = new xe5(context, 1, 0, xu5Var.f2 != null);
        } else {
            view = new wb((byte) 19, context, this);
        }
        view2 = view;
        return new k79(view2);
    }
}
