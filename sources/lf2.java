// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lf2(mf2 mf2Var, String str, byte b) {
        this.a = b;
        this.b = mf2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        po1 po1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                mf2 mf2Var = this.b;
                mf2Var.getClass();
                pm.h3(new lf2(mf2Var, this.c, b));
                break;
            default:
                mf2 mf2Var2 = this.b;
                mf2Var2.n = null;
                nf2 nf2Var = mf2Var2.H;
                jlb jlbVar = nf2Var.n;
                int i = nf2Var.h1;
                ArrayList arrayList = (lc2.T(jlbVar) || nf2Var.r == null) ? null : new ArrayList(nf2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(nf2Var.getContactsController().i0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    mf2Var2.s = false;
                    po1Var = null;
                } else {
                    po1Var = new po1(mf2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                mf2Var2.h.h(str, i != 0, false, true, false, false, lc2.T(nf2Var.n) ? nf2Var.Q : 0L, false, nf2Var.R, 1, 0L, po1Var);
                break;
        }
    }
}
