// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class gx4 implements ix4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ hx4 b;

    public gx4(WeakReference weakReference, hx4 hx4Var) {
        this.a = weakReference;
        this.b = hx4Var;
    }

    @Override // ix4
    public final void a(fx4 fx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            jx4.a().c(this);
        } else {
            this.b.b(obj, fx4Var, iArr);
        }
    }
}
