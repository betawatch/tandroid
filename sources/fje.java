// default package

/* loaded from: classes.dex */
public final class fje implements cme {
    public final eae a;
    public final qpe b;
    public final r6e c;

    public fje(qpe qpeVar, r6e r6eVar, eae eaeVar) {
        this.b = qpeVar;
        r6eVar.getClass();
        this.c = r6eVar;
        this.a = eaeVar;
    }

    @Override // cme
    public final Object a() {
        return ((cae) this.a.a(5)).c();
    }

    @Override // cme
    public final void b(Object obj) {
        this.b.getClass();
        ((eae) obj).zzjp.d = false;
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // cme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, d2e d2eVar) {
        eae eaeVar = (eae) obj;
        kpe kpeVar = eaeVar.zzjp;
        if (kpeVar == kpe.e) {
            kpeVar = kpe.b();
            eaeVar.zzjp = kpeVar;
        }
        kpe kpeVar2 = kpeVar;
        while (i < i2) {
            int d = dsf.d(bArr, i, d2eVar);
            int i3 = d2eVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                d2e d2eVar2 = d2eVar;
                i = (i3 & 7) == 2 ? dsf.b(i3, bArr2, d, i4, kpeVar2, d2eVar2) : dsf.a(i3, bArr2, d, i4, d2eVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                d2e d2eVar3 = d2eVar;
                int i6 = 0;
                m4e m4eVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = dsf.d(bArr3, d, d2eVar3);
                    int i7 = d2eVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = dsf.i(bArr3, i, d2eVar3);
                            m4eVar = (m4e) d2eVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = dsf.a(i7, bArr3, i, i5, d2eVar3);
                        }
                    } else if (i9 == 0) {
                        d = dsf.d(bArr3, i, d2eVar3);
                        i6 = d2eVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (m4eVar != null) {
                    kpeVar2.a((i6 << 3) | 2, m4eVar);
                }
                bArr = bArr3;
                i2 = i5;
                d2eVar = d2eVar3;
            }
        }
        if (i != i2) {
            throw ece.b();
        }
    }

    @Override // cme
    public final void d(eae eaeVar, eae eaeVar2) {
        nme.a(this.b, eaeVar, eaeVar2);
    }

    @Override // cme
    public final int e(eae eaeVar) {
        this.b.getClass();
        return eaeVar.zzjp.hashCode();
    }

    @Override // cme
    public final boolean f(eae eaeVar, eae eaeVar2) {
        this.b.getClass();
        return eaeVar.zzjp.equals(eaeVar2.zzjp);
    }

    @Override // cme
    public final boolean g(Object obj) {
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }
}
