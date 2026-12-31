// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class poh extends kwg {
    private static volatile n6h zzbg;
    private static final poh zzbir;
    private ayg zzbiq = l7h.c;

    static {
        poh pohVar = new poh();
        zzbir = pohVar;
        kwg.c(poh.class, pohVar);
    }

    public static poh f() {
        return zzbir;
    }

    public static poh g(byte[] bArr) {
        kwg kwgVar = (kwg) zzbir.a(4);
        try {
            f7h f7hVar = f7h.c;
            f7hVar.getClass();
            f7hVar.a(kwgVar.getClass()).c(kwgVar, bArr, 0, bArr.length, new kog());
            f7hVar.a(kwgVar.getClass()).b(kwgVar);
            if (kwgVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) kwgVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = f7hVar.a(kwgVar.getClass()).g(kwgVar);
                    kwgVar.a(2);
                }
            }
            if (z) {
                return (poh) kwgVar;
            }
            throw new jyg(new gq2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof jyg) {
                throw ((jyg) e.getCause());
            }
            throw new jyg(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw jyg.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, n6h] */
    @Override // kwg
    public final Object a(int i) {
        n6h n6hVar;
        switch (zoh.a[i - 1]) {
            case 1:
                return new poh();
            case 2:
                return new moh(zzbir);
            case 3:
                return new r7h(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", ooh.class});
            case 4:
                return zzbir;
            case 5:
                n6h n6hVar2 = zzbg;
                if (n6hVar2 != null) {
                    return n6hVar2;
                }
                synchronized (poh.class) {
                    n6h n6hVar3 = zzbg;
                    n6hVar = n6hVar3;
                    if (n6hVar3 == null) {
                        ?? jwgVar = new jwg();
                        zzbg = jwgVar;
                        n6hVar = jwgVar;
                    }
                }
                return n6hVar;
            case 6:
                return (byte) 1;
            default:
                scg.a();
            case 7:
                return null;
        }
    }

    public final ayg e() {
        return this.zzbiq;
    }
}
