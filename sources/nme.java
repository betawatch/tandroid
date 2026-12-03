// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class nme extends eud {
    private static volatile i4e zzbg;
    private static final nme zzbir;
    private vvd zzbiq = h5e.c;

    static {
        nme nmeVar = new nme();
        zzbir = nmeVar;
        eud.c(nme.class, nmeVar);
    }

    public static nme f() {
        return zzbir;
    }

    public static nme g(byte[] bArr) {
        eud eudVar = (eud) zzbir.a(4);
        try {
            b5e b5eVar = b5e.c;
            b5eVar.getClass();
            b5eVar.a(eudVar.getClass()).c(eudVar, bArr, 0, bArr.length, new dmd());
            b5eVar.a(eudVar.getClass()).b(eudVar);
            if (eudVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) eudVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = b5eVar.a(eudVar.getClass()).g(eudVar);
                    eudVar.a(2);
                }
            }
            if (z) {
                return (nme) eudVar;
            }
            throw new ewd(new qr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof ewd) {
                throw ((ewd) e.getCause());
            }
            throw new ewd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw ewd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i4e, java.lang.Object] */
    @Override // eud
    public final Object a(int i) {
        i4e i4eVar;
        switch (xme.a[i - 1]) {
            case 1:
                return new nme();
            case 2:
                return new kme(zzbir);
            case 3:
                return new n5e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", mme.class});
            case 4:
                return zzbir;
            case 5:
                i4e i4eVar2 = zzbg;
                if (i4eVar2 != null) {
                    return i4eVar2;
                }
                synchronized (nme.class) {
                    i4e i4eVar3 = zzbg;
                    i4eVar = i4eVar3;
                    if (i4eVar3 == null) {
                        ?? dudVar = new dud();
                        zzbg = dudVar;
                        i4eVar = dudVar;
                    }
                }
                return i4eVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final vvd e() {
        return this.zzbiq;
    }
}
