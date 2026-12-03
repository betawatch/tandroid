// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
