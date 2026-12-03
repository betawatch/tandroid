// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class fx4 implements hx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ gx4 b;

    public fx4(WeakReference weakReference, gx4 gx4Var) {
        this.a = weakReference;
        this.b = gx4Var;
    }

    @Override // hx4
    public final void a(ex4 ex4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ix4.a().c(this);
        } else {
            this.b.b(obj, ex4Var, iArr);
        }
    }
}
