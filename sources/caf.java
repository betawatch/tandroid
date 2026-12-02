// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class caf implements y8f {
    public final f66 a;
    public final p7f b;

    public caf(Context context, p7f p7fVar) {
        this.b = p7fVar;
        o61 o61Var = o61.e;
        gbc.b(context);
        ebc c = gbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new f66(new s9f(c, (byte) 0));
        }
        this.a = new f66(new s9f(c, (byte) 1));
    }

    @Override // y8f
    public final void a(dy dyVar) {
        this.b.getClass();
        ((fbc) this.a.get()).a(dyVar.b ? ma0.a(dyVar.k()) : new ma0(null, dyVar.k(), wr8.b, null), new knb((byte) 20));
    }
}
