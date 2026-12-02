// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
