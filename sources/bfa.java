// default package

import java.io.FileInputStream;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bfa implements eea {
    public final lfa a;

    public bfa(lfa lfaVar) {
        lfaVar.getClass();
        this.a = lfaVar;
    }

    @Override // eea
    public final Object e() {
        return new afa(this.a.a(null), null, null);
    }

    @Override // eea
    public final void m(Object obj, oec oecVar) {
        byte[] bytes = l06.d.b(afa.Companion.serializer(), (afa) obj).getBytes(ll1.a);
        bytes.getClass();
        oecVar.a.write(bytes);
    }

    @Override // eea
    public final Object q(FileInputStream fileInputStream) {
        try {
            l06 l06Var = l06.d;
            String str = new String(t1e.b(fileInputStream), ll1.a);
            jqf jqfVar = l06Var.b;
            return (afa) l06Var.a(afa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new wz2("Cannot parse session data", e);
        }
    }
}
