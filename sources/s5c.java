// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5c implements md {
    public final /* synthetic */ u5c a;

    public /* synthetic */ s5c(u5c u5cVar) {
        this.a = u5cVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        x5c x5cVar = this.a.a;
        Iterator it = x5cVar.e.iterator();
        while (it.hasNext()) {
            x5cVar.Z(((Integer) it.next()).intValue());
        }
        x5cVar.e.clear();
        x5cVar.a0();
    }
}
