// default package

import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fpe extends dae {
    private static final fpe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private fre zzh;
    private int zzi;

    static {
        fpe fpeVar = new fpe();
        zzb = fpeVar;
        dae.k(fpe.class, fpeVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [bje] */
    /* JADX WARN: Type inference failed for: r2v1, types: [dae, java.lang.Object] */
    public static fpe n(byte[] bArr, n5e n5eVar) {
        fpe fpeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (dae) fpeVar.d(4);
            try {
                ?? a = jie.c.a(r2.getClass());
                on6 on6Var = new on6();
                n5eVar.getClass();
                a.a(r2, bArr, 0, length, on6Var);
                a.zzf(r2);
                fpeVar = r2;
            } catch (ube e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof ube) {
                    throw ((ube) e2.getCause());
                }
                throw new ube(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                w3d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (vle e3) {
                w3d.n(e3.getMessage());
                return null;
            }
        }
        if (fpeVar == null || dae.c(fpeVar, true)) {
            return fpeVar;
        }
        w3d.n(new vle().getMessage());
        return null;
    }

    public static void p(fpe fpeVar, dse dseVar) {
        fpeVar.zzi = dseVar.a;
        fpeVar.zzd |= 4;
    }

    public static /* synthetic */ void q(fpe fpeVar, fre freVar) {
        fpeVar.zzh = freVar;
        fpeVar.zzd |= 2;
    }

    public static /* synthetic */ void r(fpe fpeVar, fwe fweVar) {
        fpeVar.zzf = fweVar;
        fpeVar.zze = 7;
    }

    public static /* synthetic */ void s(fpe fpeVar, dze dzeVar) {
        fpeVar.zzf = dzeVar;
        fpeVar.zze = 6;
    }

    public static /* synthetic */ void t(fpe fpeVar, int i) {
        fpeVar.zzg = i - 1;
        fpeVar.zzd |= 1;
    }

    public static toe u() {
        return (toe) zzb.f();
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", yyd.c, "zzh", lue.class, "zzi", yyd.e, dze.class, fwe.class});
        }
        if (i2 == 3) {
            return new fpe();
        }
        if (i2 == 4) {
            return new toe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final fwe o() {
        return this.zze == 7 ? (fwe) this.zzf : fwe.o();
    }
}
