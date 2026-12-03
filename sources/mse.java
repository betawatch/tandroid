// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mse extends kde {
    private static final mse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private mue zzh;
    private int zzi;

    static {
        mse mseVar = new mse();
        zzb = mseVar;
        kde.k(mse.class, mseVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [ime] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kde] */
    public static mse n(byte[] bArr, v8e v8eVar) {
        mse mseVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (kde) mseVar.d(4);
            try {
                ?? a = qle.c.a(r2.getClass());
                np6 np6Var = new np6();
                v8eVar.getClass();
                a.a(r2, bArr, 0, length, np6Var);
                a.zzf(r2);
                mseVar = r2;
            } catch (bfe e) {
                throw e;
            } catch (cpe e2) {
                g7d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof bfe) {
                    throw ((bfe) e3.getCause());
                }
                throw new bfe(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                g7d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (mseVar == null || kde.c(mseVar, true)) {
            return mseVar;
        }
        g7d.n(new cpe().getMessage());
        return null;
    }

    public static void p(mse mseVar, kve kveVar) {
        mseVar.zzi = kveVar.a;
        mseVar.zzd |= 4;
    }

    public static /* synthetic */ void q(mse mseVar, mue mueVar) {
        mseVar.zzh = mueVar;
        mseVar.zzd |= 2;
    }

    public static /* synthetic */ void r(mse mseVar, mze mzeVar) {
        mseVar.zzf = mzeVar;
        mseVar.zze = 7;
    }

    public static /* synthetic */ void s(mse mseVar, k2f k2fVar) {
        mseVar.zzf = k2fVar;
        mseVar.zze = 6;
    }

    public static /* synthetic */ void t(mse mseVar, int i) {
        mseVar.zzg = i - 1;
        mseVar.zzd |= 1;
    }

    public static ase u() {
        return (ase) zzb.f();
    }

    @Override // kde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new cme(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", g2e.c, "zzh", sxe.class, "zzi", g2e.e, k2f.class, mze.class});
        }
        if (i2 == 3) {
            return new mse();
        }
        if (i2 == 4) {
            return new ase(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final mze o() {
        return this.zze == 7 ? (mze) this.zzf : mze.o();
    }
}
