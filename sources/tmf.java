// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class tmf implements Cloneable {
    public final umf a;
    public umf b;

    public tmf(umf umfVar) {
        this.a = umfVar;
        if (umfVar.g()) {
            no5.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (umf) umfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final umf a() {
        umf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = pof.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new fr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final umf b() {
        boolean g = this.b.g();
        umf umfVar = this.b;
        if (!g) {
            return umfVar;
        }
        umfVar.getClass();
        pof.c.a(umfVar.getClass()).a(umfVar);
        umfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        umf umfVar = (umf) this.a.h(4, null);
        pof.c.a(umfVar.getClass()).c(umfVar, this.b);
        this.b = umfVar;
    }

    public final Object clone() {
        tmf tmfVar = (tmf) this.a.h(5, null);
        tmfVar.b = b();
        return tmfVar;
    }
}
