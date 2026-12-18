// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rze implements b1f {
    public final she a;
    public final j5d b;

    public rze(j5d j5dVar, she sheVar) {
        qtd qtdVar = coe.a;
        this.b = j5dVar;
        this.a = sheVar;
    }

    @Override // b1f
    public final void a(Object obj, byte[] bArr, int i, int i2, ey6 ey6Var) {
        dse dseVar = (dse) obj;
        if (dseVar.zzc == j4f.f) {
            dseVar.zzc = j4f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // b1f
    public final boolean b(dse dseVar, dse dseVar2) {
        return dseVar.zzc.equals(dseVar2.zzc);
    }

    @Override // b1f
    public final int c(dse dseVar) {
        return dseVar.zzc.hashCode();
    }

    @Override // b1f
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // b1f
    public final int e(dse dseVar) {
        j4f j4fVar = dseVar.zzc;
        int i = j4fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < j4fVar.a; i3++) {
            int i4 = j4fVar.b[i3] >>> 3;
            ale aleVar = (ale) j4fVar.c[i3];
            int b = dme.b(8) << 1;
            int b2 = dme.b(i4) + dme.b(16);
            int b3 = dme.b(24);
            int j = aleVar.j();
            i2 += b + b2 + mke.d(j, j, b3);
        }
        j4fVar.d = i2;
        return i2;
    }

    @Override // b1f
    public final void f(Object obj, grd grdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // b1f
    public final dse zze() {
        she sheVar = this.a;
        if (sheVar instanceof dse) {
            return (dse) ((dse) sheVar).d(4);
        }
        fqe fqeVar = (fqe) ((dse) sheVar).d(5);
        boolean m = fqeVar.b.m();
        dse dseVar = fqeVar.b;
        if (!m) {
            return dseVar;
        }
        dseVar.getClass();
        j0f.c.a(dseVar.getClass()).zzf(dseVar);
        dseVar.j();
        return fqeVar.b;
    }

    @Override // b1f
    public final void zzf(Object obj) {
        this.b.getClass();
        j4f j4fVar = ((dse) obj).zzc;
        if (j4fVar.e) {
            j4fVar.e = false;
        }
        qtd qtdVar = coe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // b1f
    public final void zzg(Object obj, Object obj2) {
        p1f.o(obj, obj2);
    }
}
