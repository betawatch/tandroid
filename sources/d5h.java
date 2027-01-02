// default package

/* loaded from: classes.dex */
public final class d5h implements a8h {
    public final dwg a;
    public final obh b;
    public final rsg c;

    public d5h(obh obhVar, rsg rsgVar, dwg dwgVar) {
        this.b = obhVar;
        rsgVar.getClass();
        this.c = rsgVar;
        this.a = dwgVar;
    }

    @Override // a8h
    public final Object a() {
        return ((bwg) this.a.a(5)).c();
    }

    @Override // a8h
    public final void b(Object obj) {
        this.b.getClass();
        ((dwg) obj).zzjp.d = false;
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // a8h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, fog fogVar) {
        dwg dwgVar = (dwg) obj;
        ibh ibhVar = dwgVar.zzjp;
        if (ibhVar == ibh.e) {
            ibhVar = ibh.b();
            dwgVar.zzjp = ibhVar;
        }
        ibh ibhVar2 = ibhVar;
        while (i < i2) {
            int d = nii.d(bArr, i, fogVar);
            int i3 = fogVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                fog fogVar2 = fogVar;
                i = (i3 & 7) == 2 ? nii.b(i3, bArr2, d, i4, ibhVar2, fogVar2) : nii.a(i3, bArr2, d, i4, fogVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                fog fogVar3 = fogVar;
                int i6 = 0;
                mqg mqgVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = nii.d(bArr3, d, fogVar3);
                    int i7 = fogVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = nii.k(bArr3, i, fogVar3);
                            mqgVar = (mqg) fogVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = nii.a(i7, bArr3, i, i5, fogVar3);
                        }
                    } else if (i9 == 0) {
                        d = nii.d(bArr3, i, fogVar3);
                        i6 = fogVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (mqgVar != null) {
                    ibhVar2.a((i6 << 3) | 2, mqgVar);
                }
                bArr = bArr3;
                i2 = i5;
                fogVar = fogVar3;
            }
        }
        if (i != i2) {
            throw cyg.b();
        }
    }

    @Override // a8h
    public final void d(dwg dwgVar, dwg dwgVar2) {
        l8h.a(this.b, dwgVar, dwgVar2);
    }

    @Override // a8h
    public final int e(dwg dwgVar) {
        this.b.getClass();
        return dwgVar.zzjp.hashCode();
    }

    @Override // a8h
    public final boolean f(dwg dwgVar, dwg dwgVar2) {
        this.b.getClass();
        return dwgVar.zzjp.equals(dwgVar2.zzjp);
    }

    @Override // a8h
    public final boolean g(Object obj) {
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }
}
