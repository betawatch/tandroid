// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class bpf implements Cloneable {
    public final cpf a;
    public cpf b;

    public bpf(cpf cpfVar) {
        this.a = cpfVar;
        if (cpfVar.g()) {
            ue6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (cpf) cpfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cpf a() {
        cpf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = xqf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new cr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final cpf b() {
        boolean g = this.b.g();
        cpf cpfVar = this.b;
        if (!g) {
            return cpfVar;
        }
        cpfVar.getClass();
        xqf.c.a(cpfVar.getClass()).a(cpfVar);
        cpfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        cpf cpfVar = (cpf) this.a.h(4, null);
        xqf.c.a(cpfVar.getClass()).c(cpfVar, this.b);
        this.b = cpfVar;
    }

    public final Object clone() {
        bpf bpfVar = (bpf) this.a.h(5, null);
        bpfVar.b = b();
        return bpfVar;
    }
}
