// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iv5 extends qa9 {
    public final /* synthetic */ ov5 c;

    public iv5(ov5 ov5Var) {
        this.c = ov5Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        ov5 ov5Var = this.c;
        if (ov5Var.g2 == null) {
            return (TLObject) ov5Var.Y1.get(i - ov5Var.S1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ov5Var.h2.get(i - ov5Var.S1);
        boolean D = ig3.D(dialog.id);
        int i2 = ov5Var.a;
        return D ? ef7.s1(i2).X1(Long.valueOf(dialog.id)) : ef7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // xa9
    public final int b() {
        return this.c.W1;
    }

    @Override // xa9
    public final int d(int i) {
        ov5 ov5Var = this.c;
        if (i == ov5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= ov5Var.S1 && i < ov5Var.T1) {
            return 3;
        }
        if (i == ov5Var.V1) {
            return 4;
        }
        return i == ov5Var.U1 ? 5 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            df5 df5Var = (df5) view;
            TLObject E = E(i);
            Object object = df5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ov5 ov5Var = this.c;
            df5Var.e(E, null, null, i != ov5Var.T1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                ik6 ik6Var = ov5Var.N1;
                if (ik6Var == null || ik6Var.h(j2) < 0) {
                    df5Var.c(ov5Var.Z1.h(j2) >= 0, j == j2);
                    df5Var.setCheckBoxEnabled(true);
                } else {
                    df5Var.c(true, false);
                    df5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            ov5 ov5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        rl6 rl6Var = new rl6(context);
                        rl6Var.b(R.drawable.msg_link, 7, xd6.M0(2131743034, null), true);
                        int i3 = xrb.n5;
                        rl6Var.a(i3, i3);
                        view2 = rl6Var;
                    } else {
                        qe5 qe5Var = new qe5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        qe5Var.setLayoutParams(new gb9(-1, -1));
                        qe5Var.e.setVisibility(8);
                        yu3 yu3Var = ov5Var.g2;
                        nta ntaVar = qe5Var.d;
                        if (yu3Var != null) {
                            ntaVar.setText(xd6.M0(2131750683, null));
                        } else {
                            ntaVar.setText(xd6.M0(2131747946, null));
                        }
                        qe5Var.setAnimateLayoutChange(true);
                        view2 = qe5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new ba9(view2);
            }
            view = new df5(context, 1, 0, ov5Var.g2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new ba9(view2);
    }
}
