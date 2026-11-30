// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m2f implements l4f {
    public final ele a;
    public final a7f b;
    public final kse c;

    public m2f(a7f a7fVar, kse kseVar, ele eleVar) {
        this.b = a7fVar;
        kseVar.getClass();
        this.c = kseVar;
        this.a = eleVar;
    }

    @Override // l4f
    public final boolean a(Object obj) {
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override // l4f
    public final void b(Object obj) {
        this.b.getClass();
        ((bve) obj).zzb.e = false;
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override // l4f
    public final void c(Object obj, byte[] bArr, int i, int i2, iid iidVar) {
        bve bveVar = (bve) obj;
        if (bveVar.zzb == e7f.f) {
            bveVar.zzb = e7f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // l4f
    public final void d(bve bveVar, bve bveVar2) {
        t4f.h(this.b, bveVar, bveVar2);
    }

    @Override // l4f
    public final void e(Object obj, dcd dcdVar) {
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override // l4f
    public final boolean f(bve bveVar, bve bveVar2) {
        this.b.getClass();
        return bveVar.zzb.equals(bveVar2.zzb);
    }

    @Override // l4f
    public final int g(bve bveVar) {
        this.b.getClass();
        return bveVar.zzb.hashCode();
    }

    @Override // l4f
    public final Object zza() {
        return ((xue) ((bve) this.a).d(5)).e();
    }

    @Override // l4f
    public final int zzb(Object obj) {
        this.b.getClass();
        e7f e7fVar = ((bve) obj).zzb;
        int i = e7fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < e7fVar.a; i3++) {
            int i4 = e7fVar.b[i3] >>> 3;
            i2 += zqe.i(3, (gqe) e7fVar.c[i3]) + zqe.s(2, i4) + (zqe.t(8) << 1);
        }
        e7fVar.d = i2;
        return i2;
    }
}
