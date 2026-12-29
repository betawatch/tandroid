// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class th2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ th2(uh2 uh2Var, String str, byte b) {
        this.a = b;
        this.b = uh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qp1 qp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                uh2 uh2Var = this.b;
                uh2Var.getClass();
                nm.h3(new th2(uh2Var, this.c, b));
                break;
            default:
                uh2 uh2Var2 = this.b;
                uh2Var2.n = null;
                vh2 vh2Var = uh2Var2.H;
                bxb bxbVar = vh2Var.n;
                int i = vh2Var.h1;
                ArrayList arrayList = (qe2.T(bxbVar) || vh2Var.r == null) ? null : new ArrayList(vh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(vh2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    uh2Var2.s = false;
                    qp1Var = null;
                } else {
                    qp1Var = new qp1(uh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                uh2Var2.h.h(str, i != 0, false, true, false, false, qe2.T(vh2Var.n) ? vh2Var.Q : 0L, false, vh2Var.R, 1, 0L, qp1Var);
                break;
        }
    }
}
