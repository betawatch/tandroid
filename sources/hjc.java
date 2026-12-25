// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hjc implements we {
    public final /* synthetic */ jjc a;

    public /* synthetic */ hjc(jjc jjcVar) {
        this.a = jjcVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        mjc mjcVar = this.a.a;
        Iterator it = mjcVar.e.iterator();
        while (it.hasNext()) {
            mjcVar.g0(((Integer) it.next()).intValue());
        }
        mjcVar.e.clear();
        mjcVar.h0();
    }
}
