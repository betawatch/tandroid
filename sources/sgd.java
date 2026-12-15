// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sgd extends qef {
    public final WeakReference a;

    public sgd(tgd tgdVar) {
        this.a = new WeakReference(tgdVar);
    }

    @Override // qef
    public final void a() {
        tgd tgdVar = (tgd) this.a.get();
        if (tgdVar == null) {
            return;
        }
        tgdVar.j();
    }
}
