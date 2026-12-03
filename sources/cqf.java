// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class cqf implements Cloneable {
    public final dqf a;
    public dqf b;

    public cqf(dqf dqfVar) {
        this.a = dqfVar;
        if (dqfVar.g()) {
            of6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (dqf) dqfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dqf a() {
        dqf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = yrf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new pr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final dqf b() {
        boolean g = this.b.g();
        dqf dqfVar = this.b;
        if (!g) {
            return dqfVar;
        }
        dqfVar.getClass();
        yrf.c.a(dqfVar.getClass()).a(dqfVar);
        dqfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        dqf dqfVar = (dqf) this.a.h(4, null);
        yrf.c.a(dqfVar.getClass()).c(dqfVar, this.b);
        this.b = dqfVar;
    }

    public final Object clone() {
        cqf cqfVar = (cqf) this.a.h(5, null);
        cqfVar.b = b();
        return cqfVar;
    }
}
