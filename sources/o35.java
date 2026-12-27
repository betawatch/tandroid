// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class o35 implements q35 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ p35 b;

    public o35(WeakReference weakReference, p35 p35Var) {
        this.a = weakReference;
        this.b = p35Var;
    }

    @Override // q35
    public final void a(n35 n35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            r35.a().c(this);
        } else {
            this.b.a(obj, n35Var, iArr);
        }
    }
}
