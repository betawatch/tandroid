// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tnf implements bnf {
    public final m96 a;
    public final kmf b;

    public tnf(Context context, kmf kmfVar) {
        this.b = kmfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        gic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new mhf(c, (byte) 4));
        }
        this.a = new m96(new mhf(c, (byte) 5));
    }

    @Override // bnf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((hic) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), fx8.b, null), new xhc((byte) 1));
    }
}
