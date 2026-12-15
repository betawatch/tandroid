// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rt1 extends dc7 {
    public final /* synthetic */ gw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(gw1 gw1Var, Context context, gw1 gw1Var2, tm0 tm0Var, fb7 fb7Var, TLRPC.User user, TLRPC.Chat chat, int i, zb7 zb7Var, int i2, boolean z) {
        super(context, gw1Var2, tm0Var, fb7Var, user, chat, i, zb7Var, i2, z);
        this.I = gw1Var;
    }

    @Override // dc7
    public final void b() {
        bb7 bb7Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 == null || (bb7Var = vv1Var2.a) == null || !((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || bb7Var.f1() == gw1Var.x5.d.a.f1())) {
            gw1Var.D5 = gw1Var.x5.d;
        }
    }

    @Override // dc7
    public final void c(boolean z) {
        int i;
        boolean z2;
        db7 db7Var;
        a(false);
        gw1 gw1Var = this.I;
        fb7 fb7Var = gw1Var.x5;
        if (fb7Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            db7 db7Var2 = fb7Var.b;
            if (db7Var2 != null) {
                int size = db7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    bb7 bb7Var = (bb7) gw1Var.x5.b.e.get(i2);
                    if (bb7Var.E4()) {
                        i = 3;
                    } else if (bb7Var.U3()) {
                        if (i != 2) {
                            i = bb7Var.a4() ? 2 : 1;
                        }
                    } else if (bb7Var.B3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(bb7Var.f1(), bb7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (db7Var = gw1Var.x5.a) == null || db7Var.e.isEmpty() || gw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Ta(j, (bb7) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            db7 db7Var3 = gw1Var.x5.b;
            j.putInt("messagesCount", db7Var3 != null ? db7Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = gw1Var;
            gw1Var.presentFragment(om3Var);
        }
    }
}
