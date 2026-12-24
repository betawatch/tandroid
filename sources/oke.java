// default package

/* loaded from: classes.dex */
public final class oke implements lne {
    public final mbe a;
    public final zqe b;
    public final a8e c;

    public oke(zqe zqeVar, a8e a8eVar, mbe mbeVar) {
        this.b = zqeVar;
        a8eVar.getClass();
        this.c = a8eVar;
        this.a = mbeVar;
    }

    @Override // lne
    public final Object a() {
        return ((kbe) this.a.a(5)).c();
    }

    @Override // lne
    public final void b(Object obj) {
        this.b.getClass();
        ((mbe) obj).zzjp.d = false;
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // lne
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, m3e m3eVar) {
        mbe mbeVar = (mbe) obj;
        tqe tqeVar = mbeVar.zzjp;
        if (tqeVar == tqe.e) {
            tqeVar = tqe.b();
            mbeVar.zzjp = tqeVar;
        }
        tqe tqeVar2 = tqeVar;
        while (i < i2) {
            int d = ltf.d(bArr, i, m3eVar);
            int i3 = m3eVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                m3e m3eVar2 = m3eVar;
                i = (i3 & 7) == 2 ? ltf.b(i3, bArr2, d, i4, tqeVar2, m3eVar2) : ltf.a(i3, bArr2, d, i4, m3eVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                m3e m3eVar3 = m3eVar;
                int i6 = 0;
                v5e v5eVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ltf.d(bArr3, d, m3eVar3);
                    int i7 = m3eVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ltf.i(bArr3, i, m3eVar3);
                            v5eVar = (v5e) m3eVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ltf.a(i7, bArr3, i, i5, m3eVar3);
                        }
                    } else if (i9 == 0) {
                        d = ltf.d(bArr3, i, m3eVar3);
                        i6 = m3eVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (v5eVar != null) {
                    tqeVar2.a((i6 << 3) | 2, v5eVar);
                }
                bArr = bArr3;
                i2 = i5;
                m3eVar = m3eVar3;
            }
        }
        if (i != i2) {
            throw nde.b();
        }
    }

    @Override // lne
    public final void d(mbe mbeVar, mbe mbeVar2) {
        wne.a(this.b, mbeVar, mbeVar2);
    }

    @Override // lne
    public final int e(mbe mbeVar) {
        this.b.getClass();
        return mbeVar.zzjp.hashCode();
    }

    @Override // lne
    public final boolean f(mbe mbeVar, mbe mbeVar2) {
        this.b.getClass();
        return mbeVar.zzjp.equals(mbeVar2.zzjp);
    }

    @Override // lne
    public final boolean g(Object obj) {
        this.c.getClass();
        ax2.u(obj);
        throw null;
    }
}
