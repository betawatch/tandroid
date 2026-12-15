// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tr4 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tr4(cw2 cw2Var, dw2 dw2Var) {
        this.a = (byte) 3;
        this.b = dw2Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ur4 ur4Var = (ur4) obj;
                if (ur4Var == null) {
                    ur4Var = new ur4(-3);
                }
                ((r37) this.b).M(ur4Var);
                return;
            case 1:
                ur4 ur4Var2 = (ur4) obj;
                synchronized (vr4.c) {
                    iva ivaVar = vr4.d;
                    ArrayList arrayList = (ArrayList) ivaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    ivaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((fw2) arrayList.get(i)).accept(ur4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((qj0) obj, arrayList2);
                return;
            default:
                ((dw2) this.b).d((qj0) obj);
                return;
        }
    }

    public /* synthetic */ tr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
