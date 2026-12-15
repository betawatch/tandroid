// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lwe extends jhe {
    private static final lwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private lye zzh;
    private int zzi;

    static {
        lwe lweVar = new lwe();
        zzb = lweVar;
        jhe.k(lwe.class, lweVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [hqe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, jhe] */
    public static lwe n(byte[] bArr, uce uceVar) {
        lwe lweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (jhe) lweVar.d(4);
            try {
                ?? a = ppe.c.a(r2.getClass());
                fs6 fs6Var = new fs6();
                uceVar.getClass();
                a.a(r2, bArr, 0, length, fs6Var);
                a.zzf(r2);
                lweVar = r2;
            } catch (aje e) {
                throw e;
            } catch (bte e2) {
                oad.i(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof aje) {
                    throw ((aje) e3.getCause());
                }
                throw new aje(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                oad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (lweVar == null || jhe.c(lweVar, true)) {
            return lweVar;
        }
        oad.i(new bte().getMessage());
        return null;
    }

    public static void p(lwe lweVar, jze jzeVar) {
        lweVar.zzi = jzeVar.a;
        lweVar.zzd |= 4;
    }

    public static /* synthetic */ void q(lwe lweVar, lye lyeVar) {
        lweVar.zzh = lyeVar;
        lweVar.zzd |= 2;
    }

    public static /* synthetic */ void r(lwe lweVar, l3f l3fVar) {
        lweVar.zzf = l3fVar;
        lweVar.zze = 7;
    }

    public static /* synthetic */ void s(lwe lweVar, j6f j6fVar) {
        lweVar.zzf = j6fVar;
        lweVar.zze = 6;
    }

    public static /* synthetic */ void t(lwe lweVar, int i) {
        lweVar.zzg = i - 1;
        lweVar.zzd |= 1;
    }

    public static zve u() {
        return (zve) zzb.f();
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", f6e.c, "zzh", r1f.class, "zzi", f6e.e, j6f.class, l3f.class});
        }
        if (i2 == 3) {
            return new lwe();
        }
        if (i2 == 4) {
            return new zve(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final l3f o() {
        return this.zze == 7 ? (l3f) this.zzf : l3f.o();
    }
}
