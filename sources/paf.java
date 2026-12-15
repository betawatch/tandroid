// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class paf implements ncf {
    public final gte a;
    public final cff b;
    public final m0f c;

    public paf(cff cffVar, m0f m0fVar, gte gteVar) {
        this.b = cffVar;
        m0fVar.getClass();
        this.c = m0fVar;
        this.a = gteVar;
    }

    @Override // ncf
    public final boolean a(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // ncf
    public final void b(Object obj) {
        this.b.getClass();
        ((d3f) obj).zzb.e = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // ncf
    public final void c(Object obj, byte[] bArr, int i, int i2, mqd mqdVar) {
        d3f d3fVar = (d3f) obj;
        if (d3fVar.zzb == gff.f) {
            d3fVar.zzb = gff.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ncf
    public final void d(d3f d3fVar, d3f d3fVar2) {
        vcf.h(this.b, d3fVar, d3fVar2);
    }

    @Override // ncf
    public final void e(Object obj, vid vidVar) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // ncf
    public final boolean f(d3f d3fVar, d3f d3fVar2) {
        this.b.getClass();
        return d3fVar.zzb.equals(d3fVar2.zzb);
    }

    @Override // ncf
    public final int g(d3f d3fVar) {
        this.b.getClass();
        return d3fVar.zzb.hashCode();
    }

    @Override // ncf
    public final Object zza() {
        return ((z2f) ((d3f) this.a).d(5)).e();
    }

    @Override // ncf
    public final int zzb(Object obj) {
        this.b.getClass();
        gff gffVar = ((d3f) obj).zzb;
        int i = gffVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < gffVar.a; i3++) {
            int i4 = gffVar.b[i3] >>> 3;
            i2 += bze.i(3, (iye) gffVar.c[i3]) + bze.s(2, i4) + (bze.t(8) << 1);
        }
        gffVar.d = i2;
        return i2;
    }
}
