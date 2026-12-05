// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class qrf implements Cloneable {
    public final rrf a;
    public rrf b;

    public qrf(rrf rrfVar) {
        this.a = rrfVar;
        if (rrfVar.g()) {
            zf6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (rrf) rrfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rrf a() {
        rrf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = mtf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new qr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final rrf b() {
        boolean g = this.b.g();
        rrf rrfVar = this.b;
        if (!g) {
            return rrfVar;
        }
        rrfVar.getClass();
        mtf.c.a(rrfVar.getClass()).a(rrfVar);
        rrfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        rrf rrfVar = (rrf) this.a.h(4, null);
        mtf.c.a(rrfVar.getClass()).c(rrfVar, this.b);
        this.b = rrfVar;
    }

    public final Object clone() {
        qrf qrfVar = (qrf) this.a.h(5, null);
        qrfVar.b = b();
        return qrfVar;
    }
}
