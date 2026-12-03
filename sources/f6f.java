// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class f6f implements e8f {
    public final xoe a;
    public final uaf b;
    public final dwe c;

    public f6f(uaf uafVar, dwe dweVar, xoe xoeVar) {
        this.b = uafVar;
        dweVar.getClass();
        this.c = dweVar;
        this.a = xoeVar;
    }

    @Override // e8f
    public final boolean a(Object obj) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override // e8f
    public final void b(Object obj) {
        this.b.getClass();
        ((uye) obj).zzb.e = false;
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override // e8f
    public final void c(Object obj, byte[] bArr, int i, int i2, dmd dmdVar) {
        uye uyeVar = (uye) obj;
        if (uyeVar.zzb == yaf.f) {
            uyeVar.zzb = yaf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // e8f
    public final void d(Object obj, yc9 yc9Var) {
        this.c.getClass();
        zt2.u(obj);
        throw null;
    }

    @Override // e8f
    public final void e(uye uyeVar, uye uyeVar2) {
        n8f.h(this.b, uyeVar, uyeVar2);
    }

    @Override // e8f
    public final boolean f(uye uyeVar, uye uyeVar2) {
        this.b.getClass();
        return uyeVar.zzb.equals(uyeVar2.zzb);
    }

    @Override // e8f
    public final int g(uye uyeVar) {
        this.b.getClass();
        return uyeVar.zzb.hashCode();
    }

    @Override // e8f
    public final Object zza() {
        return ((qye) ((uye) this.a).d(5)).e();
    }

    @Override // e8f
    public final int zzb(Object obj) {
        this.b.getClass();
        yaf yafVar = ((uye) obj).zzb;
        int i = yafVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yafVar.a; i3++) {
            int i4 = yafVar.b[i3] >>> 3;
            i2 += sue.i(3, (zte) yafVar.c[i3]) + sue.s(2, i4) + (sue.t(8) << 1);
        }
        yafVar.d = i2;
        return i2;
    }
}
