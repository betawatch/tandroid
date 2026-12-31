// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eq4 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq4(xt2 xt2Var, yt2 yt2Var) {
        this.a = (byte) 3;
        this.b = yt2Var;
    }

    @Override // au2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                fq4 fq4Var = (fq4) obj;
                if (fq4Var == null) {
                    fq4Var = new fq4(-3);
                }
                ((e17) this.b).v(fq4Var);
                return;
            case 1:
                fq4 fq4Var2 = (fq4) obj;
                synchronized (gq4.c) {
                    zoa zoaVar = gq4.d;
                    ArrayList arrayList = (ArrayList) zoaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    zoaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((au2) arrayList.get(i)).accept(fq4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((vj0) ((uf0) this.b).b).d((zj0) obj, arrayList2);
                return;
            default:
                ((yt2) this.b).b((zj0) obj);
                return;
        }
    }

    public /* synthetic */ eq4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
