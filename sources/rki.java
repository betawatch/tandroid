// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rki implements gki {
    public final h96 a;
    public final aki b;

    public rki(Context context, aki akiVar) {
        this.b = akiVar;
        k71 k71Var = k71.e;
        h4f.b(context);
        f4f c = h4f.a().c(k71Var);
        if (k71.d.contains(new w64("json"))) {
            new h96(new e4i(c, (byte) 6));
        }
        this.a = new h96(new e4i(c, (byte) 7));
    }

    @Override // gki
    public final void a(cz czVar) {
        this.b.getClass();
        ((g4f) this.a.get()).a(czVar.b ? rb0.a(czVar.k()) : new rb0(null, czVar.k(), ww8.b, null), new cze((byte) 10));
    }
}
