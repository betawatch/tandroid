// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class u35 implements w35 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ v35 b;

    public u35(WeakReference weakReference, v35 v35Var) {
        this.a = weakReference;
        this.b = v35Var;
    }

    @Override // w35
    public final void a(t35 t35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            x35.a().c(this);
        } else {
            this.b.c(obj, t35Var, iArr);
        }
    }
}
