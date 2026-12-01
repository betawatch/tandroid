// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nre extends lce {
    private static final nre zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private nte zzh;
    private int zzi;

    static {
        nre nreVar = new nre();
        zzb = nreVar;
        lce.k(nre.class, nreVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [jle] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, lce] */
    public static nre n(byte[] bArr, w7e w7eVar) {
        nre nreVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (lce) nreVar.d(4);
            try {
                ?? a = rke.c.a(r2.getClass());
                vo6 vo6Var = new vo6();
                w7eVar.getClass();
                a.a(r2, bArr, 0, length, vo6Var);
                a.zzf(r2);
                nreVar = r2;
            } catch (cee e) {
                throw e;
            } catch (doe e2) {
                s5d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof cee) {
                    throw ((cee) e3.getCause());
                }
                throw new cee(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                s5d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (nreVar == null || lce.c(nreVar, true)) {
            return nreVar;
        }
        s5d.n(new doe().getMessage());
        return null;
    }

    public static void p(nre nreVar, mue mueVar) {
        nreVar.zzi = mueVar.a;
        nreVar.zzd |= 4;
    }

    public static /* synthetic */ void q(nre nreVar, nte nteVar) {
        nreVar.zzh = nteVar;
        nreVar.zzd |= 2;
    }

    public static /* synthetic */ void r(nre nreVar, oye oyeVar) {
        nreVar.zzf = oyeVar;
        nreVar.zze = 7;
    }

    public static /* synthetic */ void s(nre nreVar, m1f m1fVar) {
        nreVar.zzf = m1fVar;
        nreVar.zze = 6;
    }

    public static /* synthetic */ void t(nre nreVar, int i) {
        nreVar.zzg = i - 1;
        nreVar.zzd |= 1;
    }

    public static bre u() {
        return (bre) zzb.f();
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", g1e.c, "zzh", uwe.class, "zzi", g1e.e, m1f.class, oye.class});
        }
        if (i2 == 3) {
            return new nre();
        }
        if (i2 == 4) {
            return new bre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final oye o() {
        return this.zze == 7 ? (oye) this.zzf : oye.o();
    }
}
