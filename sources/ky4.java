// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ky4 implements my4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ ly4 b;

    public ky4(WeakReference weakReference, ly4 ly4Var) {
        this.a = weakReference;
        this.b = ly4Var;
    }

    @Override // my4
    public final void a(jy4 jy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ny4.a().c(this);
        } else {
            this.b.c(obj, jy4Var, iArr);
        }
    }
}
