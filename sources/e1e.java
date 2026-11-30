// default package

/* loaded from: classes.dex */
public final class e1e implements b4e {
    public final bsd a;
    public final p7e b;
    public final pod c;

    public e1e(p7e p7eVar, pod podVar, bsd bsdVar) {
        this.b = p7eVar;
        podVar.getClass();
        this.c = podVar;
        this.a = bsdVar;
    }

    @Override // b4e
    public final Object a() {
        return ((zrd) this.a.a(5)).c();
    }

    @Override // b4e
    public final void b(Object obj) {
        this.b.getClass();
        ((bsd) obj).zzjp.d = false;
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[EDGE_INSN: B:24:0x0061->B:25:0x0061 BREAK  A[LOOP:1: B:10:0x0032->B:18:0x0032], SYNTHETIC] */
    @Override // b4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Object obj, byte[] bArr, int i, int i2, akd akdVar) {
        bsd bsdVar = (bsd) obj;
        j7e j7eVar = bsdVar.zzjp;
        if (j7eVar == j7e.e) {
            j7eVar = j7e.b();
            bsdVar.zzjp = j7eVar;
        }
        j7e j7eVar2 = j7eVar;
        while (i < i2) {
            int d = z8f.d(bArr, i, akdVar);
            int i3 = akdVar.a;
            if (i3 != 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                akd akdVar2 = akdVar;
                i = (i3 & 7) == 2 ? z8f.b(i3, bArr2, d, i4, j7eVar2, akdVar2) : z8f.a(i3, bArr2, d, i4, akdVar2);
            } else {
                byte[] bArr3 = bArr;
                int i5 = i2;
                akd akdVar3 = akdVar;
                int i6 = 0;
                kmd kmdVar = null;
                while (true) {
                    if (d >= i5) {
                        i = d;
                        break;
                    }
                    i = z8f.d(bArr3, d, akdVar3);
                    int i7 = akdVar3.a;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 != 2) {
                        if (i8 == 3 && i9 == 2) {
                            d = z8f.i(bArr3, i, akdVar3);
                            kmdVar = (kmd) akdVar3.c;
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            d = z8f.a(i7, bArr3, i, i5, akdVar3);
                        }
                    } else if (i9 == 0) {
                        d = z8f.d(bArr3, i, akdVar3);
                        i6 = akdVar3.a;
                    } else if (i7 != 12) {
                    }
                }
                if (kmdVar != null) {
                    j7eVar2.a((i6 << 3) | 2, kmdVar);
                }
                bArr = bArr3;
                i2 = i5;
                akdVar = akdVar3;
            }
        }
        if (i != i2) {
            throw bud.b();
        }
    }

    @Override // b4e
    public final void d(bsd bsdVar, bsd bsdVar2) {
        m4e.a(this.b, bsdVar, bsdVar2);
    }

    @Override // b4e
    public final int e(bsd bsdVar) {
        this.b.getClass();
        return bsdVar.zzjp.hashCode();
    }

    @Override // b4e
    public final boolean f(bsd bsdVar, bsd bsdVar2) {
        this.b.getClass();
        return bsdVar.zzjp.equals(bsdVar2.zzjp);
    }

    @Override // b4e
    public final boolean g(Object obj) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }
}
