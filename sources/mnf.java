// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mnf implements kpf {
    public final e6f a;
    public final zrf b;
    public final kdf c;

    public mnf(zrf zrfVar, kdf kdfVar, e6f e6fVar) {
        this.b = zrfVar;
        kdfVar.getClass();
        this.c = kdfVar;
        this.a = e6fVar;
    }

    @Override // kpf
    public final boolean a(Object obj) {
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // kpf
    public final void b(Object obj) {
        this.b.getClass();
        ((bgf) obj).zzb.e = false;
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // kpf
    public final void c(Object obj, byte[] bArr, int i, int i2, m3e m3eVar) {
        bgf bgfVar = (bgf) obj;
        if (bgfVar.zzb == dsf.f) {
            bgfVar.zzb = dsf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kpf
    public final void d(Object obj, hee heeVar) {
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    @Override // kpf
    public final void e(bgf bgfVar, bgf bgfVar2) {
        spf.h(this.b, bgfVar, bgfVar2);
    }

    @Override // kpf
    public final boolean f(bgf bgfVar, bgf bgfVar2) {
        this.b.getClass();
        return bgfVar.zzb.equals(bgfVar2.zzb);
    }

    @Override // kpf
    public final int g(bgf bgfVar) {
        this.b.getClass();
        return bgfVar.zzb.hashCode();
    }

    @Override // kpf
    public final Object zza() {
        return ((xff) ((bgf) this.a).d(5)).e();
    }

    @Override // kpf
    public final int zzb(Object obj) {
        this.b.getClass();
        dsf dsfVar = ((bgf) obj).zzb;
        int i = dsfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < dsfVar.a; i3++) {
            int i4 = dsfVar.b[i3] >>> 3;
            i2 += zbf.i(3, (gbf) dsfVar.c[i3]) + zbf.s(2, i4) + (zbf.t(8) << 1);
        }
        dsfVar.d = i2;
        return i2;
    }
}
