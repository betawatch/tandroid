// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2c implements ed {
    public final /* synthetic */ n2c a;

    public /* synthetic */ l2c(n2c n2cVar) {
        this.a = n2cVar;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        q2c q2cVar = this.a.a;
        Iterator it = q2cVar.e.iterator();
        while (it.hasNext()) {
            q2cVar.X(((Integer) it.next()).intValue());
        }
        q2cVar.e.clear();
        q2cVar.Y();
    }
}
