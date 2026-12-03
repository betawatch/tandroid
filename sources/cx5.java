// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cx5 extends lc9 {
    public final /* synthetic */ ix5 c;

    public cx5(ix5 ix5Var) {
        this.c = ix5Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        ix5 ix5Var = this.c;
        if (ix5Var.c2 == null) {
            return (TLObject) ix5Var.U1.get(i - ix5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) ix5Var.d2.get(i - ix5Var.O1);
        boolean D = vh3.D(dialog.id);
        int i2 = ix5Var.a;
        return D ? ah7.s1(i2).X1(Long.valueOf(dialog.id)) : ah7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // sc9
    public final int b() {
        return this.c.S1;
    }

    @Override // sc9
    public final int d(int i) {
        ix5 ix5Var = this.c;
        if (i == ix5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= ix5Var.O1 && i < ix5Var.P1) {
            return 3;
        }
        if (i == ix5Var.R1) {
            return 4;
        }
        return i == ix5Var.Q1 ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            wg5 wg5Var = (wg5) view;
            TLObject E = E(i);
            Object object = wg5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ix5 ix5Var = this.c;
            wg5Var.e(E, null, null, i != ix5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                bm6 bm6Var = ix5Var.J1;
                if (bm6Var == null || bm6Var.h(j2) < 0) {
                    wg5Var.c(ix5Var.V1.h(j2) >= 0, j == j2);
                    wg5Var.setCheckBoxEnabled(true);
                } else {
                    wg5Var.c(true, false);
                    wg5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            ix5 ix5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        jn6 jn6Var = new jn6(context);
                        jn6Var.b(R.drawable.msg_link, 7, qf6.M0(2131743026, null), true);
                        int i3 = wtb.n5;
                        jn6Var.a(i3, i3);
                        view2 = jn6Var;
                    } else {
                        kg5 kg5Var = new kg5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        kg5Var.setLayoutParams(new bd9(-1, -1));
                        kg5Var.e.setVisibility(8);
                        jw3 jw3Var = ix5Var.c2;
                        lva lvaVar = kg5Var.d;
                        if (jw3Var != null) {
                            lvaVar.setText(qf6.M0(2131750683, null));
                        } else {
                            lvaVar.setText(qf6.M0(2131747941, null));
                        }
                        kg5Var.setAnimateLayoutChange(true);
                        view2 = kg5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new wb9(view2);
            }
            view = new wg5(context, 1, 0, ix5Var.c2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new wb9(view2);
    }
}
