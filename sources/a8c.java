// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8c implements ud {
    public final /* synthetic */ c8c a;

    public /* synthetic */ a8c(c8c c8cVar) {
        this.a = c8cVar;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        f8c f8cVar = this.a.a;
        Iterator it = f8cVar.e.iterator();
        while (it.hasNext()) {
            f8cVar.a0(((Integer) it.next()).intValue());
        }
        f8cVar.e.clear();
        f8cVar.b0();
    }
}
