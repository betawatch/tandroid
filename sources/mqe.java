// default package

import java.io.IOException;

/* loaded from: classes.dex */
public final class mqe extends dyd {
    private static volatile h8e zzbg;
    private static final mqe zzbir;
    private uzd zzbiq = g9e.c;

    static {
        mqe mqeVar = new mqe();
        zzbir = mqeVar;
        dyd.c(mqe.class, mqeVar);
    }

    public static mqe f() {
        return zzbir;
    }

    public static mqe g(byte[] bArr) {
        dyd dydVar = (dyd) zzbir.a(4);
        try {
            a9e a9eVar = a9e.c;
            a9eVar.getClass();
            a9eVar.a(dydVar.getClass()).c(dydVar, bArr, 0, bArr.length, new cqd());
            a9eVar.a(dydVar.getClass()).b(dydVar);
            if (dydVar.zzex != 0) {
                throw new RuntimeException();
            }
            boolean z = true;
            byte byteValue = ((Byte) dydVar.a(1)).byteValue();
            if (byteValue != 1) {
                if (byteValue == 0) {
                    z = false;
                } else {
                    z = a9eVar.a(dydVar.getClass()).g(dydVar);
                    dydVar.a(2);
                }
            }
            if (z) {
                return (mqe) dydVar;
            }
            throw new d0e(new ks2().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof d0e) {
                throw ((d0e) e.getCause());
            }
            throw new d0e(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw d0e.a();
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [h8e, java.lang.Object] */
    @Override // dyd
    public final Object a(int i) {
        h8e h8eVar;
        switch (wqe.a[i - 1]) {
            case 1:
                return new mqe();
            case 2:
                return new jqe(zzbir);
            case 3:
                return new m9e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", lqe.class});
            case 4:
                return zzbir;
            case 5:
                h8e h8eVar2 = zzbg;
                if (h8eVar2 != null) {
                    return h8eVar2;
                }
                synchronized (mqe.class) {
                    h8e h8eVar3 = zzbg;
                    h8eVar = h8eVar3;
                    if (h8eVar3 == null) {
                        ?? cydVar = new cyd();
                        zzbg = cydVar;
                        h8eVar = cydVar;
                    }
                }
                return h8eVar;
            case 6:
                return (byte) 1;
            default:
                oad.b();
            case 7:
                return null;
        }
    }

    public final uzd e() {
        return this.zzbiq;
    }
}
