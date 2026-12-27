// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class llg extends ftf {
    private static volatile i3g zzbg;
    private static final llg zzbir;
    private wuf zzbiq = h4g.c;

    static {
        llg llgVar = new llg();
        zzbir = llgVar;
        ftf.c(llg.class, llgVar);
    }

    public static llg f() {
        return zzbir;
    }

    public static llg g(byte[] bArr) {
        ftf ftfVar = (ftf) zzbir.a(4);
        try {
            b4g b4gVar = b4g.c;
            b4gVar.getClass();
            b4gVar.a(ftfVar.getClass()).c(ftfVar, bArr, 0, bArr.length, new elf());
            b4gVar.a(ftfVar.getClass()).b(ftfVar);
            if (ftfVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) ftfVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = b4gVar.a(ftfVar.getClass()).g(ftfVar);
                    ftfVar.a(2);
                }
            }
            if (z) {
                return (llg) ftfVar;
            }
            throw new fvf(new ju2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof fvf) {
                throw ((fvf) e.getCause());
            }
            throw new fvf(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw fvf.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [i3g, java.lang.Object] */
    @Override // ftf
    public final Object a(int i) {
        i3g i3gVar;
        switch (vlg.a[i - 1]) {
            case 1:
                return new llg();
            case 2:
                return new ilg(zzbir);
            case 3:
                return new n4g(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", klg.class});
            case 4:
                return zzbir;
            case 5:
                i3g i3gVar2 = zzbg;
                if (i3gVar2 != null) {
                    return i3gVar2;
                }
                synchronized (llg.class) {
                    i3g i3gVar3 = zzbg;
                    i3gVar = i3gVar3;
                    if (i3gVar3 == null) {
                        ?? etfVar = new etf();
                        zzbg = etfVar;
                        i3gVar = etfVar;
                    }
                }
                return i3gVar;
            case 6:
                return (byte) 1;
            default:
                j9f.a();
            case 7:
                return null;
        }
    }

    public final wuf e() {
        return this.zzbiq;
    }
}
