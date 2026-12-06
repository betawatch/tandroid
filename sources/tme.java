// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tme implements doe {
    public final v4e a;
    public final djd b;

    public tme(djd djdVar, v4e v4eVar) {
        mpd mpdVar = ebe.a;
        this.b = djdVar;
        this.a = v4eVar;
    }

    @Override // doe
    public final void a(Object obj, byte[] bArr, int i, int i2, fq6 fq6Var) {
        ffe ffeVar = (ffe) obj;
        if (ffeVar.zzc == kre.f) {
            ffeVar.zzc = kre.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doe
    public final boolean b(ffe ffeVar, ffe ffeVar2) {
        return ffeVar.zzc.equals(ffeVar2.zzc);
    }

    @Override // doe
    public final int c(ffe ffeVar) {
        return ffeVar.zzc.hashCode();
    }

    @Override // doe
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doe
    public final int e(ffe ffeVar) {
        kre kreVar = ffeVar.zzc;
        int i = kreVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < kreVar.a; i3++) {
            int i4 = kreVar.b[i3] >>> 3;
            c8e c8eVar = (c8e) kreVar.c[i3];
            int b = f9e.b(8) << 1;
            int b2 = f9e.b(i4) + f9e.b(16);
            int b3 = f9e.b(24);
            int j = c8eVar.j();
            i2 += b + b2 + pvb.g(j, j, b3);
        }
        kreVar.d = i2;
        return i2;
    }

    @Override // doe
    public final void f(Object obj, crd crdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doe
    public final ffe zze() {
        v4e v4eVar = this.a;
        if (v4eVar instanceof ffe) {
            return (ffe) ((ffe) v4eVar).d(4);
        }
        hde hdeVar = (hde) ((ffe) v4eVar).d(5);
        boolean m = hdeVar.b.m();
        ffe ffeVar = hdeVar.b;
        if (!m) {
            return ffeVar;
        }
        ffeVar.getClass();
        lne.c.a(ffeVar.getClass()).zzf(ffeVar);
        ffeVar.j();
        return hdeVar.b;
    }

    @Override // doe
    public final void zzf(Object obj) {
        this.b.getClass();
        kre kreVar = ((ffe) obj).zzc;
        if (kreVar.e) {
            kreVar.e = false;
        }
        mpd mpdVar = ebe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // doe
    public final void zzg(Object obj, Object obj2) {
        roe.o(obj, obj2);
    }
}
