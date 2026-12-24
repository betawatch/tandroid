// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ge7 implements z4a {
    public final gz4 a;
    public final smc b;
    public final sa4 c;

    public ge7(smc smcVar, sa4 sa4Var, gz4 gz4Var) {
        this.b = smcVar;
        sa4Var.getClass();
        this.c = sa4Var;
        this.a = gz4Var;
    }

    @Override // z4a
    public final gz4 a() {
        gz4 gz4Var = this.a;
        return vu8.B(gz4Var) ? gz4Var.i() : ((ez4) gz4Var.c(5)).b();
    }

    @Override // z4a
    public final void b(Object obj, Object obj2) {
        c5a.k(this.b, obj, obj2);
    }

    @Override // z4a
    public final void c(Object obj) {
        this.b.getClass();
        rmc rmcVar = ((gz4) obj).unknownFields;
        if (rmcVar.e) {
            rmcVar.e = false;
        }
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override // z4a
    public final boolean d(Object obj) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override // z4a
    public final boolean e(gz4 gz4Var, gz4 gz4Var2) {
        this.b.getClass();
        return gz4Var.unknownFields.equals(gz4Var2.unknownFields);
    }

    @Override // z4a
    public final int f(gz4 gz4Var) {
        this.b.getClass();
        return gz4Var.unknownFields.hashCode();
    }

    @Override // z4a
    public final void g(Object obj, mnd mndVar) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override // z4a
    public final int h(gz4 gz4Var) {
        this.b.getClass();
        rmc rmcVar = gz4Var.unknownFields;
        int i = rmcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rmcVar.a; i3++) {
            int i4 = rmcVar.b[i3] >>> 3;
            w61 w61Var = (w61) rmcVar.c[i3];
            int h = hn2.h(i4) + hn2.g(2) + (hn2.g(1) << 1);
            int g = hn2.g(3);
            int size = w61Var.size();
            i2 += hn2.h(size) + size + g + h;
        }
        rmcVar.d = i2;
        return i2;
    }

    @Override // z4a
    public final void i(Object obj, lg0 lg0Var, ra4 ra4Var) {
        this.b.getClass();
        smc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
