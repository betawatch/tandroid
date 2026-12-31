// default package

/* loaded from: classes.dex */
public final class k5h implements h8h {
    public final kwg a;
    public final vbh b;
    public final ysg c;

    public k5h(vbh vbhVar, ysg ysgVar, kwg kwgVar) {
        this.b = vbhVar;
        ysgVar.getClass();
        this.c = ysgVar;
        this.a = kwgVar;
    }

    @Override // h8h
    public final Object a() {
        return ((iwg) this.a.a(5)).c();
    }

    @Override // h8h
    public final void b(Object obj) {
        this.b.getClass();
        ((kwg) obj).zzjp.d = false;
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // h8h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, kog kogVar) {
        kwg kwgVar = (kwg) obj;
        pbh pbhVar = kwgVar.zzjp;
        if (pbhVar == pbh.e) {
            pbhVar = pbh.b();
            kwgVar.zzjp = pbhVar;
        }
        pbh pbhVar2 = pbhVar;
        while (i < i2) {
            int d = yfi.d(bArr, i, kogVar);
            int i3 = kogVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                kog kogVar2 = kogVar;
                i = (i3 & 7) == 2 ? yfi.b(i3, bArr2, d, i4, pbhVar2, kogVar2) : yfi.a(i3, bArr2, d, i4, kogVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                kog kogVar3 = kogVar;
                int i6 = 0;
                tqg tqgVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = yfi.d(bArr3, d, kogVar3);
                    int i7 = kogVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = yfi.i(bArr3, i, kogVar3);
                            tqgVar = (tqg) kogVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = yfi.a(i7, bArr3, i, i5, kogVar3);
                        }
                    } else if (i9 == 0) {
                        d = yfi.d(bArr3, i, kogVar3);
                        i6 = kogVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (tqgVar != null) {
                    pbhVar2.a((i6 << 3) | 2, tqgVar);
                }
                bArr = bArr3;
                i2 = i5;
                kogVar = kogVar3;
            }
        }
        if (i != i2) {
            throw jyg.b();
        }
    }

    @Override // h8h
    public final void d(kwg kwgVar, kwg kwgVar2) {
        s8h.a(this.b, kwgVar, kwgVar2);
    }

    @Override // h8h
    public final int e(kwg kwgVar) {
        this.b.getClass();
        return kwgVar.zzjp.hashCode();
    }

    @Override // h8h
    public final boolean f(kwg kwgVar, kwg kwgVar2) {
        this.b.getClass();
        return kwgVar.zzjp.equals(kwgVar2.zzjp);
    }

    @Override // h8h
    public final boolean g(Object obj) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }
}
