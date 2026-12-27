// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hdf extends zcf {
    public final WeakReference c;

    public hdf(jdf jdfVar) {
        super((byte) 1);
        this.c = new WeakReference(jdfVar);
    }

    @Override // zcf
    public final void U(cff cffVar) {
        jdf jdfVar = (jdf) this.c.get();
        if (jdfVar == null) {
            return;
        }
        fdf fdfVar = new fdf(this, jdfVar, jdfVar, cffVar);
        kdf kdfVar = jdfVar.a.e;
        kdfVar.sendMessage(kdfVar.obtainMessage(1, fdfVar));
    }
}
