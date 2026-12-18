// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g7f extends dse {
    private static final g7f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private g9f zzh;
    private int zzi;

    static {
        g7f g7fVar = new g7f();
        zzb = g7fVar;
        dse.k(g7f.class, g7fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [b1f] */
    /* JADX WARN: Type inference failed for: r2v1, types: [dse, java.lang.Object] */
    public static g7f n(byte[] bArr, one oneVar) {
        g7f g7fVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (dse) g7fVar.d(4);
            try {
                ?? a = j0f.c.a(r2.getClass());
                ey6 ey6Var = new ey6();
                oneVar.getClass();
                a.a(r2, bArr, 0, length, ey6Var);
                a.zzf(r2);
                g7fVar = r2;
            } catch (IOException e) {
                if (e.getCause() instanceof ute) {
                    throw ((ute) e.getCause());
                }
                throw new ute(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                hpd.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (ute e2) {
                throw e2;
            } catch (w3f e3) {
                hpd.h(e3.getMessage());
                return null;
            }
        }
        if (g7fVar == null || dse.c(g7fVar, true)) {
            return g7fVar;
        }
        hpd.h(new w3f().getMessage());
        return null;
    }

    public static void p(g7f g7fVar, eaf eafVar) {
        g7fVar.zzi = eafVar.a;
        g7fVar.zzd |= 4;
    }

    public static /* synthetic */ void q(g7f g7fVar, g9f g9fVar) {
        g7fVar.zzh = g9fVar;
        g7fVar.zzd |= 2;
    }

    public static /* synthetic */ void r(g7f g7fVar, gef gefVar) {
        g7fVar.zzf = gefVar;
        g7fVar.zze = 7;
    }

    public static /* synthetic */ void s(g7f g7fVar, ehf ehfVar) {
        g7fVar.zzf = ehfVar;
        g7fVar.zze = 6;
    }

    public static /* synthetic */ void t(g7f g7fVar, int i) {
        g7fVar.zzg = i - 1;
        g7fVar.zzd |= 1;
    }

    public static u6f u() {
        return (u6f) zzb.f();
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", yge.c, "zzh", mcf.class, "zzi", yge.e, ehf.class, gef.class});
        }
        if (i2 == 3) {
            return new g7f();
        }
        if (i2 == 4) {
            return new u6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final gef o() {
        return this.zze == 7 ? (gef) this.zzf : gef.o();
    }
}
