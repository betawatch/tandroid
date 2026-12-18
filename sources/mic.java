// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mic implements wd {
    public final /* synthetic */ pic a;

    public /* synthetic */ mic(pic picVar) {
        this.a = picVar;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        sic sicVar = this.a.a;
        Iterator it = sicVar.e.iterator();
        while (it.hasNext()) {
            sicVar.g0(((Integer) it.next()).intValue());
        }
        sicVar.e.clear();
        sicVar.h0();
    }
}
