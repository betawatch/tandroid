// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
