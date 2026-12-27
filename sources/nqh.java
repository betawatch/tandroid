// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class nqh implements Cloneable {
    public final oqh a;
    public oqh b;

    public nqh(oqh oqhVar) {
        this.a = oqhVar;
        if (oqhVar.g()) {
            po6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (oqh) oqhVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oqh a() {
        oqh b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = jsh.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new ku2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final oqh b() {
        boolean g = this.b.g();
        oqh oqhVar = this.b;
        if (!g) {
            return oqhVar;
        }
        oqhVar.getClass();
        jsh.c.a(oqhVar.getClass()).a(oqhVar);
        oqhVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        oqh oqhVar = (oqh) this.a.h(4, null);
        jsh.c.a(oqhVar.getClass()).d(oqhVar, this.b);
        this.b = oqhVar;
    }

    public final Object clone() {
        nqh nqhVar = (nqh) this.a.h(5, null);
        nqhVar.b = b();
        return nqhVar;
    }
}
