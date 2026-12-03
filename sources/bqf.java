// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class bqf implements Cloneable {
    public final cqf a;
    public cqf b;

    public bqf(cqf cqfVar) {
        this.a = cqfVar;
        if (cqfVar.g()) {
            pf6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (cqf) cqfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cqf a() {
        cqf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = xrf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new qr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final cqf b() {
        boolean g = this.b.g();
        cqf cqfVar = this.b;
        if (!g) {
            return cqfVar;
        }
        cqfVar.getClass();
        xrf.c.a(cqfVar.getClass()).a(cqfVar);
        cqfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        cqf cqfVar = (cqf) this.a.h(4, null);
        xrf.c.a(cqfVar.getClass()).c(cqfVar, this.b);
        this.b = cqfVar;
    }

    public final Object clone() {
        bqf bqfVar = (bqf) this.a.h(5, null);
        bqfVar.b = b();
        return bqfVar;
    }
}
