// default package

/* loaded from: classes.dex */
public final class h2e implements f5e {
    public final gtd a;
    public final t8e b;
    public final upd c;

    public h2e(t8e t8eVar, upd updVar, gtd gtdVar) {
        this.b = t8eVar;
        updVar.getClass();
        this.c = updVar;
        this.a = gtdVar;
    }

    @Override // f5e
    public final Object a() {
        return ((etd) this.a.a(5)).c();
    }

    @Override // f5e
    public final void b(Object obj) {
        this.b.getClass();
        ((gtd) obj).zzjp.d = false;
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // f5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, eld eldVar) {
        gtd gtdVar = (gtd) obj;
        n8e n8eVar = gtdVar.zzjp;
        if (n8eVar == n8e.e) {
            n8eVar = n8e.b();
            gtdVar.zzjp = n8eVar;
        }
        n8e n8eVar2 = n8eVar;
        while (i < i2) {
            int d = eaf.d(bArr, i, eldVar);
            int i3 = eldVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                eld eldVar2 = eldVar;
                i = (i3 & 7) == 2 ? eaf.b(i3, bArr2, d, i4, n8eVar2, eldVar2) : eaf.a(i3, bArr2, d, i4, eldVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                eld eldVar3 = eldVar;
                int i6 = 0;
                pnd pndVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = eaf.d(bArr3, d, eldVar3);
                    int i7 = eldVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = eaf.i(bArr3, i, eldVar3);
                            pndVar = (pnd) eldVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = eaf.a(i7, bArr3, i, i5, eldVar3);
                        }
                    } else if (i9 == 0) {
                        d = eaf.d(bArr3, i, eldVar3);
                        i6 = eldVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (pndVar != null) {
                    n8eVar2.a((i6 << 3) | 2, pndVar);
                }
                bArr = bArr3;
                i2 = i5;
                eldVar = eldVar3;
            }
        }
        if (i != i2) {
            throw gvd.b();
        }
    }

    @Override // f5e
    public final void d(gtd gtdVar, gtd gtdVar2) {
        q5e.a(this.b, gtdVar, gtdVar2);
    }

    @Override // f5e
    public final int e(gtd gtdVar) {
        this.b.getClass();
        return gtdVar.zzjp.hashCode();
    }

    @Override // f5e
    public final boolean f(gtd gtdVar, gtd gtdVar2) {
        this.b.getClass();
        return gtdVar.zzjp.equals(gtdVar2.zzjp);
    }

    @Override // f5e
    public final boolean g(Object obj) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }
}
