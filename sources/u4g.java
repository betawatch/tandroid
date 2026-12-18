// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class u4g implements Cloneable {
    public final v4g a;
    public v4g b;

    public u4g(v4g v4gVar) {
        this.a = v4gVar;
        if (v4gVar.g()) {
            nn6.k("Default instance must be immutable.");
            throw null;
        }
        this.b = (v4g) v4gVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v4g a() {
        v4g b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = q6g.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new pt2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final v4g b() {
        boolean g = this.b.g();
        v4g v4gVar = this.b;
        if (!g) {
            return v4gVar;
        }
        v4gVar.getClass();
        q6g.c.a(v4gVar.getClass()).a(v4gVar);
        v4gVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        v4g v4gVar = (v4g) this.a.h(4, null);
        q6g.c.a(v4gVar.getClass()).c(v4gVar, this.b);
        this.b = v4gVar;
    }

    public final Object clone() {
        u4g u4gVar = (u4g) this.a.h(5, null);
        u4gVar.b = b();
        return u4gVar;
    }
}
