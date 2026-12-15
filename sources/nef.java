// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nef implements jdf {
    public final a96 a;
    public final bcf b;

    public nef(Context context, bcf bcfVar) {
        this.b = bcfVar;
        c71 c71Var = c71.e;
        tfc.b(context);
        qfc c = tfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new a96(new def(c, (byte) 0));
        }
        this.a = new a96(new def(c, (byte) 1));
    }

    @Override // jdf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((sfc) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), pv8.b, null), new rfc((byte) 0));
    }
}
