// default package

/* loaded from: classes.dex */
public final class bug implements zwg {
    public final blg a;
    public final n0h b;
    public final phg c;

    public bug(n0h n0hVar, phg phgVar, blg blgVar) {
        this.b = n0hVar;
        phgVar.getClass();
        this.c = phgVar;
        this.a = blgVar;
    }

    @Override // zwg
    public final Object a() {
        return ((zkg) this.a.a(5)).c();
    }

    @Override // zwg
    public final void b(Object obj) {
        this.b.getClass();
        ((blg) obj).zzjp.d = false;
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // zwg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, bdg bdgVar) {
        blg blgVar = (blg) obj;
        h0h h0hVar = blgVar.zzjp;
        if (h0hVar == h0h.e) {
            h0hVar = h0h.b();
            blgVar.zzjp = h0hVar;
        }
        h0h h0hVar2 = h0hVar;
        while (i < i2) {
            int d = r3i.d(bArr, i, bdgVar);
            int i3 = bdgVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                bdg bdgVar2 = bdgVar;
                i = (i3 & 7) == 2 ? r3i.b(i3, bArr2, d, i4, h0hVar2, bdgVar2) : r3i.a(i3, bArr2, d, i4, bdgVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                bdg bdgVar3 = bdgVar;
                int i6 = 0;
                ifg ifgVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = r3i.d(bArr3, d, bdgVar3);
                    int i7 = bdgVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = r3i.i(bArr3, i, bdgVar3);
                            ifgVar = (ifg) bdgVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = r3i.a(i7, bArr3, i, i5, bdgVar3);
                        }
                    } else if (i9 == 0) {
                        d = r3i.d(bArr3, i, bdgVar3);
                        i6 = bdgVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (ifgVar != null) {
                    h0hVar2.a((i6 << 3) | 2, ifgVar);
                }
                bArr = bArr3;
                i2 = i5;
                bdgVar = bdgVar3;
            }
        }
        if (i != i2) {
            throw bng.b();
        }
    }

    @Override // zwg
    public final void d(blg blgVar, blg blgVar2) {
        kxg.a(this.b, blgVar, blgVar2);
    }

    @Override // zwg
    public final int e(blg blgVar) {
        this.b.getClass();
        return blgVar.zzjp.hashCode();
    }

    @Override // zwg
    public final boolean f(blg blgVar, blg blgVar2) {
        this.b.getClass();
        return blgVar.zzjp.equals(blgVar2.zzjp);
    }

    @Override // zwg
    public final boolean g(Object obj) {
        this.c.getClass();
        du2.u(obj);
        throw null;
    }
}
