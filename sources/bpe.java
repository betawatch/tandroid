// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class bpe extends swd {
    private static volatile w6e zzbg;
    private static final bpe zzbir;
    private jyd zzbiq = v7e.c;

    static {
        bpe bpeVar = new bpe();
        zzbir = bpeVar;
        swd.c(bpe.class, bpeVar);
    }

    public static bpe f() {
        return zzbir;
    }

    public static bpe g(byte[] bArr) {
        swd swdVar = (swd) zzbir.a(4);
        try {
            p7e p7eVar = p7e.c;
            p7eVar.getClass();
            p7eVar.a(swdVar.getClass()).c(swdVar, bArr, 0, bArr.length, new rod());
            p7eVar.a(swdVar.getClass()).b(swdVar);
            if (swdVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) swdVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = p7eVar.a(swdVar.getClass()).g(swdVar);
                    swdVar.a(2);
                }
            }
            if (z) {
                return (bpe) swdVar;
            }
            throw new syd(new zr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof syd) {
                throw ((syd) e.getCause());
            }
            throw new syd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw syd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, w6e] */
    @Override // swd
    public final Object a(int i) {
        w6e w6eVar;
        switch (lpe.a[i - 1]) {
            case 1:
                return new bpe();
            case 2:
                return new yoe(zzbir);
            case 3:
                return new b8e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", ape.class});
            case 4:
                return zzbir;
            case 5:
                w6e w6eVar2 = zzbg;
                if (w6eVar2 != null) {
                    return w6eVar2;
                }
                synchronized (bpe.class) {
                    w6e w6eVar3 = zzbg;
                    w6eVar = w6eVar3;
                    if (w6eVar3 == null) {
                        ?? rwdVar = new rwd();
                        zzbg = rwdVar;
                        w6eVar = rwdVar;
                    }
                }
                return w6eVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }

    public final jyd e() {
        return this.zzbiq;
    }
}
