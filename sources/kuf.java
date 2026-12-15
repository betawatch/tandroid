// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class kuf implements Cloneable {
    public final luf a;
    public luf b;

    public kuf(luf lufVar) {
        this.a = lufVar;
        if (lufVar.g()) {
            gi6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (luf) lufVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final luf a() {
        luf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = gwf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new ks2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final luf b() {
        boolean g = this.b.g();
        luf lufVar = this.b;
        if (!g) {
            return lufVar;
        }
        lufVar.getClass();
        gwf.c.a(lufVar.getClass()).a(lufVar);
        lufVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        luf lufVar = (luf) this.a.h(4, null);
        gwf.c.a(lufVar.getClass()).c(lufVar, this.b);
        this.b = lufVar;
    }

    public final Object clone() {
        kuf kufVar = (kuf) this.a.h(5, null);
        kufVar.b = b();
        return kufVar;
    }
}
