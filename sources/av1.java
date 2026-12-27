// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class av1 extends xi7 {
    public final /* synthetic */ rx1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av1(rx1 rx1Var, Context context, rx1 rx1Var2, go0 go0Var, zh7 zh7Var, TLRPC.User user, TLRPC.Chat chat, int i, ti7 ti7Var, int i2, boolean z) {
        super(context, rx1Var2, go0Var, zh7Var, user, chat, i, ti7Var, i2, z);
        this.L = rx1Var;
    }

    @Override // xi7
    public final void b() {
        vh7 vh7Var;
        gx1 gx1Var;
        rx1 rx1Var = this.L;
        gx1 gx1Var2 = rx1Var.I5;
        if (gx1Var2 == null || (vh7Var = gx1Var2.a) == null || !((gx1Var = rx1Var.C5.d) == null || gx1Var.a == null || vh7Var.i1() == rx1Var.C5.d.a.i1())) {
            rx1Var.I5 = rx1Var.C5.d;
        }
    }

    @Override // xi7
    public final void c(boolean z) {
        int i;
        boolean z2;
        xh7 xh7Var;
        a(false);
        rx1 rx1Var = this.L;
        zh7 zh7Var = rx1Var.C5;
        if (zh7Var != null) {
            if (!z) {
                rx1Var.J5 = true;
            }
            xh7 xh7Var2 = zh7Var.b;
            if (xh7Var2 != null) {
                int size = xh7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    vh7 vh7Var = (vh7) rx1Var.C5.b.e.get(i2);
                    if (vh7Var.O4()) {
                        i = 3;
                    } else if (vh7Var.e4()) {
                        if (i != 2) {
                            i = vh7Var.k4() ? 2 : 1;
                        }
                    } else if (vh7Var.L3()) {
                        z2 = true;
                    }
                    rx1Var.t6[0].put(vh7Var.i1(), vh7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            boolean z3 = (z || (xh7Var = rx1Var.C5.a) == null || xh7Var.e.isEmpty() || rx1Var.C5.d != null) ? false : true;
            k.putBoolean("reply_to", z3);
            if (z3) {
                rx1Var.hb(k, (vh7) rx1Var.C5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            xh7 xh7Var3 = rx1Var.C5.b;
            k.putInt("messagesCount", xh7Var3 != null ? xh7Var3.e.size() : 0);
            k.putBoolean("canSelectTopics", true);
            zp3 zp3Var = new zp3(k);
            zp3Var.H2 = rx1Var;
            rx1Var.presentFragment(zp3Var);
        }
    }
}
