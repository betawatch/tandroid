// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fv1 extends si7 {
    public final /* synthetic */ wx1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv1(wx1 wx1Var, Context context, wx1 wx1Var2, jo0 jo0Var, uh7 uh7Var, TLRPC.User user, TLRPC.Chat chat, int i, oi7 oi7Var, int i2, boolean z) {
        super(context, wx1Var2, jo0Var, uh7Var, user, chat, i, oi7Var, i2, z);
        this.L = wx1Var;
    }

    @Override // si7
    public final void b() {
        qh7 qh7Var;
        lx1 lx1Var;
        wx1 wx1Var = this.L;
        lx1 lx1Var2 = wx1Var.H5;
        if (lx1Var2 == null || (qh7Var = lx1Var2.a) == null || !((lx1Var = wx1Var.B5.d) == null || lx1Var.a == null || qh7Var.i1() == wx1Var.B5.d.a.i1())) {
            wx1Var.H5 = wx1Var.B5.d;
        }
    }

    @Override // si7
    public final void c(boolean z) {
        int i;
        boolean z2;
        sh7 sh7Var;
        a(false);
        wx1 wx1Var = this.L;
        uh7 uh7Var = wx1Var.B5;
        if (uh7Var != null) {
            if (!z) {
                wx1Var.I5 = true;
            }
            sh7 sh7Var2 = uh7Var.b;
            if (sh7Var2 != null) {
                int size = sh7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    qh7 qh7Var = (qh7) wx1Var.B5.b.e.get(i2);
                    if (qh7Var.O4()) {
                        i = 3;
                    } else if (qh7Var.e4()) {
                        if (i != 2) {
                            i = qh7Var.k4() ? 2 : 1;
                        }
                    } else if (qh7Var.L3()) {
                        z2 = true;
                    }
                    wx1Var.s6[0].put(qh7Var.i1(), qh7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            boolean z3 = (z || (sh7Var = wx1Var.B5.a) == null || sh7Var.e.isEmpty() || wx1Var.B5.d != null) ? false : true;
            k.putBoolean("reply_to", z3);
            if (z3) {
                wx1Var.eb(k, (qh7) wx1Var.B5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            sh7 sh7Var3 = wx1Var.B5.b;
            k.putInt("messagesCount", sh7Var3 != null ? sh7Var3.e.size() : 0);
            k.putBoolean("canSelectTopics", true);
            eq3 eq3Var = new eq3(k);
            eq3Var.H2 = wx1Var;
            wx1Var.presentFragment(eq3Var);
        }
    }
}
