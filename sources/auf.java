// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class auf implements Cloneable {
    public final buf a;
    public buf b;

    public auf(buf bufVar) {
        this.a = bufVar;
        if (bufVar.g()) {
            ei6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (buf) bufVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final buf a() {
        buf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = wvf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new ks2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final buf b() {
        boolean g = this.b.g();
        buf bufVar = this.b;
        if (!g) {
            return bufVar;
        }
        bufVar.getClass();
        wvf.c.a(bufVar.getClass()).a(bufVar);
        bufVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        buf bufVar = (buf) this.a.h(4, null);
        wvf.c.a(bufVar.getClass()).c(bufVar, this.b);
        this.b = bufVar;
    }

    public final Object clone() {
        auf aufVar = (auf) this.a.h(5, null);
        aufVar.b = b();
        return aufVar;
    }
}
