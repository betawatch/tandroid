// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oed extends icf {
    public final WeakReference a;

    public oed(ped pedVar) {
        this.a = new WeakReference(pedVar);
    }

    @Override // icf
    public final void a() {
        ped pedVar = (ped) this.a.get();
        if (pedVar == null) {
            return;
        }
        pedVar.g();
    }
}
