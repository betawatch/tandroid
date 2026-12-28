// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class hdh extends blg {
    private static volatile evg zzbg;
    private static final hdh zzbir;
    private smg zzbiq = dwg.c;

    static {
        hdh hdhVar = new hdh();
        zzbir = hdhVar;
        blg.c(hdh.class, hdhVar);
    }

    public static hdh f() {
        return zzbir;
    }

    public static hdh g(byte[] bArr) {
        blg blgVar = (blg) zzbir.a(4);
        try {
            xvg xvgVar = xvg.c;
            xvgVar.getClass();
            xvgVar.a(blgVar.getClass()).c(blgVar, bArr, 0, bArr.length, new bdg());
            xvgVar.a(blgVar.getClass()).b(blgVar);
            if (blgVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) blgVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = xvgVar.a(blgVar.getClass()).g(blgVar);
                    blgVar.a(2);
                }
            }
            if (z) {
                return (hdh) blgVar;
            }
            throw new bng(new vr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof bng) {
                throw ((bng) e.getCause());
            }
            throw new bng(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw bng.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [evg, java.lang.Object] */
    @Override // blg
    public final Object a(int i) {
        evg evgVar;
        switch (rdh.a[i - 1]) {
            case 1:
                return new hdh();
            case 2:
                return new edh(zzbir);
            case 3:
                return new jwg(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", gdh.class});
            case 4:
                return zzbir;
            case 5:
                evg evgVar2 = zzbg;
                if (evgVar2 != null) {
                    return evgVar2;
                }
                synchronized (hdh.class) {
                    evg evgVar3 = zzbg;
                    evgVar = evgVar3;
                    if (evgVar3 == null) {
                        ?? algVar = new alg();
                        zzbg = algVar;
                        evgVar = algVar;
                    }
                }
                return evgVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
            case 7:
                return null;
        }
    }

    public final smg e() {
        return this.zzbiq;
    }
}
