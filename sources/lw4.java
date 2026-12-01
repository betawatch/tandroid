// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class lw4 implements nw4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ mw4 b;

    public lw4(WeakReference weakReference, mw4 mw4Var) {
        this.a = weakReference;
        this.b = mw4Var;
    }

    @Override // nw4
    public final void a(kw4 kw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            ow4.a().c(this);
        } else {
            this.b.d(obj, kw4Var, iArr);
        }
    }
}
