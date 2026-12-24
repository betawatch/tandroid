// default package

/* loaded from: classes.dex */
public final class bbe implements yde {
    public final b2e a;
    public final nhe b;
    public final oyd c;

    public bbe(nhe nheVar, oyd oydVar, b2e b2eVar) {
        this.b = nheVar;
        oydVar.getClass();
        this.c = oydVar;
        this.a = b2eVar;
    }

    @Override // yde
    public final Object a() {
        return ((z1e) this.a.a(5)).c();
    }

    @Override // yde
    public final void b(Object obj) {
        this.b.getClass();
        ((b2e) obj).zzjp.d = false;
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // yde
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, ytd ytdVar) {
        b2e b2eVar = (b2e) obj;
        hhe hheVar = b2eVar.zzjp;
        if (hheVar == hhe.e) {
            hheVar = hhe.b();
            b2eVar.zzjp = hheVar;
        }
        hhe hheVar2 = hheVar;
        while (i < i2) {
            int d = ljf.d(bArr, i, ytdVar);
            int i3 = ytdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                ytd ytdVar2 = ytdVar;
                i = (i3 & 7) == 2 ? ljf.b(i3, bArr2, d, i4, hheVar2, ytdVar2) : ljf.a(i3, bArr2, d, i4, ytdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                ytd ytdVar3 = ytdVar;
                int i6 = 0;
                jwd jwdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ljf.d(bArr3, d, ytdVar3);
                    int i7 = ytdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ljf.i(bArr3, i, ytdVar3);
                            jwdVar = (jwd) ytdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ljf.a(i7, bArr3, i, i5, ytdVar3);
                        }
                    } else if (i9 == 0) {
                        d = ljf.d(bArr3, i, ytdVar3);
                        i6 = ytdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (jwdVar != null) {
                    hheVar2.a((i6 << 3) | 2, jwdVar);
                }
                bArr = bArr3;
                i2 = i5;
                ytdVar = ytdVar3;
            }
        }
        if (i != i2) {
            throw b4e.b();
        }
    }

    @Override // yde
    public final void d(b2e b2eVar, b2e b2eVar2) {
        jee.a(this.b, b2eVar, b2eVar2);
    }

    @Override // yde
    public final int e(b2e b2eVar) {
        this.b.getClass();
        return b2eVar.zzjp.hashCode();
    }

    @Override // yde
    public final boolean f(b2e b2eVar, b2e b2eVar2) {
        this.b.getClass();
        return b2eVar.zzjp.equals(b2eVar2.zzjp);
    }

    @Override // yde
    public final boolean g(Object obj) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }
}
