// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gr4 implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gr4(qv2 qv2Var, rv2 rv2Var) {
        this.a = (byte) 3;
        this.b = rv2Var;
    }

    @Override // tv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                hr4 hr4Var = (hr4) obj;
                if (hr4Var == null) {
                    hr4Var = new hr4(-3);
                }
                ((w27) this.b).K(hr4Var);
                return;
            case 1:
                hr4 hr4Var2 = (hr4) obj;
                synchronized (ir4.c) {
                    aua auaVar = ir4.d;
                    ArrayList arrayList = (ArrayList) auaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    auaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((tv2) arrayList.get(i)).accept(hr4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((lj0) ((mh0) this.b).b).b((qj0) obj, arrayList2);
                return;
            default:
                ((rv2) this.b).e((qj0) obj);
                return;
        }
    }

    public /* synthetic */ gr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
