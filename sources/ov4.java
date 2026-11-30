// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ov4 implements qv4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ pv4 b;

    public ov4(WeakReference weakReference, pv4 pv4Var) {
        this.a = weakReference;
        this.b = pv4Var;
    }

    @Override // qv4
    public final void a(nv4 nv4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            rv4.a().c(this);
        } else {
            this.b.b(obj, nv4Var, iArr);
        }
    }
}
