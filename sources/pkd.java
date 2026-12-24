// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pkd extends hif {
    public final WeakReference a;

    public pkd(qkd qkdVar) {
        this.a = new WeakReference(qkdVar);
    }

    @Override // hif
    public final void a() {
        qkd qkdVar = (qkd) this.a.get();
        if (qkdVar == null) {
            return;
        }
        qkdVar.h();
    }
}
