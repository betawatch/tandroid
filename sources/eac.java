// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eac implements vd {
    public final /* synthetic */ gac a;

    public /* synthetic */ eac(gac gacVar) {
        this.a = gacVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        jac jacVar = this.a.a;
        Iterator it = jacVar.e.iterator();
        while (it.hasNext()) {
            jacVar.a0(((Integer) it.next()).intValue());
        }
        jacVar.e.clear();
        jacVar.b0();
    }
}
