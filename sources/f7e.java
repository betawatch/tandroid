// default package

/* loaded from: classes.dex */
public final class f7e implements cae {
    public final dyd a;
    public final qde b;
    public final rud c;

    public f7e(qde qdeVar, rud rudVar, dyd dydVar) {
        this.b = qdeVar;
        rudVar.getClass();
        this.c = rudVar;
        this.a = dydVar;
    }

    @Override // cae
    public final Object a() {
        return ((byd) this.a.a(5)).c();
    }

    @Override // cae
    public final void b(Object obj) {
        this.b.getClass();
        ((dyd) obj).zzjp.d = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // cae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, cqd cqdVar) {
        dyd dydVar = (dyd) obj;
        kde kdeVar = dydVar.zzjp;
        if (kdeVar == kde.e) {
            kdeVar = kde.b();
            dydVar.zzjp = kdeVar;
        }
        kde kdeVar2 = kdeVar;
        while (i < i2) {
            int d = sff.d(bArr, i, cqdVar);
            int i3 = cqdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                cqd cqdVar2 = cqdVar;
                i = (i3 & 7) == 2 ? sff.b(i3, bArr2, d, i4, kdeVar2, cqdVar2) : sff.a(i3, bArr2, d, i4, cqdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                cqd cqdVar3 = cqdVar;
                int i6 = 0;
                msd msdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = sff.d(bArr3, d, cqdVar3);
                    int i7 = cqdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = sff.i(bArr3, i, cqdVar3);
                            msdVar = (msd) cqdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = sff.a(i7, bArr3, i, i5, cqdVar3);
                        }
                    } else if (i9 == 0) {
                        d = sff.d(bArr3, i, cqdVar3);
                        i6 = cqdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (msdVar != null) {
                    kdeVar2.a((i6 << 3) | 2, msdVar);
                }
                bArr = bArr3;
                i2 = i5;
                cqdVar = cqdVar3;
            }
        }
        if (i != i2) {
            throw d0e.b();
        }
    }

    @Override // cae
    public final void d(dyd dydVar, dyd dydVar2) {
        nae.a(this.b, dydVar, dydVar2);
    }

    @Override // cae
    public final int e(dyd dydVar) {
        this.b.getClass();
        return dydVar.zzjp.hashCode();
    }

    @Override // cae
    public final boolean f(dyd dydVar, dyd dydVar2) {
        this.b.getClass();
        return dydVar.zzjp.equals(dydVar2.zzjp);
    }

    @Override // cae
    public final boolean g(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
