// default package

/* loaded from: classes.dex */
public final class n5e implements k8e {
    public final lwd a;
    public final ybe b;
    public final atd c;

    public n5e(ybe ybeVar, atd atdVar, lwd lwdVar) {
        this.b = ybeVar;
        atdVar.getClass();
        this.c = atdVar;
        this.a = lwdVar;
    }

    @Override // k8e
    public final Object a() {
        return ((jwd) this.a.a(5)).c();
    }

    @Override // k8e
    public final void b(Object obj) {
        this.b.getClass();
        ((lwd) obj).zzjp.d = false;
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // k8e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, kod kodVar) {
        lwd lwdVar = (lwd) obj;
        sbe sbeVar = lwdVar.zzjp;
        if (sbeVar == sbe.e) {
            sbeVar = sbe.b();
            lwdVar.zzjp = sbeVar;
        }
        sbe sbeVar2 = sbeVar;
        while (i < i2) {
            int d = zdf.d(bArr, i, kodVar);
            int i3 = kodVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                kod kodVar2 = kodVar;
                i = (i3 & 7) == 2 ? zdf.b(i3, bArr2, d, i4, sbeVar2, kodVar2) : zdf.a(i3, bArr2, d, i4, kodVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                kod kodVar3 = kodVar;
                int i6 = 0;
                uqd uqdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = zdf.d(bArr3, d, kodVar3);
                    int i7 = kodVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = zdf.i(bArr3, i, kodVar3);
                            uqdVar = (uqd) kodVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = zdf.a(i7, bArr3, i, i5, kodVar3);
                        }
                    } else if (i9 == 0) {
                        d = zdf.d(bArr3, i, kodVar3);
                        i6 = kodVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (uqdVar != null) {
                    sbeVar2.a((i6 << 3) | 2, uqdVar);
                }
                bArr = bArr3;
                i2 = i5;
                kodVar = kodVar3;
            }
        }
        if (i != i2) {
            throw lyd.b();
        }
    }

    @Override // k8e
    public final void d(lwd lwdVar, lwd lwdVar2) {
        v8e.a(this.b, lwdVar, lwdVar2);
    }

    @Override // k8e
    public final int e(lwd lwdVar) {
        this.b.getClass();
        return lwdVar.zzjp.hashCode();
    }

    @Override // k8e
    public final boolean f(lwd lwdVar, lwd lwdVar2) {
        this.b.getClass();
        return lwdVar.zzjp.equals(lwdVar2.zzjp);
    }

    @Override // k8e
    public final boolean g(Object obj) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }
}
