// default package

/* loaded from: classes.dex */
public final class h3e implements e6e {
    public final fud a;
    public final s9e b;
    public final uqd c;

    public h3e(s9e s9eVar, uqd uqdVar, fud fudVar) {
        this.b = s9eVar;
        uqdVar.getClass();
        this.c = uqdVar;
        this.a = fudVar;
    }

    @Override // e6e
    public final Object a() {
        return ((dud) this.a.a(5)).c();
    }

    @Override // e6e
    public final void b(Object obj) {
        this.b.getClass();
        ((fud) obj).zzjp.d = false;
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // e6e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, emd emdVar) {
        fud fudVar = (fud) obj;
        m9e m9eVar = fudVar.zzjp;
        if (m9eVar == m9e.e) {
            m9eVar = m9e.b();
            fudVar.zzjp = m9eVar;
        }
        m9e m9eVar2 = m9eVar;
        while (i < i2) {
            int d = ebf.d(bArr, i, emdVar);
            int i3 = emdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                emd emdVar2 = emdVar;
                i = (i3 & 7) == 2 ? ebf.b(i3, bArr2, d, i4, m9eVar2, emdVar2) : ebf.a(i3, bArr2, d, i4, emdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                emd emdVar3 = emdVar;
                int i6 = 0;
                pod podVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ebf.d(bArr3, d, emdVar3);
                    int i7 = emdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ebf.i(bArr3, i, emdVar3);
                            podVar = (pod) emdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ebf.a(i7, bArr3, i, i5, emdVar3);
                        }
                    } else if (i9 == 0) {
                        d = ebf.d(bArr3, i, emdVar3);
                        i6 = emdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (podVar != null) {
                    m9eVar2.a((i6 << 3) | 2, podVar);
                }
                bArr = bArr3;
                i2 = i5;
                emdVar = emdVar3;
            }
        }
        if (i != i2) {
            throw fwd.b();
        }
    }

    @Override // e6e
    public final void d(fud fudVar, fud fudVar2) {
        p6e.a(this.b, fudVar, fudVar2);
    }

    @Override // e6e
    public final int e(fud fudVar) {
        this.b.getClass();
        return fudVar.zzjp.hashCode();
    }

    @Override // e6e
    public final boolean f(fud fudVar, fud fudVar2) {
        this.b.getClass();
        return fudVar.zzjp.equals(fudVar2.zzjp);
    }

    @Override // e6e
    public final boolean g(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }
}
