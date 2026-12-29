// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mfh implements wgh {
    public final qxg a;
    public final klf b;

    public mfh(klf klfVar, qxg qxgVar) {
        rdf rdfVar = z3h.a;
        this.b = klfVar;
        this.a = qxgVar;
    }

    @Override // wgh
    public final void a(Object obj, ovf ovfVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // wgh
    public final void b(Object obj, byte[] bArr, int i, int i2, qt6 qt6Var) {
        a8h a8hVar = (a8h) obj;
        if (a8hVar.zzc == dkh.f) {
            a8hVar.zzc = dkh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // wgh
    public final boolean c(a8h a8hVar, a8h a8hVar2) {
        return a8hVar.zzc.equals(a8hVar2.zzc);
    }

    @Override // wgh
    public final int d(a8h a8hVar) {
        return a8hVar.zzc.hashCode();
    }

    @Override // wgh
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // wgh
    public final int f(a8h a8hVar) {
        dkh dkhVar = a8hVar.zzc;
        int i = dkhVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < dkhVar.a; i3++) {
            int i4 = dkhVar.b[i3] >>> 3;
            x0h x0hVar = (x0h) dkhVar.c[i3];
            int b = a2h.b(8) << 1;
            int b2 = a2h.b(i4) + a2h.b(16);
            int b3 = a2h.b(24);
            int h = x0hVar.h();
            i2 += b + b2 + zkg.d(h, h, b3);
        }
        dkhVar.d = i2;
        return i2;
    }

    @Override // wgh
    public final a8h zze() {
        qxg qxgVar = this.a;
        if (qxgVar instanceof a8h) {
            return (a8h) ((a8h) qxgVar).d(4);
        }
        c6h c6hVar = (c6h) ((a8h) qxgVar).d(5);
        boolean m = c6hVar.b.m();
        a8h a8hVar = c6hVar.b;
        if (!m) {
            return a8hVar;
        }
        a8hVar.getClass();
        egh.c.a(a8hVar.getClass()).zzf(a8hVar);
        a8hVar.j();
        return c6hVar.b;
    }

    @Override // wgh
    public final void zzf(Object obj) {
        this.b.getClass();
        dkh dkhVar = ((a8h) obj).zzc;
        if (dkhVar.e) {
            dkhVar.e = false;
        }
        rdf rdfVar = z3h.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // wgh
    public final void zzg(Object obj, Object obj2) {
        khh.o(obj, obj2);
    }
}
