// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i2e implements ve {
    public final /* synthetic */ k2e a;

    public /* synthetic */ i2e(k2e k2eVar) {
        this.a = k2eVar;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        n2e n2eVar = this.a.a;
        Iterator it = n2eVar.e.iterator();
        while (it.hasNext()) {
            n2eVar.h0(((Integer) it.next()).intValue());
        }
        n2eVar.e.clear();
        n2eVar.i0();
    }
}
