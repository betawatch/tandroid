// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ldf extends hch {
    public final WeakReference a;

    public ldf(mdf mdfVar) {
        this.a = new WeakReference(mdfVar);
    }

    @Override // hch
    public final void a() {
        mdf mdfVar = (mdf) this.a.get();
        if (mdfVar == null) {
            return;
        }
        mdfVar.h();
    }
}
