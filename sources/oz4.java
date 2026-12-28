// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class oz4 implements qz4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ pz4 b;

    public oz4(WeakReference weakReference, pz4 pz4Var) {
        this.a = weakReference;
        this.b = pz4Var;
    }

    @Override // qz4
    public final void a(nz4 nz4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rz4.a().c(this);
        } else {
            this.b.a(obj, nz4Var, iArr);
        }
    }
}
