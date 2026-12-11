// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class toe extends lwd {
    private static volatile p6e zzbg;
    private static final toe zzbir;
    private cyd zzbiq = o7e.c;

    static {
        toe toeVar = new toe();
        zzbir = toeVar;
        lwd.c(toe.class, toeVar);
    }

    public static toe f() {
        return zzbir;
    }

    public static toe g(byte[] bArr) {
        lwd lwdVar = (lwd) zzbir.a(4);
        try {
            i7e i7eVar = i7e.c;
            i7eVar.getClass();
            i7eVar.a(lwdVar.getClass()).c(lwdVar, bArr, 0, bArr.length, new kod());
            i7eVar.a(lwdVar.getClass()).b(lwdVar);
            if (lwdVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) lwdVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = i7eVar.a(lwdVar.getClass()).g(lwdVar);
                    lwdVar.a(2);
                }
            }
            if (z) {
                return (toe) lwdVar;
            }
            throw new lyd(new yr2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof lyd) {
                throw ((lyd) e.getCause());
            }
            throw new lyd(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw lyd.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, p6e] */
    @Override // lwd
    public final Object a(int i) {
        p6e p6eVar;
        switch (dpe.a[i - 1]) {
            case 1:
                return new toe();
            case 2:
                return new qoe(zzbir);
            case 3:
                return new u7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", soe.class});
            case 4:
                return zzbir;
            case 5:
                p6e p6eVar2 = zzbg;
                if (p6eVar2 != null) {
                    return p6eVar2;
                }
                synchronized (toe.class) {
                    p6e p6eVar3 = zzbg;
                    p6eVar = p6eVar3;
                    if (p6eVar3 == null) {
                        ?? kwdVar = new kwd();
                        zzbg = kwdVar;
                        p6eVar = kwdVar;
                    }
                }
                return p6eVar;
            case 6:
                return (byte) 1;
            default:
                t8d.b();
            case 7:
                return null;
        }
    }

    public final cyd e() {
        return this.zzbiq;
    }
}
