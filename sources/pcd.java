// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pcd extends hcd {
    public final WeakReference c;

    public pcd(rcd rcdVar) {
        super((byte) 1);
        this.c = new WeakReference(rcdVar);
    }

    @Override // hcd
    public final void U(ked kedVar) {
        rcd rcdVar = (rcd) this.c.get();
        if (rcdVar == null) {
            return;
        }
        ncd ncdVar = new ncd(this, rcdVar, rcdVar, kedVar);
        scd scdVar = rcdVar.a.e;
        scdVar.sendMessage(scdVar.obtainMessage(1, ncdVar));
    }
}
