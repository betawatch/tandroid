// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ut1 extends rb7 {
    public final /* synthetic */ kw1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(kw1 kw1Var, Context context, kw1 kw1Var2, sm0 sm0Var, ta7 ta7Var, TLRPC.User user, TLRPC.Chat chat, int i, nb7 nb7Var, int i2, boolean z) {
        super(context, kw1Var2, sm0Var, ta7Var, user, chat, i, nb7Var, i2, z);
        this.I = kw1Var;
    }

    @Override // rb7
    public final void b() {
        pa7 pa7Var;
        zv1 zv1Var;
        kw1 kw1Var = this.I;
        zv1 zv1Var2 = kw1Var.D5;
        if (zv1Var2 == null || (pa7Var = zv1Var2.a) == null || !((zv1Var = kw1Var.x5.d) == null || zv1Var.a == null || pa7Var.f1() == kw1Var.x5.d.a.f1())) {
            kw1Var.D5 = kw1Var.x5.d;
        }
    }

    @Override // rb7
    public final void c(boolean z) {
        int i;
        boolean z2;
        ra7 ra7Var;
        a(false);
        kw1 kw1Var = this.I;
        ta7 ta7Var = kw1Var.x5;
        if (ta7Var != null) {
            if (!z) {
                kw1Var.E5 = true;
            }
            ra7 ra7Var2 = ta7Var.b;
            if (ra7Var2 != null) {
                int size = ra7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    pa7 pa7Var = (pa7) kw1Var.x5.b.e.get(i2);
                    if (pa7Var.D4()) {
                        i = 3;
                    } else if (pa7Var.T3()) {
                        if (i != 2) {
                            i = pa7Var.Z3() ? 2 : 1;
                        }
                    } else if (pa7Var.A3()) {
                        z2 = true;
                    }
                    kw1Var.o6[0].put(pa7Var.f1(), pa7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (ra7Var = kw1Var.x5.a) == null || ra7Var.e.isEmpty() || kw1Var.x5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                kw1Var.Wa(j, (pa7) kw1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            ra7 ra7Var3 = kw1Var.x5.b;
            j.putInt("messagesCount", ra7Var3 != null ? ra7Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            bm3 bm3Var = new bm3(j);
            bm3Var.E2 = kw1Var;
            kw1Var.presentFragment(bm3Var);
        }
    }
}
