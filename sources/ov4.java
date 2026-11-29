// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
            this.b.d(obj, nv4Var, iArr);
        }
    }
}
