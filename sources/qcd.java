// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qcd extends icd {
    public final WeakReference c;

    public qcd(scd scdVar) {
        super((byte) 1);
        this.c = new WeakReference(scdVar);
    }

    @Override // icd
    public final void U(led ledVar) {
        scd scdVar = (scd) this.c.get();
        if (scdVar == null) {
            return;
        }
        ocd ocdVar = new ocd(this, scdVar, scdVar, ledVar);
        tcd tcdVar = scdVar.a.e;
        tcdVar.sendMessage(tcdVar.obtainMessage(1, ocdVar));
    }
}
