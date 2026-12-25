// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class s35 implements u35 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ t35 b;

    public s35(WeakReference weakReference, t35 t35Var) {
        this.a = weakReference;
        this.b = t35Var;
    }

    @Override // u35
    public final void a(r35 r35Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            v35.a().c(this);
        } else {
            this.b.a(obj, r35Var, iArr);
        }
    }
}
