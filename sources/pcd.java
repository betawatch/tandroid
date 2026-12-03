// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
