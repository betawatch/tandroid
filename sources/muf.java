// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class muf implements Cloneable {
    public final nuf a;
    public nuf b;

    public muf(nuf nufVar) {
        this.a = nufVar;
        if (nufVar.g()) {
            hi6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (nuf) nufVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nuf a() {
        nuf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = iwf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new ks2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final nuf b() {
        boolean g = this.b.g();
        nuf nufVar = this.b;
        if (!g) {
            return nufVar;
        }
        nufVar.getClass();
        iwf.c.a(nufVar.getClass()).a(nufVar);
        nufVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        nuf nufVar = (nuf) this.a.h(4, null);
        iwf.c.a(nufVar.getClass()).c(nufVar, this.b);
        this.b = nufVar;
    }

    public final Object clone() {
        muf mufVar = (muf) this.a.h(5, null);
        mufVar.b = b();
        return mufVar;
    }
}
