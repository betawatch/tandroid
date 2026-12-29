// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pz4 implements rz4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ qz4 b;

    public pz4(WeakReference weakReference, qz4 qz4Var) {
        this.a = weakReference;
        this.b = qz4Var;
    }

    @Override // rz4
    public final void a(oz4 oz4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            sz4.a().c(this);
        } else {
            this.b.b(obj, oz4Var, iArr);
        }
    }
}
