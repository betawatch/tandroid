// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ex4 implements gx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ fx4 b;

    public ex4(WeakReference weakReference, fx4 fx4Var) {
        this.a = weakReference;
        this.b = fx4Var;
    }

    @Override // gx4
    public final void a(dx4 dx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            hx4.a().c(this);
        } else {
            this.b.b(obj, dx4Var, iArr);
        }
    }
}
