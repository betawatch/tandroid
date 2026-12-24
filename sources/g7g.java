// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class g7g implements Cloneable {
    public final h7g a;
    public h7g b;

    public g7g(h7g h7gVar) {
        this.a = h7gVar;
        if (h7gVar.g()) {
            wo6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (h7g) h7gVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h7g a() {
        h7g b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = c9g.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new su2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final h7g b() {
        boolean g = this.b.g();
        h7g h7gVar = this.b;
        if (!g) {
            return h7gVar;
        }
        h7gVar.getClass();
        c9g.c.a(h7gVar.getClass()).a(h7gVar);
        h7gVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        h7g h7gVar = (h7g) this.a.h(4, null);
        c9g.c.a(h7gVar.getClass()).c(h7gVar, this.b);
        this.b = h7gVar;
    }

    public final Object clone() {
        g7g g7gVar = (g7g) this.a.h(5, null);
        g7gVar.b = b();
        return g7gVar;
    }
}
