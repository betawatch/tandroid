// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ogd extends ggd {
    public final WeakReference c;

    public ogd(qgd qgdVar) {
        super((byte) 1);
        this.c = new WeakReference(qgdVar);
    }

    @Override // ggd
    public final void U(jid jidVar) {
        qgd qgdVar = (qgd) this.c.get();
        if (qgdVar == null) {
            return;
        }
        mgd mgdVar = new mgd(this, qgdVar, qgdVar, jidVar);
        rgd rgdVar = qgdVar.a.e;
        rgdVar.sendMessage(rgdVar.obtainMessage(1, mgdVar));
    }
}
