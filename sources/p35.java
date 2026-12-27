// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class p35 implements r35 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ q35 b;

    public p35(WeakReference weakReference, q35 q35Var) {
        this.a = weakReference;
        this.b = q35Var;
    }

    @Override // r35
    public final void a(o35 o35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            s35.a().c(this);
        } else {
            this.b.c(obj, o35Var, iArr);
        }
    }
}
