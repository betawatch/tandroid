// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class afd extends ucf {
    public final WeakReference a;

    public afd(bfd bfdVar) {
        this.a = new WeakReference(bfdVar);
    }

    @Override // ucf
    public final void a() {
        bfd bfdVar = (bfd) this.a.get();
        if (bfdVar == null) {
            return;
        }
        bfdVar.g();
    }
}
