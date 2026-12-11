// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ene implements ooe {
    public final h5e a;
    public final ojd b;

    public ene(ojd ojdVar, h5e h5eVar) {
        ypd ypdVar = qbe.a;
        this.b = ojdVar;
        this.a = h5eVar;
    }

    @Override // ooe
    public final void a(Object obj, r6d r6dVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ooe
    public final void b(Object obj, byte[] bArr, int i, int i2, lr6 lr6Var) {
        rfe rfeVar = (rfe) obj;
        if (rfeVar.zzc == vre.f) {
            rfeVar.zzc = vre.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ooe
    public final boolean c(rfe rfeVar, rfe rfeVar2) {
        return rfeVar.zzc.equals(rfeVar2.zzc);
    }

    @Override // ooe
    public final int d(rfe rfeVar) {
        return rfeVar.zzc.hashCode();
    }

    @Override // ooe
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ooe
    public final int f(rfe rfeVar) {
        vre vreVar = rfeVar.zzc;
        int i = vreVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < vreVar.a; i3++) {
            int i4 = vreVar.b[i3] >>> 3;
            o8e o8eVar = (o8e) vreVar.c[i3];
            int b = r9e.b(8) << 1;
            int b2 = r9e.b(i4) + r9e.b(16);
            int b3 = r9e.b(24);
            int j = o8eVar.j();
            i2 += b + b2 + gwb.g(j, j, b3);
        }
        vreVar.d = i2;
        return i2;
    }

    @Override // ooe
    public final rfe zze() {
        h5e h5eVar = this.a;
        if (h5eVar instanceof rfe) {
            return (rfe) ((rfe) h5eVar).d(4);
        }
        tde tdeVar = (tde) ((rfe) h5eVar).d(5);
        boolean m = tdeVar.b.m();
        rfe rfeVar = tdeVar.b;
        if (!m) {
            return rfeVar;
        }
        rfeVar.getClass();
        wne.c.a(rfeVar.getClass()).zzf(rfeVar);
        rfeVar.j();
        return tdeVar.b;
    }

    @Override // ooe
    public final void zzf(Object obj) {
        this.b.getClass();
        vre vreVar = ((rfe) obj).zzc;
        if (vreVar.e) {
            vreVar.e = false;
        }
        ypd ypdVar = qbe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ooe
    public final void zzg(Object obj, Object obj2) {
        cpe.o(obj, obj2);
    }
}
