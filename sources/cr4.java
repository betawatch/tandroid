// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cr4 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cr4(mv2 mv2Var, nv2 nv2Var) {
        this.a = (byte) 3;
        this.b = nv2Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                dr4 dr4Var = (dr4) obj;
                if (dr4Var == null) {
                    dr4Var = new dr4(-3);
                }
                ((e27) this.b).M(dr4Var);
                return;
            case 1:
                dr4 dr4Var2 = (dr4) obj;
                synchronized (er4.c) {
                    kta ktaVar = er4.d;
                    ArrayList arrayList = (ArrayList) ktaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    ktaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((pv2) arrayList.get(i)).accept(dr4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((fj0) ((wh0) this.b).b).g((kj0) obj, arrayList2);
                return;
            default:
                ((nv2) this.b).e((kj0) obj);
                return;
        }
    }

    public /* synthetic */ cr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
