// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pkd extends iif {
    public final WeakReference a;

    public pkd(qkd qkdVar) {
        this.a = new WeakReference(qkdVar);
    }

    @Override // iif
    public final void a() {
        qkd qkdVar = (qkd) this.a.get();
        if (qkdVar == null) {
            return;
        }
        qkdVar.h();
    }
}
