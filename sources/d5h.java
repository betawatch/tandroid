// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d5h implements c7h {
    public final vng a;
    public final q9h b;
    public final bvg c;

    public d5h(q9h q9hVar, bvg bvgVar, vng vngVar) {
        this.b = q9hVar;
        bvgVar.getClass();
        this.c = bvgVar;
        this.a = vngVar;
    }

    @Override // c7h
    public final boolean a(Object obj) {
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // c7h
    public final void b(Object obj) {
        this.b.getClass();
        ((sxg) obj).zzb.e = false;
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // c7h
    public final void c(Object obj, byte[] bArr, int i, int i2, elf elfVar) {
        sxg sxgVar = (sxg) obj;
        if (sxgVar.zzb == u9h.f) {
            sxgVar.zzb = u9h.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // c7h
    public final void d(sxg sxgVar, sxg sxgVar2) {
        j7h.h(this.b, sxgVar, sxgVar2);
    }

    @Override // c7h
    public final void e(Object obj, eff effVar) {
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // c7h
    public final boolean f(sxg sxgVar, sxg sxgVar2) {
        this.b.getClass();
        return sxgVar.zzb.equals(sxgVar2.zzb);
    }

    @Override // c7h
    public final int g(sxg sxgVar) {
        this.b.getClass();
        return sxgVar.zzb.hashCode();
    }

    @Override // c7h
    public final Object zza() {
        return ((oxg) ((sxg) this.a).d(5)).e();
    }

    @Override // c7h
    public final int zzb(Object obj) {
        this.b.getClass();
        u9h u9hVar = ((sxg) obj).zzb;
        int i = u9hVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < u9hVar.a; i3++) {
            int i4 = u9hVar.b[i3] >>> 3;
            i2 += qtg.i(3, (xsg) u9hVar.c[i3]) + qtg.s(2, i4) + (qtg.t(8) << 1);
        }
        u9hVar.d = i2;
        return i2;
    }
}
