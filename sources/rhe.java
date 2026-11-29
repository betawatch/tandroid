// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rhe implements bje {
    public final szd a;
    public final aed b;

    public rhe(aed aedVar, szd szdVar) {
        ikd ikdVar = b6e.a;
        this.b = aedVar;
        this.a = szdVar;
    }

    @Override // bje
    public final void a(Object obj, byte[] bArr, int i, int i2, on6 on6Var) {
        dae daeVar = (dae) obj;
        if (daeVar.zzc == ime.f) {
            daeVar.zzc = ime.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // bje
    public final boolean b(dae daeVar, dae daeVar2) {
        return daeVar.zzc.equals(daeVar2.zzc);
    }

    @Override // bje
    public final int c(dae daeVar) {
        return daeVar.zzc.hashCode();
    }

    @Override // bje
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // bje
    public final void e(Object obj, ha9 ha9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // bje
    public final int f(dae daeVar) {
        ime imeVar = daeVar.zzc;
        int i = imeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < imeVar.a; i3++) {
            int i4 = imeVar.b[i3] >>> 3;
            z2e z2eVar = (z2e) imeVar.c[i3];
            int b = c4e.b(8) << 1;
            int b2 = c4e.b(i4) + c4e.b(16);
            int b3 = c4e.b(24);
            int j = z2eVar.j();
            i2 += b + b2 + yqb.g(j, j, b3);
        }
        imeVar.d = i2;
        return i2;
    }

    @Override // bje
    public final dae zze() {
        szd szdVar = this.a;
        if (szdVar instanceof dae) {
            return (dae) ((dae) szdVar).d(4);
        }
        f8e f8eVar = (f8e) ((dae) szdVar).d(5);
        boolean m = f8eVar.b.m();
        dae daeVar = f8eVar.b;
        if (!m) {
            return daeVar;
        }
        daeVar.getClass();
        jie.c.a(daeVar.getClass()).zzf(daeVar);
        daeVar.j();
        return f8eVar.b;
    }

    @Override // bje
    public final void zzf(Object obj) {
        this.b.getClass();
        ime imeVar = ((dae) obj).zzc;
        if (imeVar.e) {
            imeVar.e = false;
        }
        ikd ikdVar = b6e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // bje
    public final void zzg(Object obj, Object obj2) {
        pje.o(obj, obj2);
    }
}
