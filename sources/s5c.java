// default package

import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5c implements nd {
    public final /* synthetic */ u5c a;

    public /* synthetic */ s5c(u5c u5cVar) {
        this.a = u5cVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        x5c x5cVar = this.a.a;
        Iterator it = x5cVar.e.iterator();
        while (it.hasNext()) {
            x5cVar.Z(((Integer) it.next()).intValue());
        }
        x5cVar.e.clear();
        x5cVar.a0();
    }
}
