// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g06 extends bh9 {
    public final /* synthetic */ l06 c;

    public g06(l06 l06Var) {
        this.c = l06Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        l06 l06Var = this.c;
        if (l06Var.f2 == null) {
            return (TLObject) l06Var.X1.get(i - l06Var.R1);
        }
        g0c g0cVar = (g0c) l06Var.g2.get(i - l06Var.R1);
        boolean D = gj3.D(g0cVar.id);
        int i2 = l06Var.a;
        return D ? mk7.w1(i2).b2(Long.valueOf(g0cVar.id)) : mk7.w1(i2).O0(Long.valueOf(-g0cVar.id));
    }

    @Override // gh9
    public final int b() {
        return this.c.V1;
    }

    @Override // gh9
    public final int d(int i) {
        l06 l06Var = this.c;
        if (i == l06Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= l06Var.R1 && i < l06Var.S1) {
            return 3;
        }
        if (i == l06Var.U1) {
            return 4;
        }
        return i == l06Var.T1 ? 5 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            sj5 sj5Var = (sj5) view;
            TLObject E = E(i);
            Object object = sj5Var.getObject();
            long j = object instanceof k2d ? ((k2d) object).id : object instanceof bxb ? -((bxb) object).id : 0L;
            l06 l06Var = this.c;
            sj5Var.e(E, null, null, i != l06Var.S1);
            long j2 = E instanceof k2d ? ((k2d) E).id : E instanceof bxb ? -((bxb) E).id : 0L;
            if (j2 != 0) {
                sp6 sp6Var = l06Var.M1;
                if (sp6Var == null || sp6Var.h(j2) < 0) {
                    sj5Var.c(l06Var.Y1.h(j2) >= 0, j == j2);
                    sj5Var.setCheckBoxEnabled(true);
                } else {
                    sj5Var.c(true, false);
                    sj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            l06 l06Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        br6 br6Var = new br6(context, null);
                        br6Var.b(R.drawable.msg_link, 7, fj6.M0(2131742800, null), true);
                        int i3 = yle.h5;
                        br6Var.a(i3, i3);
                        view2 = br6Var;
                    } else {
                        ij5 ij5Var = new ij5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        ij5Var.setLayoutParams(new oh9(-1, -1));
                        ij5Var.e.setVisibility(8);
                        uu3 uu3Var = l06Var.f2;
                        qza qzaVar = ij5Var.d;
                        if (uu3Var != null) {
                            qzaVar.setText(fj6.M0(2131750649, null));
                        } else {
                            qzaVar.setText(fj6.M0(2131747759, null));
                        }
                        ij5Var.setAnimateLayoutChange(true);
                        view2 = ij5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new mg9(view2);
            }
            view = new sj5(context, 1, 0, l06Var.f2 != null);
        } else {
            view = new ub((byte) 18, context, this);
        }
        view2 = view;
        return new mg9(view2);
    }
}
