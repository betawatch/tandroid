// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nme implements xne {
    public final q4e a;
    public final xid b;

    public nme(xid xidVar, q4e q4eVar) {
        hpd hpdVar = zae.a;
        this.b = xidVar;
        this.a = q4eVar;
    }

    @Override // xne
    public final void a(Object obj, byte[] bArr, int i, int i2, zp6 zp6Var) {
        afe afeVar = (afe) obj;
        if (afeVar.zzc == fre.f) {
            afeVar.zzc = fre.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xne
    public final boolean b(afe afeVar, afe afeVar2) {
        return afeVar.zzc.equals(afeVar2.zzc);
    }

    @Override // xne
    public final int c(afe afeVar) {
        return afeVar.zzc.hashCode();
    }

    @Override // xne
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xne
    public final int e(afe afeVar) {
        fre freVar = afeVar.zzc;
        int i = freVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < freVar.a; i3++) {
            int i4 = freVar.b[i3] >>> 3;
            x7e x7eVar = (x7e) freVar.c[i3];
            int b = a9e.b(8) << 1;
            int b2 = a9e.b(i4) + a9e.b(16);
            int b3 = a9e.b(24);
            int j = x7eVar.j();
            i2 += b + b2 + wub.g(j, j, b3);
        }
        freVar.d = i2;
        return i2;
    }

    @Override // xne
    public final void f(Object obj, wyd wydVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xne
    public final afe zze() {
        q4e q4eVar = this.a;
        if (q4eVar instanceof afe) {
            return (afe) ((afe) q4eVar).d(4);
        }
        cde cdeVar = (cde) ((afe) q4eVar).d(5);
        boolean m = cdeVar.b.m();
        afe afeVar = cdeVar.b;
        if (!m) {
            return afeVar;
        }
        afeVar.getClass();
        fne.c.a(afeVar.getClass()).zzf(afeVar);
        afeVar.j();
        return cdeVar.b;
    }

    @Override // xne
    public final void zzf(Object obj) {
        this.b.getClass();
        fre freVar = ((afe) obj).zzc;
        if (freVar.e) {
            freVar.e = false;
        }
        hpd hpdVar = zae.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // xne
    public final void zzg(Object obj, Object obj2) {
        loe.o(obj, obj2);
    }
}
