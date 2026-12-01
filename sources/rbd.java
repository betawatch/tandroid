// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
