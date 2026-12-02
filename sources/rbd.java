// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rbd extends jbd {
    public final WeakReference c;

    public rbd(tbd tbdVar) {
        super((byte) 1);
        this.c = new WeakReference(tbdVar);
    }

    @Override // jbd
    public final void U(mdd mddVar) {
        tbd tbdVar = (tbd) this.c.get();
        if (tbdVar == null) {
            return;
        }
        pbd pbdVar = new pbd(this, tbdVar, tbdVar, mddVar);
        ubd ubdVar = tbdVar.a.e;
        ubdVar.sendMessage(ubdVar.obtainMessage(1, pbdVar));
    }
}
