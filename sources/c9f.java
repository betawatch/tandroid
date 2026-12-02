// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class c9f implements y7f {
    public final k56 a;
    public final q6f b;

    public c9f(Context context, q6f q6fVar) {
        this.b = q6fVar;
        c61 c61Var = c61.e;
        nac.b(context);
        lac c = nac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new s8f(c, (byte) 0));
        }
        this.a = new k56(new s8f(c, (byte) 1));
    }

    @Override // y7f
    public final void a(px pxVar) {
        this.b.getClass();
        ((mac) this.a.get()).a(pxVar.b ? z90.a(pxVar.k()) : new z90(null, pxVar.k(), hr8.b, null), new rmb((byte) 21));
    }
}
