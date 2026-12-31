// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uw5 extends qb9 {
    public final /* synthetic */ zw5 c;

    public uw5(zw5 zw5Var) {
        this.c = zw5Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        zw5 zw5Var = this.c;
        if (zw5Var.f2 == null) {
            return (TLObject) zw5Var.X1.get(i - zw5Var.R1);
        }
        qub qubVar = (qub) zw5Var.g2.get(i - zw5Var.R1);
        boolean D = nth.D(qubVar.id);
        int i2 = zw5Var.a;
        return D ? gg7.w1(i2).b2(Long.valueOf(qubVar.id)) : gg7.w1(i2).O0(Long.valueOf(-qubVar.id));
    }

    @Override // vb9
    public final int b() {
        return this.c.V1;
    }

    @Override // vb9
    public final int d(int i) {
        zw5 zw5Var = this.c;
        if (i == zw5Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= zw5Var.R1 && i < zw5Var.S1) {
            return 3;
        }
        if (i == zw5Var.U1) {
            return 4;
        }
        return i == zw5Var.T1 ? 5 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            tg5 tg5Var = (tg5) view;
            TLObject E = E(i);
            Object object = tg5Var.getObject();
            long j = object instanceof s8d ? ((s8d) object).id : object instanceof iqb ? -((iqb) object).id : 0L;
            zw5 zw5Var = this.c;
            tg5Var.e(E, null, null, i != zw5Var.S1);
            long j2 = E instanceof s8d ? ((s8d) E).id : E instanceof iqb ? -((iqb) E).id : 0L;
            if (j2 != 0) {
                bm6 bm6Var = zw5Var.M1;
                if (bm6Var == null || bm6Var.h(j2) < 0) {
                    tg5Var.c(zw5Var.Y1.h(j2) >= 0, j == j2);
                    tg5Var.setCheckBoxEnabled(true);
                } else {
                    tg5Var.c(true, false);
                    tg5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            zw5 zw5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        kn6 kn6Var = new kn6(context, null);
                        kn6Var.b(R.drawable.msg_link, 7, rf6.M0(2131742798, null), true);
                        int i3 = ave.h5;
                        kn6Var.a(i3, i3);
                        view2 = kn6Var;
                    } else {
                        jg5 jg5Var = new jg5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        jg5Var.setLayoutParams(new dc9(-1, -1));
                        jg5Var.e.setVisibility(8);
                        et3 et3Var = zw5Var.f2;
                        ysa ysaVar = jg5Var.d;
                        if (et3Var != null) {
                            ysaVar.setText(rf6.M0(2131750649, null));
                        } else {
                            ysaVar.setText(rf6.M0(2131747759, null));
                        }
                        jg5Var.setAnimateLayoutChange(true);
                        view2 = jg5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new bb9(view2);
            }
            view = new tg5(context, 1, 0, zw5Var.f2 != null);
        } else {
            view = new wb((byte) 19, context, this);
        }
        view2 = view;
        return new bb9(view2);
    }
}
