// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class taf implements rcf {
    public final kte a;
    public final gff b;
    public final q0f c;

    public taf(gff gffVar, q0f q0fVar, kte kteVar) {
        this.b = gffVar;
        q0fVar.getClass();
        this.c = q0fVar;
        this.a = kteVar;
    }

    @Override // rcf
    public final boolean a(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // rcf
    public final void b(Object obj) {
        this.b.getClass();
        ((h3f) obj).zzb.e = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // rcf
    public final void c(Object obj, byte[] bArr, int i, int i2, qqd qqdVar) {
        h3f h3fVar = (h3f) obj;
        if (h3fVar.zzb == kff.f) {
            h3fVar.zzb = kff.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rcf
    public final void d(h3f h3fVar, h3f h3fVar2) {
        zcf.h(this.b, h3fVar, h3fVar2);
    }

    @Override // rcf
    public final void e(Object obj, zid zidVar) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // rcf
    public final boolean f(h3f h3fVar, h3f h3fVar2) {
        this.b.getClass();
        return h3fVar.zzb.equals(h3fVar2.zzb);
    }

    @Override // rcf
    public final int g(h3f h3fVar) {
        this.b.getClass();
        return h3fVar.zzb.hashCode();
    }

    @Override // rcf
    public final Object zza() {
        return ((d3f) ((h3f) this.a).d(5)).e();
    }

    @Override // rcf
    public final int zzb(Object obj) {
        this.b.getClass();
        kff kffVar = ((h3f) obj).zzb;
        int i = kffVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < kffVar.a; i3++) {
            int i4 = kffVar.b[i3] >>> 3;
            i2 += fze.i(3, (mye) kffVar.c[i3]) + fze.s(2, i4) + (fze.t(8) << 1);
        }
        kffVar.d = i2;
        return i2;
    }
}
