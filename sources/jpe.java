// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jpe implements tqe {
    public final l7e a;
    public final tld b;

    public jpe(tld tldVar, l7e l7eVar) {
        csd csdVar = ude.a;
        this.b = tldVar;
        this.a = l7eVar;
    }

    @Override // tqe
    public final void a(Object obj, byte[] bArr, int i, int i2, is6 is6Var) {
        vhe vheVar = (vhe) obj;
        if (vheVar.zzc == aue.f) {
            vheVar.zzc = aue.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // tqe
    public final boolean b(vhe vheVar, vhe vheVar2) {
        return vheVar.zzc.equals(vheVar2.zzc);
    }

    @Override // tqe
    public final int c(vhe vheVar) {
        return vheVar.zzc.hashCode();
    }

    @Override // tqe
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // tqe
    public final int e(vhe vheVar) {
        aue aueVar = vheVar.zzc;
        int i = aueVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < aueVar.a; i3++) {
            int i4 = aueVar.b[i3] >>> 3;
            sae saeVar = (sae) aueVar.c[i3];
            int b = vbe.b(8) << 1;
            int b2 = vbe.b(i4) + vbe.b(16);
            int b3 = vbe.b(24);
            int j = saeVar.j();
            i2 += b + b2 + l4c.g(j, j, b3);
        }
        aueVar.d = i2;
        return i2;
    }

    @Override // tqe
    public final void f(Object obj, s89 s89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // tqe
    public final vhe zze() {
        l7e l7eVar = this.a;
        if (l7eVar instanceof vhe) {
            return (vhe) ((vhe) l7eVar).d(4);
        }
        xfe xfeVar = (xfe) ((vhe) l7eVar).d(5);
        boolean m = xfeVar.b.m();
        vhe vheVar = xfeVar.b;
        if (!m) {
            return vheVar;
        }
        vheVar.getClass();
        bqe.c.a(vheVar.getClass()).zzf(vheVar);
        vheVar.j();
        return xfeVar.b;
    }

    @Override // tqe
    public final void zzf(Object obj) {
        this.b.getClass();
        aue aueVar = ((vhe) obj).zzc;
        if (aueVar.e) {
            aueVar.e = false;
        }
        csd csdVar = ude.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // tqe
    public final void zzg(Object obj, Object obj2) {
        hre.o(obj, obj2);
    }
}
