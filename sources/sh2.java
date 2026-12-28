// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sh2(th2 th2Var, String str, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mp1 mp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                th2 th2Var = this.b;
                th2Var.getClass();
                nm.h3(new sh2(th2Var, this.c, b));
                break;
            default:
                th2 th2Var2 = this.b;
                th2Var2.n = null;
                uh2 uh2Var = th2Var2.H;
                tub tubVar = uh2Var.n;
                int i = uh2Var.h1;
                ArrayList arrayList = (pe2.T(tubVar) || uh2Var.r == null) ? null : new ArrayList(uh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(uh2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    th2Var2.s = false;
                    mp1Var = null;
                } else {
                    mp1Var = new mp1(th2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                th2Var2.h.h(str, i != 0, false, true, false, false, pe2.T(uh2Var.n) ? uh2Var.Q : 0L, false, uh2Var.R, 1, 0L, mp1Var);
                break;
        }
    }
}
