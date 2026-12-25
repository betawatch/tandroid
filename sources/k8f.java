// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k8f extends jte {
    private static final k8f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private kaf zzh;
    private int zzi;

    static {
        k8f k8fVar = new k8f();
        zzb = k8fVar;
        jte.k(k8f.class, k8fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [g2f] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, jte] */
    public static k8f n(byte[] bArr, uoe uoeVar) {
        k8f k8fVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (jte) k8fVar.d(4);
            try {
                ?? a = o1f.c.a(r2.getClass());
                az6 az6Var = new az6();
                uoeVar.getClass();
                a.b(r2, bArr, 0, length, az6Var);
                a.zzf(r2);
                k8fVar = r2;
            } catch (a5f e) {
                pod.n(e.getMessage());
                return null;
            } catch (ave e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof ave) {
                    throw ((ave) e3.getCause());
                }
                throw new ave(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                pod.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (k8fVar == null || jte.c(k8fVar, true)) {
            return k8fVar;
        }
        pod.n(new a5f().getMessage());
        return null;
    }

    public static void p(k8f k8fVar, ibf ibfVar) {
        k8fVar.zzi = ibfVar.a;
        k8fVar.zzd |= 4;
    }

    public static /* synthetic */ void q(k8f k8fVar, kaf kafVar) {
        k8fVar.zzh = kafVar;
        k8fVar.zzd |= 2;
    }

    public static /* synthetic */ void r(k8f k8fVar, kff kffVar) {
        k8fVar.zzf = kffVar;
        k8fVar.zze = 7;
    }

    public static /* synthetic */ void s(k8f k8fVar, iif iifVar) {
        k8fVar.zzf = iifVar;
        k8fVar.zze = 6;
    }

    public static /* synthetic */ void t(k8f k8fVar, int i) {
        k8fVar.zzg = i - 1;
        k8fVar.zzd |= 1;
    }

    public static y7f u() {
        return (y7f) zzb.f();
    }

    @Override // jte
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a2f(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", fie.c, "zzh", qdf.class, "zzi", fie.e, iif.class, kff.class});
        }
        if (i2 == 3) {
            return new k8f();
        }
        if (i2 == 4) {
            return new y7f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final kff o() {
        return this.zze == 7 ? (kff) this.zzf : kff.o();
    }
}
