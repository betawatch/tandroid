// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rt1 extends fc7 {
    public final /* synthetic */ gw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(gw1 gw1Var, Context context, gw1 gw1Var2, tm0 tm0Var, hb7 hb7Var, TLRPC.User user, TLRPC.Chat chat, int i, bc7 bc7Var, int i2, boolean z) {
        super(context, gw1Var2, tm0Var, hb7Var, user, chat, i, bc7Var, i2, z);
        this.I = gw1Var;
    }

    @Override // fc7
    public final void b() {
        db7 db7Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 == null || (db7Var = vv1Var2.a) == null || !((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || db7Var.f1() == gw1Var.x5.d.a.f1())) {
            gw1Var.D5 = gw1Var.x5.d;
        }
    }

    @Override // fc7
    public final void c(boolean z) {
        int i;
        boolean z2;
        fb7 fb7Var;
        a(false);
        gw1 gw1Var = this.I;
        hb7 hb7Var = gw1Var.x5;
        if (hb7Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            fb7 fb7Var2 = hb7Var.b;
            if (fb7Var2 != null) {
                int size = fb7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    db7 db7Var = (db7) gw1Var.x5.b.e.get(i2);
                    if (db7Var.E4()) {
                        i = 3;
                    } else if (db7Var.U3()) {
                        if (i != 2) {
                            i = db7Var.a4() ? 2 : 1;
                        }
                    } else if (db7Var.B3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(db7Var.f1(), db7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (fb7Var = gw1Var.x5.a) == null || fb7Var.e.isEmpty() || gw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Ta(j, (db7) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            fb7 fb7Var3 = gw1Var.x5.b;
            j.putInt("messagesCount", fb7Var3 != null ? fb7Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = gw1Var;
            gw1Var.presentFragment(om3Var);
        }
    }
}
