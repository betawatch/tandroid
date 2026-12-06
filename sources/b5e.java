// default package

/* loaded from: classes.dex */
public final class b5e implements y7e {
    public final zvd a;
    public final mbe b;
    public final osd c;

    public b5e(mbe mbeVar, osd osdVar, zvd zvdVar) {
        this.b = mbeVar;
        osdVar.getClass();
        this.c = osdVar;
        this.a = zvdVar;
    }

    @Override // y7e
    public final Object a() {
        return ((xvd) this.a.a(5)).c();
    }

    @Override // y7e
    public final void b(Object obj) {
        this.b.getClass();
        ((zvd) obj).zzjp.d = false;
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // y7e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, ynd yndVar) {
        zvd zvdVar = (zvd) obj;
        gbe gbeVar = zvdVar.zzjp;
        if (gbeVar == gbe.e) {
            gbeVar = gbe.b();
            zvdVar.zzjp = gbeVar;
        }
        gbe gbeVar2 = gbeVar;
        while (i < i2) {
            int d = ldf.d(bArr, i, yndVar);
            int i3 = yndVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                ynd yndVar2 = yndVar;
                i = (i3 & 7) == 2 ? ldf.b(i3, bArr2, d, i4, gbeVar2, yndVar2) : ldf.a(i3, bArr2, d, i4, yndVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                ynd yndVar3 = yndVar;
                int i6 = 0;
                iqd iqdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ldf.d(bArr3, d, yndVar3);
                    int i7 = yndVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ldf.i(bArr3, i, yndVar3);
                            iqdVar = (iqd) yndVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ldf.a(i7, bArr3, i, i5, yndVar3);
                        }
                    } else if (i9 == 0) {
                        d = ldf.d(bArr3, i, yndVar3);
                        i6 = yndVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (iqdVar != null) {
                    gbeVar2.a((i6 << 3) | 2, iqdVar);
                }
                bArr = bArr3;
                i2 = i5;
                yndVar = yndVar3;
            }
        }
        if (i != i2) {
            throw zxd.b();
        }
    }

    @Override // y7e
    public final void d(zvd zvdVar, zvd zvdVar2) {
        j8e.a(this.b, zvdVar, zvdVar2);
    }

    @Override // y7e
    public final int e(zvd zvdVar) {
        this.b.getClass();
        return zvdVar.zzjp.hashCode();
    }

    @Override // y7e
    public final boolean f(zvd zvdVar, zvd zvdVar2) {
        this.b.getClass();
        return zvdVar.zzjp.equals(zvdVar2.zzjp);
    }

    @Override // y7e
    public final boolean g(Object obj) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }
}
