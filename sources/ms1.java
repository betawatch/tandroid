// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ms1 extends z67 {
    public final /* synthetic */ cv1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms1(cv1 cv1Var, Context context, cv1 cv1Var2, ll0 ll0Var, c67 c67Var, TLRPC.User user, TLRPC.Chat chat, int i, v67 v67Var, int i2, boolean z) {
        super(context, cv1Var2, ll0Var, c67Var, user, chat, i, v67Var, i2, z);
        this.I = cv1Var;
    }

    @Override // z67
    public final void b() {
        y57 y57Var;
        ru1 ru1Var;
        cv1 cv1Var = this.I;
        ru1 ru1Var2 = cv1Var.D5;
        if (ru1Var2 == null || (y57Var = ru1Var2.a) == null || !((ru1Var = cv1Var.x5.d) == null || ru1Var.a == null || y57Var.e1() == cv1Var.x5.d.a.e1())) {
            cv1Var.D5 = cv1Var.x5.d;
        }
    }

    @Override // z67
    public final void c(boolean z) {
        int i;
        boolean z2;
        a67 a67Var;
        a(false);
        cv1 cv1Var = this.I;
        c67 c67Var = cv1Var.x5;
        if (c67Var != null) {
            if (!z) {
                cv1Var.E5 = true;
            }
            a67 a67Var2 = c67Var.b;
            if (a67Var2 != null) {
                int size = a67Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    y57 y57Var = (y57) cv1Var.x5.b.e.get(i2);
                    if (y57Var.C4()) {
                        i = 3;
                    } else if (y57Var.S3()) {
                        if (i != 2) {
                            i = y57Var.Y3() ? 2 : 1;
                        }
                    } else if (y57Var.z3()) {
                        z2 = true;
                    }
                    cv1Var.o6[0].put(y57Var.e1(), y57Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (a67Var = cv1Var.x5.a) == null || a67Var.e.isEmpty() || cv1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                cv1Var.Wa(j, (y57) cv1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            a67 a67Var3 = cv1Var.x5.b;
            j.putInt("messagesCount", a67Var3 != null ? a67Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            dk3 dk3Var = new dk3(j);
            dk3Var.E2 = cv1Var;
            cv1Var.presentFragment(dk3Var);
        }
    }
}
