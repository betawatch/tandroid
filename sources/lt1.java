// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lt1 extends u97 {
    public final /* synthetic */ bw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(bw1 bw1Var, Context context, bw1 bw1Var2, im0 im0Var, w87 w87Var, TLRPC.User user, TLRPC.Chat chat, int i, q97 q97Var, int i2, boolean z) {
        super(context, bw1Var2, im0Var, w87Var, user, chat, i, q97Var, i2, z);
        this.I = bw1Var;
    }

    @Override // u97
    public final void b() {
        s87 s87Var;
        qv1 qv1Var;
        bw1 bw1Var = this.I;
        qv1 qv1Var2 = bw1Var.D5;
        if (qv1Var2 == null || (s87Var = qv1Var2.a) == null || !((qv1Var = bw1Var.x5.d) == null || qv1Var.a == null || s87Var.e1() == bw1Var.x5.d.a.e1())) {
            bw1Var.D5 = bw1Var.x5.d;
        }
    }

    @Override // u97
    public final void c(boolean z) {
        int i;
        boolean z2;
        u87 u87Var;
        a(false);
        bw1 bw1Var = this.I;
        w87 w87Var = bw1Var.x5;
        if (w87Var != null) {
            if (!z) {
                bw1Var.E5 = true;
            }
            u87 u87Var2 = w87Var.b;
            if (u87Var2 != null) {
                int size = u87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    s87 s87Var = (s87) bw1Var.x5.b.e.get(i2);
                    if (s87Var.C4()) {
                        i = 3;
                    } else if (s87Var.S3()) {
                        if (i != 2) {
                            i = s87Var.Y3() ? 2 : 1;
                        }
                    } else if (s87Var.z3()) {
                        z2 = true;
                    }
                    bw1Var.o6[0].put(s87Var.e1(), s87Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = ig4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (u87Var = bw1Var.x5.a) == null || u87Var.e.isEmpty() || bw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                bw1Var.Wa(j, (s87) bw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            u87 u87Var3 = bw1Var.x5.b;
            j.putInt("messagesCount", u87Var3 != null ? u87Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            rl3 rl3Var = new rl3(j);
            rl3Var.E2 = bw1Var;
            bw1Var.presentFragment(rl3Var);
        }
    }
}
