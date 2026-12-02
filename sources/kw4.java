// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class kw4 implements mw4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ lw4 b;

    public kw4(WeakReference weakReference, lw4 lw4Var) {
        this.a = weakReference;
        this.b = lw4Var;
    }

    @Override // mw4
    public final void a(jw4 jw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            nw4.a().c(this);
        } else {
            this.b.b(obj, jw4Var, iArr);
        }
    }
}
