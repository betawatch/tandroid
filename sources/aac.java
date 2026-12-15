// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aac implements vd {
    public final /* synthetic */ cac a;

    public /* synthetic */ aac(cac cacVar) {
        this.a = cacVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        fac facVar = this.a.a;
        Iterator it = facVar.e.iterator();
        while (it.hasNext()) {
            facVar.a0(((Integer) it.next()).intValue());
        }
        facVar.e.clear();
        facVar.b0();
    }
}
