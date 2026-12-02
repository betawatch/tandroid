// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
