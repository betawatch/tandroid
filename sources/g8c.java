// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g8c implements vd {
    public final /* synthetic */ i8c a;

    public /* synthetic */ g8c(i8c i8cVar) {
        this.a = i8cVar;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        l8c l8cVar = this.a.a;
        Iterator it = l8cVar.e.iterator();
        while (it.hasNext()) {
            l8cVar.Z(((Integer) it.next()).intValue());
        }
        l8cVar.e.clear();
        l8cVar.a0();
    }
}
