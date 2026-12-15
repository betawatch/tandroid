// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rt1 extends yb7 {
    public final /* synthetic */ gw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(gw1 gw1Var, Context context, gw1 gw1Var2, tm0 tm0Var, bb7 bb7Var, TLRPC.User user, TLRPC.Chat chat, int i, ub7 ub7Var, int i2, boolean z) {
        super(context, gw1Var2, tm0Var, bb7Var, user, chat, i, ub7Var, i2, z);
        this.I = gw1Var;
    }

    @Override // yb7
    public final void b() {
        xa7 xa7Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 == null || (xa7Var = vv1Var2.a) == null || !((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || xa7Var.f1() == gw1Var.x5.d.a.f1())) {
            gw1Var.D5 = gw1Var.x5.d;
        }
    }

    @Override // yb7
    public final void c(boolean z) {
        int i;
        boolean z2;
        za7 za7Var;
        a(false);
        gw1 gw1Var = this.I;
        bb7 bb7Var = gw1Var.x5;
        if (bb7Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            za7 za7Var2 = bb7Var.b;
            if (za7Var2 != null) {
                int size = za7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    xa7 xa7Var = (xa7) gw1Var.x5.b.e.get(i2);
                    if (xa7Var.E4()) {
                        i = 3;
                    } else if (xa7Var.U3()) {
                        if (i != 2) {
                            i = xa7Var.a4() ? 2 : 1;
                        }
                    } else if (xa7Var.B3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(xa7Var.f1(), xa7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = go4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (za7Var = gw1Var.x5.a) == null || za7Var.e.isEmpty() || gw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Ta(j, (xa7) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            za7 za7Var3 = gw1Var.x5.b;
            j.putInt("messagesCount", za7Var3 != null ? za7Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            nm3 nm3Var = new nm3(j);
            nm3Var.E2 = gw1Var;
            gw1Var.presentFragment(nm3Var);
        }
    }
}
