// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sue extends rfe {
    private static final sue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private swe zzh;
    private int zzi;

    static {
        sue sueVar = new sue();
        zzb = sueVar;
        rfe.k(sue.class, sueVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [ooe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, rfe] */
    public static sue n(byte[] bArr, cbe cbeVar) {
        sue sueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (rfe) sueVar.d(4);
            try {
                ?? a = wne.c.a(r2.getClass());
                lr6 lr6Var = new lr6();
                cbeVar.getClass();
                a.b(r2, bArr, 0, length, lr6Var);
                a.zzf(r2);
                sueVar = r2;
            } catch (ihe e) {
                throw e;
            } catch (ire e2) {
                t8d.l(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof ihe) {
                    throw ((ihe) e3.getCause());
                }
                throw new ihe(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (sueVar == null || rfe.c(sueVar, true)) {
            return sueVar;
        }
        t8d.l(new ire().getMessage());
        return null;
    }

    public static void p(sue sueVar, qxe qxeVar) {
        sueVar.zzi = qxeVar.a;
        sueVar.zzd |= 4;
    }

    public static /* synthetic */ void q(sue sueVar, swe sweVar) {
        sueVar.zzh = sweVar;
        sueVar.zzd |= 2;
    }

    public static /* synthetic */ void r(sue sueVar, s1f s1fVar) {
        sueVar.zzf = s1fVar;
        sueVar.zze = 7;
    }

    public static /* synthetic */ void s(sue sueVar, q4f q4fVar) {
        sueVar.zzf = q4fVar;
        sueVar.zze = 6;
    }

    public static /* synthetic */ void t(sue sueVar, int i) {
        sueVar.zzg = i - 1;
        sueVar.zzd |= 1;
    }

    public static gue u() {
        return (gue) zzb.f();
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", n4e.c, "zzh", yze.class, "zzi", n4e.e, q4f.class, s1f.class});
        }
        if (i2 == 3) {
            return new sue();
        }
        if (i2 == 4) {
            return new gue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final s1f o() {
        return this.zze == 7 ? (s1f) this.zzf : s1f.o();
    }
}
