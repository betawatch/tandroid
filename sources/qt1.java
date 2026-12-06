// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qt1 extends ma7 {
    public final /* synthetic */ gw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt1(gw1 gw1Var, Context context, gw1 gw1Var2, nm0 nm0Var, o97 o97Var, TLRPC.User user, TLRPC.Chat chat, int i, ia7 ia7Var, int i2, boolean z) {
        super(context, gw1Var2, nm0Var, o97Var, user, chat, i, ia7Var, i2, z);
        this.I = gw1Var;
    }

    @Override // ma7
    public final void b() {
        k97 k97Var;
        vv1 vv1Var;
        gw1 gw1Var = this.I;
        vv1 vv1Var2 = gw1Var.D5;
        if (vv1Var2 == null || (k97Var = vv1Var2.a) == null || !((vv1Var = gw1Var.x5.d) == null || vv1Var.a == null || k97Var.f1() == gw1Var.x5.d.a.f1())) {
            gw1Var.D5 = gw1Var.x5.d;
        }
    }

    @Override // ma7
    public final void c(boolean z) {
        int i;
        boolean z2;
        m97 m97Var;
        a(false);
        gw1 gw1Var = this.I;
        o97 o97Var = gw1Var.x5;
        if (o97Var != null) {
            if (!z) {
                gw1Var.E5 = true;
            }
            m97 m97Var2 = o97Var.b;
            if (m97Var2 != null) {
                int size = m97Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    k97 k97Var = (k97) gw1Var.x5.b.e.get(i2);
                    if (k97Var.D4()) {
                        i = 3;
                    } else if (k97Var.T3()) {
                        if (i != 2) {
                            i = k97Var.Z3() ? 2 : 1;
                        }
                    } else if (k97Var.A3()) {
                        z2 = true;
                    }
                    gw1Var.o6[0].put(k97Var.f1(), k97Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (m97Var = gw1Var.x5.a) == null || m97Var.e.isEmpty() || gw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                gw1Var.Wa(j, (k97) gw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            m97 m97Var3 = gw1Var.x5.b;
            j.putInt("messagesCount", m97Var3 != null ? m97Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            xl3 xl3Var = new xl3(j);
            xl3Var.E2 = gw1Var;
            gw1Var.presentFragment(xl3Var);
        }
    }
}
