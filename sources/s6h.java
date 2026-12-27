// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s6h implements q8h {
    public final kpg a;
    public final fbh b;
    public final qwg c;

    public s6h(fbh fbhVar, qwg qwgVar, kpg kpgVar) {
        this.b = fbhVar;
        qwgVar.getClass();
        this.c = qwgVar;
        this.a = kpgVar;
    }

    @Override // q8h
    public final boolean a(Object obj) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // q8h
    public final void b(Object obj) {
        this.b.getClass();
        ((hzg) obj).zzb.e = false;
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // q8h
    public final void c(Object obj, byte[] bArr, int i, int i2, tmf tmfVar) {
        hzg hzgVar = (hzg) obj;
        if (hzgVar.zzb == jbh.f) {
            hzgVar.zzb = jbh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // q8h
    public final void d(hzg hzgVar, hzg hzgVar2) {
        y8h.h(this.b, hzgVar, hzgVar2);
    }

    @Override // q8h
    public final void e(Object obj, tgf tgfVar) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override // q8h
    public final boolean f(hzg hzgVar, hzg hzgVar2) {
        this.b.getClass();
        return hzgVar.zzb.equals(hzgVar2.zzb);
    }

    @Override // q8h
    public final int g(hzg hzgVar) {
        this.b.getClass();
        return hzgVar.zzb.hashCode();
    }

    @Override // q8h
    public final Object zza() {
        return ((dzg) ((hzg) this.a).d(5)).e();
    }

    @Override // q8h
    public final int zzb(Object obj) {
        this.b.getClass();
        jbh jbhVar = ((hzg) obj).zzb;
        int i = jbhVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < jbhVar.a; i3++) {
            int i4 = jbhVar.b[i3] >>> 3;
            i2 += fvg.i(3, (mug) jbhVar.c[i3]) + fvg.s(2, i4) + (fvg.t(8) << 1);
        }
        jbhVar.d = i2;
        return i2;
    }
}
