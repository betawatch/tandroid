// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v2c implements fe {
    public final /* synthetic */ x2c a;

    public /* synthetic */ v2c(x2c x2cVar) {
        this.a = x2cVar;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        a3c a3cVar = this.a.a;
        Iterator it = a3cVar.e.iterator();
        while (it.hasNext()) {
            a3cVar.Z(((Integer) it.next()).intValue());
        }
        a3cVar.e.clear();
        a3cVar.a0();
    }
}
