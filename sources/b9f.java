// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b9f implements x7f {
    public final l56 a;
    public final p6f b;

    public b9f(Context context, p6f p6fVar) {
        this.b = p6fVar;
        c61 c61Var = c61.e;
        kac.b(context);
        iac c = kac.a().c(c61Var);
        if (c61.d.contains(new w44("json"))) {
            new l56(new r8f(c, (byte) 0));
        }
        this.a = new l56(new r8f(c, (byte) 1));
    }

    @Override // x7f
    public final void a(px pxVar) {
        this.b.getClass();
        ((jac) this.a.get()).a(pxVar.b ? z90.a(pxVar.k()) : new z90(null, pxVar.k(), gr8.b, null), new qmb((byte) 21));
    }
}
