// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class ole extends ftd {
    private static volatile i3e zzbg;
    private static final ole zzbir;
    private wud zzbiq = i4e.c;

    static {
        ole oleVar = new ole();
        zzbir = oleVar;
        ftd.c(ole.class, oleVar);
    }

    public static ole f() {
        return zzbir;
    }

    public static ole g(byte[] bArr) {
        ftd ftdVar = (ftd) zzbir.a(4);
        try {
            c4e c4eVar = c4e.c;
            c4eVar.getClass();
            c4eVar.a(ftdVar.getClass()).c(ftdVar, bArr, 0, bArr.length, new dld());
            c4eVar.a(ftdVar.getClass()).b(ftdVar);
            if (ftdVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) ftdVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = c4eVar.a(ftdVar.getClass()).g(ftdVar);
                    ftdVar.a(2);
                }
            }
            if (z) {
                return (ole) ftdVar;
            }
            throw new fvd(new cr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof fvd) {
                throw ((fvd) e.getCause());
            }
            throw new fvd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw fvd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i3e, java.lang.Object] */
    @Override // ftd
    public final Object a(int i) {
        i3e i3eVar;
        switch (yle.a[i - 1]) {
            case 1:
                return new ole();
            case 2:
                return new lle(zzbir);
            case 3:
                return new o4e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", nle.class});
            case 4:
                return zzbir;
            case 5:
                i3e i3eVar2 = zzbg;
                if (i3eVar2 != null) {
                    return i3eVar2;
                }
                synchronized (ole.class) {
                    i3e i3eVar3 = zzbg;
                    i3eVar = i3eVar3;
                    if (i3eVar3 == null) {
                        ?? etdVar = new etd();
                        zzbg = etdVar;
                        i3eVar = etdVar;
                    }
                }
                return i3eVar;
            case 6:
                return (byte) 1;
            default:
                s5d.b();
            case 7:
                return null;
        }
    }

    public final wud e() {
        return this.zzbiq;
    }
}
