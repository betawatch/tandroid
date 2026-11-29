// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bp4 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bp4(ru2 ru2Var, su2 su2Var) {
        this.a = (byte) 3;
        this.b = su2Var;
    }

    @Override // uu2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                cp4 cp4Var = (cp4) obj;
                if (cp4Var == null) {
                    cp4Var = new cp4(-3);
                }
                ((si2) this.b).O(cp4Var);
                return;
            case 1:
                cp4 cp4Var2 = (cp4) obj;
                synchronized (dp4.c) {
                    poa poaVar = dp4.d;
                    ArrayList arrayList = (ArrayList) poaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    poaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((uu2) arrayList.get(i)).accept(cp4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((cj0) ((zg0) this.b).b).b((gj0) obj, arrayList2);
                return;
            default:
                ((su2) this.b).d((gj0) obj);
                return;
        }
    }

    public /* synthetic */ bp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
