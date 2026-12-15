// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gkf implements ojf {
    public final x86 a;
    public final xif b;

    public gkf(Context context, xif xifVar) {
        this.b = xifVar;
        c71 c71Var = c71.e;
        pfc.b(context);
        mfc c = pfc.a().c(c71Var);
        if (c71.d.contains(new n64("json"))) {
            new x86(new zdf(c, (byte) 4));
        }
        this.a = new x86(new zdf(c, (byte) 5));
    }

    @Override // ojf
    public final void a(oy oyVar) {
        this.b.getClass();
        ((ofc) this.a.get()).a(oyVar.b ? ya0.a(oyVar.k()) : new ya0(null, oyVar.k(), mv8.b, null), new nfc((byte) 0));
    }
}
