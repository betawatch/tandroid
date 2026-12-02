// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class cpf implements Cloneable {
    public final dpf a;
    public dpf b;

    public cpf(dpf dpfVar) {
        this.a = dpfVar;
        if (dpfVar.g()) {
            te6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (dpf) dpfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dpf a() {
        dpf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = yqf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new cr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final dpf b() {
        boolean g = this.b.g();
        dpf dpfVar = this.b;
        if (!g) {
            return dpfVar;
        }
        dpfVar.getClass();
        yqf.c.a(dpfVar.getClass()).a(dpfVar);
        dpfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        dpf dpfVar = (dpf) this.a.h(4, null);
        yqf.c.a(dpfVar.getClass()).c(dpfVar, this.b);
        this.b = dpfVar;
    }

    public final Object clone() {
        cpf cpfVar = (cpf) this.a.h(5, null);
        cpfVar.b = b();
        return cpfVar;
    }
}
