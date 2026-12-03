// default package

/* loaded from: classes.dex */
public final class g3e implements d6e {
    public final eud a;
    public final r9e b;
    public final tqd c;

    public g3e(r9e r9eVar, tqd tqdVar, eud eudVar) {
        this.b = r9eVar;
        tqdVar.getClass();
        this.c = tqdVar;
        this.a = eudVar;
    }

    @Override // d6e
    public final Object a() {
        return ((cud) this.a.a(5)).c();
    }

    @Override // d6e
    public final void b(Object obj) {
        this.b.getClass();
        ((eud) obj).zzjp.d = false;
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // d6e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, dmd dmdVar) {
        eud eudVar = (eud) obj;
        l9e l9eVar = eudVar.zzjp;
        if (l9eVar == l9e.e) {
            l9eVar = l9e.b();
            eudVar.zzjp = l9eVar;
        }
        l9e l9eVar2 = l9eVar;
        while (i < i2) {
            int d = dbf.d(bArr, i, dmdVar);
            int i3 = dmdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                dmd dmdVar2 = dmdVar;
                i = (i3 & 7) == 2 ? dbf.b(i3, bArr2, d, i4, l9eVar2, dmdVar2) : dbf.a(i3, bArr2, d, i4, dmdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                dmd dmdVar3 = dmdVar;
                int i6 = 0;
                ood oodVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = dbf.d(bArr3, d, dmdVar3);
                    int i7 = dmdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = dbf.i(bArr3, i, dmdVar3);
                            oodVar = (ood) dmdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = dbf.a(i7, bArr3, i, i5, dmdVar3);
                        }
                    } else if (i9 == 0) {
                        d = dbf.d(bArr3, i, dmdVar3);
                        i6 = dmdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (oodVar != null) {
                    l9eVar2.a((i6 << 3) | 2, oodVar);
                }
                bArr = bArr3;
                i2 = i5;
                dmdVar = dmdVar3;
            }
        }
        if (i != i2) {
            throw ewd.b();
        }
    }

    @Override // d6e
    public final void d(eud eudVar, eud eudVar2) {
        o6e.a(this.b, eudVar, eudVar2);
    }

    @Override // d6e
    public final int e(eud eudVar) {
        this.b.getClass();
        return eudVar.zzjp.hashCode();
    }

    @Override // d6e
    public final boolean f(eud eudVar, eud eudVar2) {
        this.b.getClass();
        return eudVar.zzjp.equals(eudVar2.zzjp);
    }

    @Override // d6e
    public final boolean g(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }
}
