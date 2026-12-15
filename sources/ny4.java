// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ny4 implements py4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ oy4 b;

    public ny4(WeakReference weakReference, oy4 oy4Var) {
        this.a = weakReference;
        this.b = oy4Var;
    }

    @Override // py4
    public final void a(my4 my4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            qy4.a().c(this);
        } else {
            this.b.c(obj, my4Var, iArr);
        }
    }
}
