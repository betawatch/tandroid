// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ry5 extends xe9 {
    public final /* synthetic */ yy5 c;

    public ry5(yy5 yy5Var) {
        this.c = yy5Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        yy5 yy5Var = this.c;
        if (yy5Var.c2 == null) {
            return (TLObject) yy5Var.U1.get(i - yy5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) yy5Var.d2.get(i - yy5Var.O1);
        boolean D = fi3.D(dialog.id);
        int i2 = yy5Var.a;
        return D ? li7.s1(i2).X1(Long.valueOf(dialog.id)) : li7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // df9
    public final int b() {
        return this.c.S1;
    }

    @Override // df9
    public final int d(int i) {
        yy5 yy5Var = this.c;
        if (i == yy5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= yy5Var.O1 && i < yy5Var.P1) {
            return 3;
        }
        if (i == yy5Var.R1) {
            return 4;
        }
        return i == yy5Var.Q1 ? 5 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            mi5 mi5Var = (mi5) view;
            TLObject E = E(i);
            Object object = mi5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            yy5 yy5Var = this.c;
            mi5Var.e(E, null, null, i != yy5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                vn6 vn6Var = yy5Var.J1;
                if (vn6Var == null || vn6Var.h(j2) < 0) {
                    mi5Var.c(yy5Var.V1.h(j2) >= 0, j == j2);
                    mi5Var.setCheckBoxEnabled(true);
                } else {
                    mi5Var.c(true, false);
                    mi5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            yy5 yy5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        fp6 fp6Var = new fp6(context, null);
                        fp6Var.b(R.drawable.msg_link, 7, jh6.M0(2131742961, null), true);
                        int i3 = jwb.n5;
                        fp6Var.a(i3, i3);
                        view2 = fp6Var;
                    } else {
                        bi5 bi5Var = new bi5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        bi5Var.setLayoutParams(new lf9(-1, -1));
                        bi5Var.e.setVisibility(8);
                        lw3 lw3Var = yy5Var.c2;
                        xxa xxaVar = bi5Var.d;
                        if (lw3Var != null) {
                            xxaVar.setText(jh6.M0(2131750685, null));
                        } else {
                            xxaVar.setText(jh6.M0(2131747885, null));
                        }
                        bi5Var.setAnimateLayoutChange(true);
                        view2 = bi5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new ie9(view2);
            }
            view = new mi5(context, 1, 0, yy5Var.c2 != null);
        } else {
            view = new vb((byte) 17, context, this);
        }
        view2 = view;
        return new ie9(view2);
    }
}
