// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class py4 implements ry4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ qy4 b;

    public py4(WeakReference weakReference, qy4 qy4Var) {
        this.a = weakReference;
        this.b = qy4Var;
    }

    @Override // ry4
    public final void a(oy4 oy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            sy4.a().c(this);
        } else {
            this.b.c(obj, oy4Var, iArr);
        }
    }
}
