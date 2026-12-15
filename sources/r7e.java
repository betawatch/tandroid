// default package

/* loaded from: classes.dex */
public final class r7e implements oae {
    public final pyd a;
    public final cee b;
    public final dvd c;

    public r7e(cee ceeVar, dvd dvdVar, pyd pydVar) {
        this.b = ceeVar;
        dvdVar.getClass();
        this.c = dvdVar;
        this.a = pydVar;
    }

    @Override // oae
    public final Object a() {
        return ((nyd) this.a.a(5)).c();
    }

    @Override // oae
    public final void b(Object obj) {
        this.b.getClass();
        ((pyd) obj).zzjp.d = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // oae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, oqd oqdVar) {
        pyd pydVar = (pyd) obj;
        wde wdeVar = pydVar.zzjp;
        if (wdeVar == wde.e) {
            wdeVar = wde.b();
            pydVar.zzjp = wdeVar;
        }
        wde wdeVar2 = wdeVar;
        while (i < i2) {
            int d = egf.d(bArr, i, oqdVar);
            int i3 = oqdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                oqd oqdVar2 = oqdVar;
                i = (i3 & 7) == 2 ? egf.b(i3, bArr2, d, i4, wdeVar2, oqdVar2) : egf.a(i3, bArr2, d, i4, oqdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                oqd oqdVar3 = oqdVar;
                int i6 = 0;
                ysd ysdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = egf.d(bArr3, d, oqdVar3);
                    int i7 = oqdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = egf.i(bArr3, i, oqdVar3);
                            ysdVar = (ysd) oqdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = egf.a(i7, bArr3, i, i5, oqdVar3);
                        }
                    } else if (i9 == 0) {
                        d = egf.d(bArr3, i, oqdVar3);
                        i6 = oqdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (ysdVar != null) {
                    wdeVar2.a((i6 << 3) | 2, ysdVar);
                }
                bArr = bArr3;
                i2 = i5;
                oqdVar = oqdVar3;
            }
        }
        if (i != i2) {
            throw p0e.b();
        }
    }

    @Override // oae
    public final void d(pyd pydVar, pyd pydVar2) {
        zae.a(this.b, pydVar, pydVar2);
    }

    @Override // oae
    public final int e(pyd pydVar) {
        this.b.getClass();
        return pydVar.zzjp.hashCode();
    }

    @Override // oae
    public final boolean f(pyd pydVar, pyd pydVar2) {
        this.b.getClass();
        return pydVar.zzjp.equals(pydVar2.zzjp);
    }

    @Override // oae
    public final boolean g(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
