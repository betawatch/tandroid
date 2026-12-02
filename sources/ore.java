// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ore extends mce {
    private static final ore zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private ote zzh;
    private int zzi;

    static {
        ore oreVar = new ore();
        zzb = oreVar;
        mce.k(ore.class, oreVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kle] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, mce] */
    public static ore n(byte[] bArr, x7e x7eVar) {
        ore oreVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (mce) oreVar.d(4);
            try {
                ?? a = ske.c.a(r2.getClass());
                uo6 uo6Var = new uo6();
                x7eVar.getClass();
                a.a(r2, bArr, 0, length, uo6Var);
                a.zzf(r2);
                oreVar = r2;
            } catch (dee e) {
                throw e;
            } catch (eoe e2) {
                u5d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof dee) {
                    throw ((dee) e3.getCause());
                }
                throw new dee(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                u5d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (oreVar == null || mce.c(oreVar, true)) {
            return oreVar;
        }
        u5d.n(new eoe().getMessage());
        return null;
    }

    public static void p(ore oreVar, nue nueVar) {
        oreVar.zzi = nueVar.a;
        oreVar.zzd |= 4;
    }

    public static /* synthetic */ void q(ore oreVar, ote oteVar) {
        oreVar.zzh = oteVar;
        oreVar.zzd |= 2;
    }

    public static /* synthetic */ void r(ore oreVar, pye pyeVar) {
        oreVar.zzf = pyeVar;
        oreVar.zze = 7;
    }

    public static /* synthetic */ void s(ore oreVar, n1f n1fVar) {
        oreVar.zzf = n1fVar;
        oreVar.zze = 6;
    }

    public static /* synthetic */ void t(ore oreVar, int i) {
        oreVar.zzg = i - 1;
        oreVar.zzd |= 1;
    }

    public static cre u() {
        return (cre) zzb.f();
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h1e.c, "zzh", vwe.class, "zzi", h1e.e, n1f.class, pye.class});
        }
        if (i2 == 3) {
            return new ore();
        }
        if (i2 == 4) {
            return new cre(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final pye o() {
        return this.zze == 7 ? (pye) this.zzf : pye.o();
    }
}
