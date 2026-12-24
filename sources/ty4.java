// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ty4 implements vy4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ uy4 b;

    public ty4(WeakReference weakReference, uy4 uy4Var) {
        this.a = weakReference;
        this.b = uy4Var;
    }

    @Override // vy4
    public final void a(sy4 sy4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            wy4.a().c(this);
        } else {
            this.b.c(obj, sy4Var, iArr);
        }
    }
}
