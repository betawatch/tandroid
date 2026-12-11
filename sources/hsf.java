// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class hsf implements Cloneable {
    public final isf a;
    public isf b;

    public hsf(isf isfVar) {
        this.a = isfVar;
        if (isfVar.g()) {
            ih6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (isf) isfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final isf a() {
        isf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = duf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new yr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final isf b() {
        boolean g = this.b.g();
        isf isfVar = this.b;
        if (!g) {
            return isfVar;
        }
        isfVar.getClass();
        duf.c.a(isfVar.getClass()).a(isfVar);
        isfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        isf isfVar = (isf) this.a.h(4, null);
        duf.c.a(isfVar.getClass()).c(isfVar, this.b);
        this.b = isfVar;
    }

    public final Object clone() {
        hsf hsfVar = (hsf) this.a.h(5, null);
        hsfVar.b = b();
        return hsfVar;
    }
}
