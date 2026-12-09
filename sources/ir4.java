// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ir4 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ir4(sv2 sv2Var, tv2 tv2Var) {
        this.a = (byte) 3;
        this.b = tv2Var;
    }

    @Override // vv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                jr4 jr4Var = (jr4) obj;
                if (jr4Var == null) {
                    jr4Var = new jr4(-3);
                }
                ((i37) this.b).M(jr4Var);
                return;
            case 1:
                jr4 jr4Var2 = (jr4) obj;
                synchronized (kr4.c) {
                    hua huaVar = kr4.d;
                    ArrayList arrayList = (ArrayList) huaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    huaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((vv2) arrayList.get(i)).accept(jr4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((kj0) ((lh0) this.b).b).b((pj0) obj, arrayList2);
                return;
            default:
                ((tv2) this.b).e((pj0) obj);
                return;
        }
    }

    public /* synthetic */ ir4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
