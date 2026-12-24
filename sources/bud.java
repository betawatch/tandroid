// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bud extends ttd {
    public final WeakReference c;

    public bud(dud dudVar) {
        super((byte) 1);
        this.c = new WeakReference(dudVar);
    }

    @Override // ttd
    public final void U(wvd wvdVar) {
        dud dudVar = (dud) this.c.get();
        if (dudVar == null) {
            return;
        }
        ztd ztdVar = new ztd(this, dudVar, dudVar, wvdVar);
        eud eudVar = dudVar.a.e;
        eudVar.sendMessage(eudVar.obtainMessage(1, ztdVar));
    }
}
