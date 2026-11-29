// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qcf implements xbf {
    public final f46 a;
    public final hbf b;

    public qcf(Context context, hbf hbfVar) {
        this.b = hbfVar;
        q61 q61Var = q61.e;
        i8c.b(context);
        g8c c = i8c.a().c(q61Var);
        if (q61.d.contains(new s44("json"))) {
            new f46(new j6f(c, (byte) 4));
        }
        this.a = new f46(new j6f(c, (byte) 5));
    }

    @Override // xbf
    public final void a(ry ryVar) {
        this.b.getClass();
        ((h8c) this.a.get()).a(ryVar.b ? pa0.a(ryVar.k()) : new pa0(null, ryVar.k(), dp8.b, null), new okb((byte) 19));
    }
}
