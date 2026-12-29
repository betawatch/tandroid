// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class oki implements Cloneable {
    public final pki a;
    public pki b;

    public oki(pki pkiVar) {
        this.a = pkiVar;
        if (pkiVar.g()) {
            ej6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (pki) pkiVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pki a() {
        pki b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = kmi.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new wr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final pki b() {
        boolean g = this.b.g();
        pki pkiVar = this.b;
        if (!g) {
            return pkiVar;
        }
        pkiVar.getClass();
        kmi.c.a(pkiVar.getClass()).a(pkiVar);
        pkiVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        pki pkiVar = (pki) this.a.h(4, null);
        kmi.c.a(pkiVar.getClass()).c(pkiVar, this.b);
        this.b = pkiVar;
    }

    public final Object clone() {
        oki okiVar = (oki) this.a.h(5, null);
        okiVar.b = b();
        return okiVar;
    }
}
