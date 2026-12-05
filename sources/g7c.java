// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7c implements nd {
    public final /* synthetic */ i7c a;

    public /* synthetic */ g7c(i7c i7cVar) {
        this.a = i7cVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        l7c l7cVar = this.a.a;
        Iterator it = l7cVar.e.iterator();
        while (it.hasNext()) {
            l7cVar.Z(((Integer) it.next()).intValue());
        }
        l7cVar.e.clear();
        l7cVar.a0();
    }
}
