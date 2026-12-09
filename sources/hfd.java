// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hfd extends cdf {
    public final WeakReference a;

    public hfd(ifd ifdVar) {
        this.a = new WeakReference(ifdVar);
    }

    @Override // cdf
    public final void a() {
        ifd ifdVar = (ifd) this.a.get();
        if (ifdVar == null) {
            return;
        }
        ifdVar.g();
    }
}
