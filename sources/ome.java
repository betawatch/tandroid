// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ome extends fud {
    private static volatile j4e zzbg;
    private static final ome zzbir;
    private wvd zzbiq = i5e.c;

    static {
        ome omeVar = new ome();
        zzbir = omeVar;
        fud.c(ome.class, omeVar);
    }

    public static ome f() {
        return zzbir;
    }

    public static ome g(byte[] bArr) {
        fud fudVar = (fud) zzbir.a(4);
        try {
            c5e c5eVar = c5e.c;
            c5eVar.getClass();
            c5eVar.a(fudVar.getClass()).c(fudVar, bArr, 0, bArr.length, new emd());
            c5eVar.a(fudVar.getClass()).b(fudVar);
            if (fudVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) fudVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = c5eVar.a(fudVar.getClass()).g(fudVar);
                    fudVar.a(2);
                }
            }
            if (z) {
                return (ome) fudVar;
            }
            throw new fwd(new pr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof fwd) {
                throw ((fwd) e.getCause());
            }
            throw new fwd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw fwd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [j4e, java.lang.Object] */
    @Override // fud
    public final Object a(int i) {
        j4e j4eVar;
        switch (yme.a[i - 1]) {
            case 1:
                return new ome();
            case 2:
                return new lme(zzbir);
            case 3:
                return new o5e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", nme.class});
            case 4:
                return zzbir;
            case 5:
                j4e j4eVar2 = zzbg;
                if (j4eVar2 != null) {
                    return j4eVar2;
                }
                synchronized (ome.class) {
                    j4e j4eVar3 = zzbg;
                    j4eVar = j4eVar3;
                    if (j4eVar3 == null) {
                        ?? eudVar = new eud();
                        zzbg = eudVar;
                        j4eVar = eudVar;
                    }
                }
                return j4eVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final wvd e() {
        return this.zzbiq;
    }
}
