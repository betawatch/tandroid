// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class puf implements euf {
    public final y86 a;
    public final ytf b;

    public puf(Context context, ytf ytfVar) {
        this.b = ytfVar;
        c71 c71Var = c71.e;
        rfc.b(context);
        ofc c = rfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new y86(new bef(c, (byte) 6));
        }
        this.a = new y86(new bef(c, (byte) 7));
    }

    @Override // euf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((qfc) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), nv8.b, null), new pfc((byte) 0));
    }
}
