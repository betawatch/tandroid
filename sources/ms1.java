// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ms1 extends b87 {
    public final /* synthetic */ cv1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(cv1 cv1Var, Context context, cv1 cv1Var2, ll0 ll0Var, e77 e77Var, TLRPC.User user, TLRPC.Chat chat, int i, x77 x77Var, int i2, boolean z) {
        super(context, cv1Var2, ll0Var, e77Var, user, chat, i, x77Var, i2, z);
        this.I = cv1Var;
    }

    @Override // b87
    public final void b() {
        a77 a77Var;
        ru1 ru1Var;
        cv1 cv1Var = this.I;
        ru1 ru1Var2 = cv1Var.D5;
        if (ru1Var2 == null || (a77Var = ru1Var2.a) == null || !((ru1Var = cv1Var.x5.d) == null || ru1Var.a == null || a77Var.e1() == cv1Var.x5.d.a.e1())) {
            cv1Var.D5 = cv1Var.x5.d;
        }
    }

    @Override // b87
    public final void c(boolean z) {
        int i;
        boolean z2;
        c77 c77Var;
        a(false);
        cv1 cv1Var = this.I;
        e77 e77Var = cv1Var.x5;
        if (e77Var != null) {
            if (!z) {
                cv1Var.E5 = true;
            }
            c77 c77Var2 = e77Var.b;
            if (c77Var2 != null) {
                int size = c77Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    a77 a77Var = (a77) cv1Var.x5.b.e.get(i2);
                    if (a77Var.C4()) {
                        i = 3;
                    } else if (a77Var.S3()) {
                        if (i != 2) {
                            i = a77Var.Y3() ? 2 : 1;
                        }
                    } else if (a77Var.z3()) {
                        z2 = true;
                    }
                    cv1Var.o6[0].put(a77Var.e1(), a77Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (c77Var = cv1Var.x5.a) == null || c77Var.e.isEmpty() || cv1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                cv1Var.Va(j, (a77) cv1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            c77 c77Var3 = cv1Var.x5.b;
            j.putInt("messagesCount", c77Var3 != null ? c77Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            gk3 gk3Var = new gk3(j);
            gk3Var.E2 = cv1Var;
            cv1Var.presentFragment(gk3Var);
        }
    }
}
