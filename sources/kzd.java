// default package

/* loaded from: classes.dex */
public final class kzd implements i2e {
    public final jqd a;
    public final w5e b;
    public final xmd c;

    public kzd(w5e w5eVar, xmd xmdVar, jqd jqdVar) {
        this.b = w5eVar;
        xmdVar.getClass();
        this.c = xmdVar;
        this.a = jqdVar;
    }

    @Override // i2e
    public final Object a() {
        return ((hqd) this.a.a(5)).c();
    }

    @Override // i2e
    public final void b(Object obj) {
        this.b.getClass();
        ((jqd) obj).zzjp.d = false;
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // i2e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, iid iidVar) {
        jqd jqdVar = (jqd) obj;
        q5e q5eVar = jqdVar.zzjp;
        if (q5eVar == q5e.e) {
            q5eVar = q5e.b();
            jqdVar.zzjp = q5eVar;
        }
        q5e q5eVar2 = q5eVar;
        while (i < i2) {
            int d = g7f.d(bArr, i, iidVar);
            int i3 = iidVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                iid iidVar2 = iidVar;
                i = (i3 & 7) == 2 ? g7f.b(i3, bArr2, d, i4, q5eVar2, iidVar2) : g7f.a(i3, bArr2, d, i4, iidVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                iid iidVar3 = iidVar;
                int i6 = 0;
                skd skdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = g7f.d(bArr3, d, iidVar3);
                    int i7 = iidVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = g7f.i(bArr3, i, iidVar3);
                            skdVar = (skd) iidVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = g7f.a(i7, bArr3, i, i5, iidVar3);
                        }
                    } else if (i9 == 0) {
                        d = g7f.d(bArr3, i, iidVar3);
                        i6 = iidVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (skdVar != null) {
                    q5eVar2.a((i6 << 3) | 2, skdVar);
                }
                bArr = bArr3;
                i2 = i5;
                iidVar = iidVar3;
            }
        }
        if (i != i2) {
            throw jsd.b();
        }
    }

    @Override // i2e
    public final void d(jqd jqdVar, jqd jqdVar2) {
        t2e.a(this.b, jqdVar, jqdVar2);
    }

    @Override // i2e
    public final int e(jqd jqdVar) {
        this.b.getClass();
        return jqdVar.zzjp.hashCode();
    }

    @Override // i2e
    public final boolean f(jqd jqdVar, jqd jqdVar2) {
        this.b.getClass();
        return jqdVar.zzjp.equals(jqdVar2.zzjp);
    }

    @Override // i2e
    public final boolean g(Object obj) {
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }
}
