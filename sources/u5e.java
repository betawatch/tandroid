// default package

/* loaded from: classes.dex */
public final class u5e implements r8e {
    public final swd a;
    public final fce b;
    public final gtd c;

    public u5e(fce fceVar, gtd gtdVar, swd swdVar) {
        this.b = fceVar;
        gtdVar.getClass();
        this.c = gtdVar;
        this.a = swdVar;
    }

    @Override // r8e
    public final Object a() {
        return ((qwd) this.a.a(5)).c();
    }

    @Override // r8e
    public final void b(Object obj) {
        this.b.getClass();
        ((swd) obj).zzjp.d = false;
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // r8e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, rod rodVar) {
        swd swdVar = (swd) obj;
        zbe zbeVar = swdVar.zzjp;
        if (zbeVar == zbe.e) {
            zbeVar = zbe.b();
            swdVar.zzjp = zbeVar;
        }
        zbe zbeVar2 = zbeVar;
        while (i < i2) {
            int d = hef.d(bArr, i, rodVar);
            int i3 = rodVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                rod rodVar2 = rodVar;
                i = (i3 & 7) == 2 ? hef.b(i3, bArr2, d, i4, zbeVar2, rodVar2) : hef.a(i3, bArr2, d, i4, rodVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                rod rodVar3 = rodVar;
                int i6 = 0;
                brd brdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = hef.d(bArr3, d, rodVar3);
                    int i7 = rodVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = hef.i(bArr3, i, rodVar3);
                            brdVar = (brd) rodVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = hef.a(i7, bArr3, i, i5, rodVar3);
                        }
                    } else if (i9 == 0) {
                        d = hef.d(bArr3, i, rodVar3);
                        i6 = rodVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (brdVar != null) {
                    zbeVar2.a((i6 << 3) | 2, brdVar);
                }
                bArr = bArr3;
                i2 = i5;
                rodVar = rodVar3;
            }
        }
        if (i != i2) {
            throw syd.b();
        }
    }

    @Override // r8e
    public final void d(swd swdVar, swd swdVar2) {
        c9e.a(this.b, swdVar, swdVar2);
    }

    @Override // r8e
    public final int e(swd swdVar) {
        this.b.getClass();
        return swdVar.zzjp.hashCode();
    }

    @Override // r8e
    public final boolean f(swd swdVar, swd swdVar2) {
        this.b.getClass();
        return swdVar.zzjp.equals(swdVar2.zzjp);
    }

    @Override // r8e
    public final boolean g(Object obj) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }
}
