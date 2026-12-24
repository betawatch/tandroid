// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tcc implements vd {
    public final /* synthetic */ vcc a;

    public /* synthetic */ tcc(vcc vccVar) {
        this.a = vccVar;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ycc yccVar = this.a.a;
        Iterator it = yccVar.e.iterator();
        while (it.hasNext()) {
            yccVar.Z(((Integer) it.next()).intValue());
        }
        yccVar.e.clear();
        yccVar.a0();
    }
}
