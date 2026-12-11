// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eif implements mhf {
    public final z76 a;
    public final vgf b;

    public eif(Context context, vgf vgfVar) {
        this.b = vgfVar;
        z61 z61Var = z61.e;
        pdc.b(context);
        mdc c = pdc.a().c(z61Var);
        if (z61.d.contains(new x54("json"))) {
            new z76(new xbf(c, (byte) 4));
        }
        this.a = new z76(new xbf(c, (byte) 5));
    }

    @Override // mhf
    public final void a(ny nyVar) {
        this.b.getClass();
        ((ndc) this.a.get()).a(nyVar.b ? xa0.a(nyVar.k()) : new xa0(null, nyVar.k(), ju8.b, null), new xpb((byte) 27));
    }
}
