// default package

/* loaded from: classes.dex */
public final class p7e implements mae {
    public final nyd a;
    public final aee b;
    public final bvd c;

    public p7e(aee aeeVar, bvd bvdVar, nyd nydVar) {
        this.b = aeeVar;
        bvdVar.getClass();
        this.c = bvdVar;
        this.a = nydVar;
    }

    @Override // mae
    public final Object a() {
        return ((lyd) this.a.a(5)).c();
    }

    @Override // mae
    public final void b(Object obj) {
        this.b.getClass();
        ((nyd) obj).zzjp.d = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // mae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, mqd mqdVar) {
        nyd nydVar = (nyd) obj;
        ude udeVar = nydVar.zzjp;
        if (udeVar == ude.e) {
            udeVar = ude.b();
            nydVar.zzjp = udeVar;
        }
        ude udeVar2 = udeVar;
        while (i < i2) {
            int d = cgf.d(bArr, i, mqdVar);
            int i3 = mqdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                mqd mqdVar2 = mqdVar;
                i = (i3 & 7) == 2 ? cgf.b(i3, bArr2, d, i4, udeVar2, mqdVar2) : cgf.a(i3, bArr2, d, i4, mqdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                mqd mqdVar3 = mqdVar;
                int i6 = 0;
                wsd wsdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = cgf.d(bArr3, d, mqdVar3);
                    int i7 = mqdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = cgf.i(bArr3, i, mqdVar3);
                            wsdVar = (wsd) mqdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = cgf.a(i7, bArr3, i, i5, mqdVar3);
                        }
                    } else if (i9 == 0) {
                        d = cgf.d(bArr3, i, mqdVar3);
                        i6 = mqdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (wsdVar != null) {
                    udeVar2.a((i6 << 3) | 2, wsdVar);
                }
                bArr = bArr3;
                i2 = i5;
                mqdVar = mqdVar3;
            }
        }
        if (i != i2) {
            throw n0e.b();
        }
    }

    @Override // mae
    public final void d(nyd nydVar, nyd nydVar2) {
        xae.a(this.b, nydVar, nydVar2);
    }

    @Override // mae
    public final int e(nyd nydVar) {
        this.b.getClass();
        return nydVar.zzjp.hashCode();
    }

    @Override // mae
    public final boolean f(nyd nydVar, nyd nydVar2) {
        this.b.getClass();
        return nydVar.zzjp.equals(nydVar2.zzjp);
    }

    @Override // mae
    public final boolean g(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
