// default package

/* loaded from: classes.dex */
public final class t7e implements qae {
    public final ryd a;
    public final eee b;
    public final fvd c;

    public t7e(eee eeeVar, fvd fvdVar, ryd rydVar) {
        this.b = eeeVar;
        fvdVar.getClass();
        this.c = fvdVar;
        this.a = rydVar;
    }

    @Override // qae
    public final Object a() {
        return ((pyd) this.a.a(5)).c();
    }

    @Override // qae
    public final void b(Object obj) {
        this.b.getClass();
        ((ryd) obj).zzjp.d = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // qae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, qqd qqdVar) {
        ryd rydVar = (ryd) obj;
        yde ydeVar = rydVar.zzjp;
        if (ydeVar == yde.e) {
            ydeVar = yde.b();
            rydVar.zzjp = ydeVar;
        }
        yde ydeVar2 = ydeVar;
        while (i < i2) {
            int d = ggf.d(bArr, i, qqdVar);
            int i3 = qqdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                qqd qqdVar2 = qqdVar;
                i = (i3 & 7) == 2 ? ggf.b(i3, bArr2, d, i4, ydeVar2, qqdVar2) : ggf.a(i3, bArr2, d, i4, qqdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                qqd qqdVar3 = qqdVar;
                int i6 = 0;
                atd atdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ggf.d(bArr3, d, qqdVar3);
                    int i7 = qqdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ggf.i(bArr3, i, qqdVar3);
                            atdVar = (atd) qqdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ggf.a(i7, bArr3, i, i5, qqdVar3);
                        }
                    } else if (i9 == 0) {
                        d = ggf.d(bArr3, i, qqdVar3);
                        i6 = qqdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (atdVar != null) {
                    ydeVar2.a((i6 << 3) | 2, atdVar);
                }
                bArr = bArr3;
                i2 = i5;
                qqdVar = qqdVar3;
            }
        }
        if (i != i2) {
            throw r0e.b();
        }
    }

    @Override // qae
    public final void d(ryd rydVar, ryd rydVar2) {
        bbe.a(this.b, rydVar, rydVar2);
    }

    @Override // qae
    public final int e(ryd rydVar) {
        this.b.getClass();
        return rydVar.zzjp.hashCode();
    }

    @Override // qae
    public final boolean f(ryd rydVar, ryd rydVar2) {
        this.b.getClass();
        return rydVar.zzjp.equals(rydVar2.zzjp);
    }

    @Override // qae
    public final boolean g(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
