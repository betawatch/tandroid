// default package

/* loaded from: classes.dex */
public final class g2e implements e5e {
    public final ftd a;
    public final s8e b;
    public final tpd c;

    public g2e(s8e s8eVar, tpd tpdVar, ftd ftdVar) {
        this.b = s8eVar;
        tpdVar.getClass();
        this.c = tpdVar;
        this.a = ftdVar;
    }

    @Override // e5e
    public final Object a() {
        return ((dtd) this.a.a(5)).c();
    }

    @Override // e5e
    public final void b(Object obj) {
        this.b.getClass();
        ((ftd) obj).zzjp.d = false;
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // e5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, dld dldVar) {
        ftd ftdVar = (ftd) obj;
        m8e m8eVar = ftdVar.zzjp;
        if (m8eVar == m8e.e) {
            m8eVar = m8e.b();
            ftdVar.zzjp = m8eVar;
        }
        m8e m8eVar2 = m8eVar;
        while (i < i2) {
            int d = daf.d(bArr, i, dldVar);
            int i3 = dldVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                dld dldVar2 = dldVar;
                i = (i3 & 7) == 2 ? daf.b(i3, bArr2, d, i4, m8eVar2, dldVar2) : daf.a(i3, bArr2, d, i4, dldVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                dld dldVar3 = dldVar;
                int i6 = 0;
                ond ondVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = daf.d(bArr3, d, dldVar3);
                    int i7 = dldVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = daf.i(bArr3, i, dldVar3);
                            ondVar = (ond) dldVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = daf.a(i7, bArr3, i, i5, dldVar3);
                        }
                    } else if (i9 == 0) {
                        d = daf.d(bArr3, i, dldVar3);
                        i6 = dldVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (ondVar != null) {
                    m8eVar2.a((i6 << 3) | 2, ondVar);
                }
                bArr = bArr3;
                i2 = i5;
                dldVar = dldVar3;
            }
        }
        if (i != i2) {
            throw fvd.b();
        }
    }

    @Override // e5e
    public final void d(ftd ftdVar, ftd ftdVar2) {
        p5e.a(this.b, ftdVar, ftdVar2);
    }

    @Override // e5e
    public final int e(ftd ftdVar) {
        this.b.getClass();
        return ftdVar.zzjp.hashCode();
    }

    @Override // e5e
    public final boolean f(ftd ftdVar, ftd ftdVar2) {
        this.b.getClass();
        return ftdVar.zzjp.equals(ftdVar2.zzjp);
    }

    @Override // e5e
    public final boolean g(Object obj) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }
}
