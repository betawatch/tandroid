// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nad extends fad {
    public final WeakReference c;

    public nad(pad padVar) {
        super((byte) 1);
        this.c = new WeakReference(padVar);
    }

    @Override // fad
    public final void U(icd icdVar) {
        pad padVar = (pad) this.c.get();
        if (padVar == null) {
            return;
        }
        lad ladVar = new lad(this, padVar, padVar, icdVar);
        qad qadVar = padVar.a.e;
        qadVar.sendMessage(qadVar.obtainMessage(1, ladVar));
    }
}
