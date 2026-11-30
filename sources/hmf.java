// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class hmf implements Cloneable {
    public final imf a;
    public imf b;

    public hmf(imf imfVar) {
        this.a = imfVar;
        if (imfVar.g()) {
            kr5.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (imf) imfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final imf a() {
        imf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = dof.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new iq2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final imf b() {
        boolean g = this.b.g();
        imf imfVar = this.b;
        if (!g) {
            return imfVar;
        }
        imfVar.getClass();
        dof.c.a(imfVar.getClass()).a(imfVar);
        imfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        imf imfVar = (imf) this.a.h(4, null);
        dof.c.a(imfVar.getClass()).c(imfVar, this.b);
        this.b = imfVar;
    }

    public final Object clone() {
        hmf hmfVar = (hmf) this.a.h(5, null);
        hmfVar.b = b();
        return hmfVar;
    }
}
