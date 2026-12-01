// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hw5 extends sb9 {
    public final /* synthetic */ nw5 c;

    public hw5(nw5 nw5Var) {
        this.c = nw5Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        nw5 nw5Var = this.c;
        if (nw5Var.c2 == null) {
            return (TLObject) nw5Var.U1.get(i - nw5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) nw5Var.d2.get(i - nw5Var.O1);
        boolean D = bh3.D(dialog.id);
        int i2 = nw5Var.a;
        return D ? fg7.s1(i2).X1(Long.valueOf(dialog.id)) : fg7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // bc9
    public final int b() {
        return this.c.S1;
    }

    @Override // bc9
    public final int d(int i) {
        nw5 nw5Var = this.c;
        if (i == nw5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= nw5Var.O1 && i < nw5Var.P1) {
            return 3;
        }
        if (i == nw5Var.R1) {
            return 4;
        }
        return i == nw5Var.Q1 ? 5 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            bg5 bg5Var = (bg5) view;
            TLObject E = E(i);
            Object object = bg5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            nw5 nw5Var = this.c;
            bg5Var.e(E, null, null, i != nw5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                gl6 gl6Var = nw5Var.J1;
                if (gl6Var == null || gl6Var.h(j2) < 0) {
                    bg5Var.c(nw5Var.V1.h(j2) >= 0, j == j2);
                    bg5Var.setCheckBoxEnabled(true);
                } else {
                    bg5Var.c(true, false);
                    bg5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            nw5 nw5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        pm6 pm6Var = new pm6(context);
                        pm6Var.b(R.drawable.msg_link, 7, ve6.M0(2131743034, null), true);
                        int i3 = ctb.n5;
                        pm6Var.a(i3, i3);
                        view2 = pm6Var;
                    } else {
                        pf5 pf5Var = new pf5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        pf5Var.setLayoutParams(new kc9(-1, -1));
                        pf5Var.e.setVisibility(8);
                        pv3 pv3Var = nw5Var.c2;
                        rua ruaVar = pf5Var.d;
                        if (pv3Var != null) {
                            ruaVar.setText(ve6.M0(2131750683, null));
                        } else {
                            ruaVar.setText(ve6.M0(2131747946, null));
                        }
                        pf5Var.setAnimateLayoutChange(true);
                        view2 = pf5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new db9(view2);
            }
            view = new bg5(context, 1, 0, nw5Var.c2 != null);
        } else {
            view = new sb((byte) 17, context, this);
        }
        view2 = view;
        return new db9(view2);
    }
}
