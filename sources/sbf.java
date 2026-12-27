// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sbf extends kbf {
    public final WeakReference c;

    public sbf(ubf ubfVar) {
        super((byte) 1);
        this.c = new WeakReference(ubfVar);
    }

    @Override // kbf
    public final void U(ndf ndfVar) {
        ubf ubfVar = (ubf) this.c.get();
        if (ubfVar == null) {
            return;
        }
        qbf qbfVar = new qbf(this, ubfVar, ubfVar, ndfVar);
        vbf vbfVar = ubfVar.a.e;
        vbfVar.sendMessage(vbfVar.obtainMessage(1, qbfVar));
    }
}
