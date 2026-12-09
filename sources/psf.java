// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class psf implements Cloneable {
    public final qsf a;
    public qsf b;

    public psf(qsf qsfVar) {
        this.a = qsfVar;
        if (qsfVar.g()) {
            jh6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (qsf) qsfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qsf a() {
        qsf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = luf.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new zr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final qsf b() {
        boolean g = this.b.g();
        qsf qsfVar = this.b;
        if (!g) {
            return qsfVar;
        }
        qsfVar.getClass();
        luf.c.a(qsfVar.getClass()).a(qsfVar);
        qsfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        qsf qsfVar = (qsf) this.a.h(4, null);
        luf.c.a(qsfVar.getClass()).d(qsfVar, this.b);
        this.b = qsfVar;
    }

    public final Object clone() {
        psf psfVar = (psf) this.a.h(5, null);
        psfVar.b = b();
        return psfVar;
    }
}
