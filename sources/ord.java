// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ord extends frd {
    public final WeakReference c;

    public ord(qrd qrdVar) {
        super((byte) 1);
        this.c = new WeakReference(qrdVar);
    }

    @Override // frd
    public final void U(jtd jtdVar) {
        qrd qrdVar = (qrd) this.c.get();
        if (qrdVar == null) {
            return;
        }
        mrd mrdVar = new mrd(this, qrdVar, qrdVar, jtdVar);
        rrd rrdVar = qrdVar.a.e;
        rrdVar.sendMessage(rrdVar.obtainMessage(1, mrdVar));
    }
}
