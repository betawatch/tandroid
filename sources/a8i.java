// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a8i implements aai {
    public final sqh a;
    public final oci b;
    public final yxh c;

    public a8i(oci ociVar, yxh yxhVar, sqh sqhVar) {
        this.b = ociVar;
        yxhVar.getClass();
        this.c = yxhVar;
        this.a = sqhVar;
    }

    @Override // aai
    public final boolean a(Object obj) {
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // aai
    public final void b(Object obj) {
        this.b.getClass();
        ((p0i) obj).zzb.e = false;
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // aai
    public final void c(Object obj, byte[] bArr, int i, int i2, fog fogVar) {
        p0i p0iVar = (p0i) obj;
        if (p0iVar.zzb == sci.f) {
            p0iVar.zzb = sci.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // aai
    public final boolean d(p0i p0iVar, p0i p0iVar2) {
        this.b.getClass();
        return p0iVar.zzb.equals(p0iVar2.zzb);
    }

    @Override // aai
    public final void e(p0i p0iVar, p0i p0iVar2) {
        iai.h(this.b, p0iVar, p0iVar2);
    }

    @Override // aai
    public final int f(p0i p0iVar) {
        this.b.getClass();
        return p0iVar.zzb.hashCode();
    }

    @Override // aai
    public final void g(Object obj, cla claVar) {
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // aai
    public final Object zza() {
        return ((l0i) ((p0i) this.a).d(5)).e();
    }

    @Override // aai
    public final int zzb(Object obj) {
        this.b.getClass();
        sci sciVar = ((p0i) obj).zzb;
        int i = sciVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sciVar.a; i3++) {
            int i4 = sciVar.b[i3] >>> 3;
            i2 += nwh.i(3, (uvh) sciVar.c[i3]) + nwh.s(2, i4) + (nwh.t(8) << 1);
        }
        sciVar.d = i2;
        return i2;
    }
}
