// default package

/* loaded from: classes.dex */
public final class f2g implements d5g {
    public final ftf a;
    public final r8g b;
    public final spf c;

    public f2g(r8g r8gVar, spf spfVar, ftf ftfVar) {
        this.b = r8gVar;
        spfVar.getClass();
        this.c = spfVar;
        this.a = ftfVar;
    }

    @Override // d5g
    public final Object a() {
        return ((dtf) this.a.a(5)).c();
    }

    @Override // d5g
    public final void b(Object obj) {
        this.b.getClass();
        ((ftf) obj).zzjp.d = false;
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // d5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, elf elfVar) {
        ftf ftfVar = (ftf) obj;
        l8g l8gVar = ftfVar.zzjp;
        if (l8gVar == l8g.e) {
            l8gVar = l8g.b();
            ftfVar.zzjp = l8gVar;
        }
        l8g l8gVar2 = l8gVar;
        while (i < i2) {
            int d = lbh.d(bArr, i, elfVar);
            int i3 = elfVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                elf elfVar2 = elfVar;
                i = (i3 & 7) == 2 ? lbh.b(i3, bArr2, d, i4, l8gVar2, elfVar2) : lbh.a(i3, bArr2, d, i4, elfVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                elf elfVar3 = elfVar;
                int i6 = 0;
                nnf nnfVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = lbh.d(bArr3, d, elfVar3);
                    int i7 = elfVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = lbh.i(bArr3, i, elfVar3);
                            nnfVar = (nnf) elfVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = lbh.a(i7, bArr3, i, i5, elfVar3);
                        }
                    } else if (i9 == 0) {
                        d = lbh.d(bArr3, i, elfVar3);
                        i6 = elfVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (nnfVar != null) {
                    l8gVar2.a((i6 << 3) | 2, nnfVar);
                }
                bArr = bArr3;
                i2 = i5;
                elfVar = elfVar3;
            }
        }
        if (i != i2) {
            throw fvf.b();
        }
    }

    @Override // d5g
    public final void d(ftf ftfVar, ftf ftfVar2) {
        o5g.a(this.b, ftfVar, ftfVar2);
    }

    @Override // d5g
    public final int e(ftf ftfVar) {
        this.b.getClass();
        return ftfVar.zzjp.hashCode();
    }

    @Override // d5g
    public final boolean f(ftf ftfVar, ftf ftfVar2) {
        this.b.getClass();
        return ftfVar.zzjp.equals(ftfVar2.zzjp);
    }

    @Override // d5g
    public final boolean g(Object obj) {
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }
}
