// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qbd extends ibd {
    public final WeakReference c;

    public qbd(sbd sbdVar) {
        super((byte) 1);
        this.c = new WeakReference(sbdVar);
    }

    @Override // ibd
    public final void U(ldd lddVar) {
        sbd sbdVar = (sbd) this.c.get();
        if (sbdVar == null) {
            return;
        }
        obd obdVar = new obd(this, sbdVar, sbdVar, lddVar);
        tbd tbdVar = sbdVar.a.e;
        tbdVar.sendMessage(tbdVar.obtainMessage(1, obdVar));
    }
}
