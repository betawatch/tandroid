// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
