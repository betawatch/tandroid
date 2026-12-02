// default package

import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nse extends lde {
    private static final nse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private nue zzh;
    private int zzi;

    static {
        nse nseVar = new nse();
        zzb = nseVar;
        lde.k(nse.class, nseVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [jme] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, lde] */
    public static nse n(byte[] bArr, w8e w8eVar) {
        nse nseVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (lde) nseVar.d(4);
            try {
                ?? a = rle.c.a(r2.getClass());
                op6 op6Var = new op6();
                w8eVar.getClass();
                a.a(r2, bArr, 0, length, op6Var);
                a.zzf(r2);
                nseVar = r2;
            } catch (cfe e) {
                throw e;
            } catch (dpe e2) {
                h7d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof cfe) {
                    throw ((cfe) e3.getCause());
                }
                throw new cfe(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                h7d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (nseVar == null || lde.c(nseVar, true)) {
            return nseVar;
        }
        h7d.n(new dpe().getMessage());
        return null;
    }

    public static void p(nse nseVar, lve lveVar) {
        nseVar.zzi = lveVar.a;
        nseVar.zzd |= 4;
    }

    public static /* synthetic */ void q(nse nseVar, nue nueVar) {
        nseVar.zzh = nueVar;
        nseVar.zzd |= 2;
    }

    public static /* synthetic */ void r(nse nseVar, nze nzeVar) {
        nseVar.zzf = nzeVar;
        nseVar.zze = 7;
    }

    public static /* synthetic */ void s(nse nseVar, l2f l2fVar) {
        nseVar.zzf = l2fVar;
        nseVar.zze = 6;
    }

    public static /* synthetic */ void t(nse nseVar, int i) {
        nseVar.zzg = i - 1;
        nseVar.zzd |= 1;
    }

    public static bse u() {
        return (bse) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h2e.c, "zzh", txe.class, "zzi", h2e.e, l2f.class, nze.class});
        }
        if (i2 == 3) {
            return new nse();
        }
        if (i2 == 4) {
            return new bse(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final nze o() {
        return this.zze == 7 ? (nze) this.zzf : nze.o();
    }
}
