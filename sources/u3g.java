// default package

/* loaded from: classes.dex */
public final class u3g implements r6g {
    public final uuf a;
    public final fag b;
    public final hrf c;

    public u3g(fag fagVar, hrf hrfVar, uuf uufVar) {
        this.b = fagVar;
        hrfVar.getClass();
        this.c = hrfVar;
        this.a = uufVar;
    }

    @Override // r6g
    public final Object a() {
        return ((suf) this.a.a(5)).c();
    }

    @Override // r6g
    public final void b(Object obj) {
        this.b.getClass();
        ((uuf) obj).zzjp.d = false;
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // r6g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, tmf tmfVar) {
        uuf uufVar = (uuf) obj;
        z9g z9gVar = uufVar.zzjp;
        if (z9gVar == z9g.e) {
            z9gVar = z9g.b();
            uufVar.zzjp = z9gVar;
        }
        z9g z9gVar2 = z9gVar;
        while (i < i2) {
            int d = ych.d(bArr, i, tmfVar);
            int i3 = tmfVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                tmf tmfVar2 = tmfVar;
                i = (i3 & 7) == 2 ? ych.b(i3, bArr2, d, i4, z9gVar2, tmfVar2) : ych.a(i3, bArr2, d, i4, tmfVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                tmf tmfVar3 = tmfVar;
                int i6 = 0;
                cpf cpfVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = ych.d(bArr3, d, tmfVar3);
                    int i7 = tmfVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = ych.i(bArr3, i, tmfVar3);
                            cpfVar = (cpf) tmfVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = ych.a(i7, bArr3, i, i5, tmfVar3);
                        }
                    } else if (i9 == 0) {
                        d = ych.d(bArr3, i, tmfVar3);
                        i6 = tmfVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (cpfVar != null) {
                    z9gVar2.a((i6 << 3) | 2, cpfVar);
                }
                bArr = bArr3;
                i2 = i5;
                tmfVar = tmfVar3;
            }
        }
        if (i != i2) {
            throw uwf.b();
        }
    }

    @Override // r6g
    public final void d(uuf uufVar, uuf uufVar2) {
        c7g.a(this.b, uufVar, uufVar2);
    }

    @Override // r6g
    public final int e(uuf uufVar) {
        this.b.getClass();
        return uufVar.zzjp.hashCode();
    }

    @Override // r6g
    public final boolean f(uuf uufVar, uuf uufVar2) {
        this.b.getClass();
        return uufVar.zzjp.equals(uufVar2.zzjp);
    }

    @Override // r6g
    public final boolean g(Object obj) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }
}
