// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lqe extends jbe {
    private static final lqe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private lse zzh;
    private int zzi;

    static {
        lqe lqeVar = new lqe();
        zzb = lqeVar;
        jbe.k(lqe.class, lqeVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [hke] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, jbe] */
    public static lqe n(byte[] bArr, t6e t6eVar) {
        lqe lqeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (jbe) lqeVar.d(4);
            try {
                ?? a = pje.c.a(r2.getClass());
                xn6 xn6Var = new xn6();
                t6eVar.getClass();
                a.a(r2, bArr, 0, length, xn6Var);
                a.zzf(r2);
                lqeVar = r2;
            } catch (ade e) {
                throw e;
            } catch (bne e2) {
                p4d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof ade) {
                    throw ((ade) e3.getCause());
                }
                throw new ade(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                p4d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (lqeVar == null || jbe.c(lqeVar, true)) {
            return lqeVar;
        }
        p4d.n(new bne().getMessage());
        return null;
    }

    public static void p(lqe lqeVar, kte kteVar) {
        lqeVar.zzi = kteVar.a;
        lqeVar.zzd |= 4;
    }

    public static /* synthetic */ void q(lqe lqeVar, lse lseVar) {
        lqeVar.zzh = lseVar;
        lqeVar.zzd |= 2;
    }

    public static /* synthetic */ void r(lqe lqeVar, mxe mxeVar) {
        lqeVar.zzf = mxeVar;
        lqeVar.zze = 7;
    }

    public static /* synthetic */ void s(lqe lqeVar, k0f k0fVar) {
        lqeVar.zzf = k0fVar;
        lqeVar.zze = 6;
    }

    public static /* synthetic */ void t(lqe lqeVar, int i) {
        lqeVar.zzg = i - 1;
        lqeVar.zzd |= 1;
    }

    public static zpe u() {
        return (zpe) zzb.f();
    }

    @Override // jbe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bke(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", e0e.c, "zzh", sve.class, "zzi", e0e.e, k0f.class, mxe.class});
        }
        if (i2 == 3) {
            return new lqe();
        }
        if (i2 == 4) {
            return new zpe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final mxe o() {
        return this.zze == 7 ? (mxe) this.zzf : mxe.o();
    }
}
