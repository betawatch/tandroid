// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ux4 implements wx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ vx4 b;

    public ux4(WeakReference weakReference, vx4 vx4Var) {
        this.a = weakReference;
        this.b = vx4Var;
    }

    @Override // wx4
    public final void a(tx4 tx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            xx4.a().c(this);
        } else {
            this.b.b(obj, tx4Var, iArr);
        }
    }
}
