// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gg2(hg2 hg2Var, String str, byte b) {
        this.a = b;
        this.b = hg2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wo1 wo1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                hg2 hg2Var = this.b;
                hg2Var.getClass();
                pm.h3(new gg2(hg2Var, this.c, b));
                break;
            default:
                hg2 hg2Var2 = this.b;
                hg2Var2.n = null;
                ig2 ig2Var = hg2Var2.H;
                iqb iqbVar = ig2Var.n;
                int i = ig2Var.h1;
                ArrayList arrayList = (gd2.T(iqbVar) || ig2Var.r == null) ? null : new ArrayList(ig2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(ig2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    hg2Var2.s = false;
                    wo1Var = null;
                } else {
                    wo1Var = new wo1(hg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                hg2Var2.h.h(str, i != 0, false, true, false, false, gd2.T(ig2Var.n) ? ig2Var.Q : 0L, false, ig2Var.R, 1, 0L, wo1Var);
                break;
        }
    }
}
