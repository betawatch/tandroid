// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class my4 implements oy4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ ny4 b;

    public my4(WeakReference weakReference, ny4 ny4Var) {
        this.a = weakReference;
        this.b = ny4Var;
    }

    @Override // oy4
    public final void a(ly4 ly4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            py4.a().c(this);
        } else {
            this.b.c(obj, ly4Var, iArr);
        }
    }
}
