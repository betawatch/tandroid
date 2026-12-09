// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pcf implements lbf {
    public final b86 a;
    public final daf b;

    public pcf(Context context, daf dafVar) {
        this.b = dafVar;
        z61 z61Var = z61.e;
        udc.b(context);
        sdc c = udc.a().c(z61Var);
        if (z61.d.contains(new z54("json"))) {
            new b86(new fcf(c, (byte) 0));
        }
        this.a = new b86(new fcf(c, (byte) 1));
    }

    @Override // lbf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((tdc) this.a.get()).a(oyVar.b ? xa0.a(oyVar.k()) : new xa0(null, oyVar.k(), su8.b, null), new bqb((byte) 26));
    }
}
