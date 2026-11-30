// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class toe extends p9e {
    private static final toe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private tqe zzh;
    private int zzi;

    static {
        toe toeVar = new toe();
        zzb = toeVar;
        p9e.k(toe.class, toeVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [oie] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, p9e] */
    public static toe n(byte[] bArr, a5e a5eVar) {
        toe toeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (p9e) toeVar.d(4);
            try {
                ?? a = whe.c.a(r2.getClass());
                um6 um6Var = new um6();
                a5eVar.getClass();
                a.a(r2, bArr, 0, length, um6Var);
                a.zzf(r2);
                toeVar = r2;
            } catch (gbe e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof gbe) {
                    throw ((gbe) e2.getCause());
                }
                throw new gbe(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                m6d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (jle e3) {
                m6d.l(e3.getMessage());
                return null;
            }
        }
        if (toeVar == null || p9e.c(toeVar, true)) {
            return toeVar;
        }
        m6d.l(new jle().getMessage());
        return null;
    }

    public static void p(toe toeVar, rre rreVar) {
        toeVar.zzi = rreVar.a;
        toeVar.zzd |= 4;
    }

    public static /* synthetic */ void q(toe toeVar, tqe tqeVar) {
        toeVar.zzh = tqeVar;
        toeVar.zzd |= 2;
    }

    public static /* synthetic */ void r(toe toeVar, tve tveVar) {
        toeVar.zzf = tveVar;
        toeVar.zze = 7;
    }

    public static /* synthetic */ void s(toe toeVar, rye ryeVar) {
        toeVar.zzf = ryeVar;
        toeVar.zze = 6;
    }

    public static /* synthetic */ void t(toe toeVar, int i) {
        toeVar.zzg = i - 1;
        toeVar.zzd |= 1;
    }

    public static hoe u() {
        return (hoe) zzb.f();
    }

    @Override // p9e
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iie(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", lyd.c, "zzh", zte.class, "zzi", lyd.e, rye.class, tve.class});
        }
        if (i2 == 3) {
            return new toe();
        }
        if (i2 == 4) {
            return new hoe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final tve o() {
        return this.zze == 7 ? (tve) this.zzf : tve.o();
    }
}
