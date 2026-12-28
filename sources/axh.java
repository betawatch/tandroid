// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class axh implements zyh {
    public final rfh a;
    public final o1i b;
    public final xmh c;

    public axh(o1i o1iVar, xmh xmhVar, rfh rfhVar) {
        this.b = o1iVar;
        xmhVar.getClass();
        this.c = xmhVar;
        this.a = rfhVar;
    }

    @Override // zyh
    public final boolean a(Object obj) {
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override // zyh
    public final void b(Object obj) {
        this.b.getClass();
        ((oph) obj).zzb.e = false;
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override // zyh
    public final void c(Object obj, byte[] bArr, int i, int i2, bdg bdgVar) {
        oph ophVar = (oph) obj;
        if (ophVar.zzb == r1i.f) {
            ophVar.zzb = r1i.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // zyh
    public final void d(Object obj, afe afeVar) {
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override // zyh
    public final void e(oph ophVar, oph ophVar2) {
        hzh.h(this.b, ophVar, ophVar2);
    }

    @Override // zyh
    public final boolean f(oph ophVar, oph ophVar2) {
        this.b.getClass();
        return ophVar.zzb.equals(ophVar2.zzb);
    }

    @Override // zyh
    public final int g(oph ophVar) {
        this.b.getClass();
        return ophVar.zzb.hashCode();
    }

    @Override // zyh
    public final Object zza() {
        return ((kph) ((oph) this.a).d(5)).e();
    }

    @Override // zyh
    public final int zzb(Object obj) {
        this.b.getClass();
        r1i r1iVar = ((oph) obj).zzb;
        int i = r1iVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < r1iVar.a; i3++) {
            int i4 = r1iVar.b[i3] >>> 3;
            i2 += mlh.i(3, (tkh) r1iVar.c[i3]) + mlh.s(2, i4) + (mlh.t(8) << 1);
        }
        r1iVar.d = i2;
        return i2;
    }
}
