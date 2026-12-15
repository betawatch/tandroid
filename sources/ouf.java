// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ouf implements Cloneable {
    public final puf a;
    public puf b;

    public ouf(puf pufVar) {
        this.a = pufVar;
        if (pufVar.g()) {
            ji6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (puf) pufVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final puf a() {
        puf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = kwf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new ks2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final puf b() {
        boolean g = this.b.g();
        puf pufVar = this.b;
        if (!g) {
            return pufVar;
        }
        pufVar.getClass();
        kwf.c.a(pufVar.getClass()).a(pufVar);
        pufVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        puf pufVar = (puf) this.a.h(4, null);
        kwf.c.a(pufVar.getClass()).c(pufVar, this.b);
        this.b = pufVar;
    }

    public final Object clone() {
        ouf oufVar = (ouf) this.a.h(5, null);
        oufVar.b = b();
        return oufVar;
    }
}
