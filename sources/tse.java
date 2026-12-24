// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tse implements due {
    public final vae a;
    public final dpd b;

    public tse(dpd dpdVar, vae vaeVar) {
        mvd mvdVar = fhe.a;
        this.b = dpdVar;
        this.a = vaeVar;
    }

    @Override // due
    public final void a(Object obj, byte[] bArr, int i, int i2, nt6 nt6Var) {
        gle gleVar = (gle) obj;
        if (gleVar.zzc == kxe.f) {
            gleVar.zzc = kxe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // due
    public final void b(Object obj, yfe yfeVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // due
    public final boolean c(gle gleVar, gle gleVar2) {
        return gleVar.zzc.equals(gleVar2.zzc);
    }

    @Override // due
    public final int d(gle gleVar) {
        return gleVar.zzc.hashCode();
    }

    @Override // due
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // due
    public final int f(gle gleVar) {
        kxe kxeVar = gleVar.zzc;
        int i = kxeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < kxeVar.a; i3++) {
            int i4 = kxeVar.b[i3] >>> 3;
            cee ceeVar = (cee) kxeVar.c[i3];
            int b = ffe.b(8) << 1;
            int b2 = ffe.b(i4) + ffe.b(16);
            int b3 = ffe.b(24);
            int j = ceeVar.j();
            i2 += b + b2 + m0c.g(j, j, b3);
        }
        kxeVar.d = i2;
        return i2;
    }

    @Override // due
    public final gle zze() {
        vae vaeVar = this.a;
        if (vaeVar instanceof gle) {
            return (gle) ((gle) vaeVar).d(4);
        }
        ije ijeVar = (ije) ((gle) vaeVar).d(5);
        boolean m = ijeVar.b.m();
        gle gleVar = ijeVar.b;
        if (!m) {
            return gleVar;
        }
        gleVar.getClass();
        lte.c.a(gleVar.getClass()).zzf(gleVar);
        gleVar.j();
        return ijeVar.b;
    }

    @Override // due
    public final void zzf(Object obj) {
        this.b.getClass();
        kxe kxeVar = ((gle) obj).zzc;
        if (kxeVar.e) {
            kxeVar.e = false;
        }
        mvd mvdVar = fhe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // due
    public final void zzg(Object obj, Object obj2) {
        rue.o(obj, obj2);
    }
}
