// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bp4 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bp4(vt2 vt2Var, wt2 wt2Var) {
        this.a = (byte) 3;
        this.b = wt2Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                cp4 cp4Var = (cp4) obj;
                if (cp4Var == null) {
                    cp4Var = new cp4(-3);
                }
                ((vz6) this.b).F(cp4Var);
                return;
            case 1:
                cp4 cp4Var2 = (cp4) obj;
                synchronized (dp4.c) {
                    npa npaVar = dp4.d;
                    ArrayList arrayList = (ArrayList) npaVar.get((String) this.b);
                    if (arrayList == null) {
                        return;
                    }
                    npaVar.remove((String) this.b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((yt2) arrayList.get(i)).accept(cp4Var2);
                    }
                    return;
                }
            case 2:
                ArrayList arrayList2 = new ArrayList();
                ((ci0) ((tg0) this.b).b).c((gi0) obj, arrayList2);
                return;
            default:
                ((wt2) this.b).d((gi0) obj);
                return;
        }
    }

    public /* synthetic */ bp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
