// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sri implements Cloneable {
    public final tri a;
    public tri b;

    public sri(tri triVar) {
        this.a = triVar;
        if (triVar.g()) {
            ld6.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (tri) triVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tri a() {
        tri b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = oti.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new kp2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final tri b() {
        boolean g = this.b.g();
        tri triVar = this.b;
        if (!g) {
            return triVar;
        }
        triVar.getClass();
        oti.c.a(triVar.getClass()).a(triVar);
        triVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        tri triVar = (tri) this.a.h(4, null);
        oti.c.a(triVar.getClass()).d(triVar, this.b);
        this.b = triVar;
    }

    public final Object clone() {
        sri sriVar = (sri) this.a.h(5, null);
        sriVar.b = b();
        return sriVar;
    }
}
