// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class raf implements pcf {
    public final ite a;
    public final eff b;
    public final o0f c;

    public raf(eff effVar, o0f o0fVar, ite iteVar) {
        this.b = effVar;
        o0fVar.getClass();
        this.c = o0fVar;
        this.a = iteVar;
    }

    @Override // pcf
    public final boolean a(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // pcf
    public final void b(Object obj) {
        this.b.getClass();
        ((f3f) obj).zzb.e = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // pcf
    public final void c(Object obj, byte[] bArr, int i, int i2, oqd oqdVar) {
        f3f f3fVar = (f3f) obj;
        if (f3fVar.zzb == iff.f) {
            f3fVar.zzb = iff.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // pcf
    public final void d(f3f f3fVar, f3f f3fVar2) {
        xcf.h(this.b, f3fVar, f3fVar2);
    }

    @Override // pcf
    public final void e(Object obj, xid xidVar) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // pcf
    public final boolean f(f3f f3fVar, f3f f3fVar2) {
        this.b.getClass();
        return f3fVar.zzb.equals(f3fVar2.zzb);
    }

    @Override // pcf
    public final int g(f3f f3fVar) {
        this.b.getClass();
        return f3fVar.zzb.hashCode();
    }

    @Override // pcf
    public final Object zza() {
        return ((b3f) ((f3f) this.a).d(5)).e();
    }

    @Override // pcf
    public final int zzb(Object obj) {
        this.b.getClass();
        iff iffVar = ((f3f) obj).zzb;
        int i = iffVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < iffVar.a; i3++) {
            int i4 = iffVar.b[i3] >>> 3;
            i2 += dze.i(3, (kye) iffVar.c[i3]) + dze.s(2, i4) + (dze.t(8) << 1);
        }
        iffVar.d = i2;
        return i2;
    }
}
