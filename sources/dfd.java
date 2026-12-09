// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dfd extends ved {
    public final WeakReference c;

    public dfd(ffd ffdVar) {
        super((byte) 1);
        this.c = new WeakReference(ffdVar);
    }

    @Override // ved
    public final void U(ygd ygdVar) {
        ffd ffdVar = (ffd) this.c.get();
        if (ffdVar == null) {
            return;
        }
        bfd bfdVar = new bfd(this, ffdVar, ffdVar, ygdVar);
        gfd gfdVar = ffdVar.a.e;
        gfdVar.sendMessage(gfdVar.obtainMessage(1, bfdVar));
    }
}
