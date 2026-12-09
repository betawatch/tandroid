// default package

import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ave extends yfe {
    private static final ave zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private axe zzh;
    private int zzi;

    static {
        ave aveVar = new ave();
        zzb = aveVar;
        yfe.k(ave.class, aveVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [woe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, yfe] */
    public static ave n(byte[] bArr, jbe jbeVar) {
        ave aveVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (yfe) aveVar.d(4);
            try {
                ?? a = eoe.c.a(r2.getClass());
                mr6 mr6Var = new mr6();
                jbeVar.getClass();
                a.a(r2, bArr, 0, length, mr6Var);
                a.zzf(r2);
                aveVar = r2;
            } catch (phe e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof phe) {
                    throw ((phe) e2.getCause());
                }
                throw new phe(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                c9d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (qre e3) {
                c9d.m(e3.getMessage());
                return null;
            }
        }
        if (aveVar == null || yfe.c(aveVar, true)) {
            return aveVar;
        }
        c9d.m(new qre().getMessage());
        return null;
    }

    public static void p(ave aveVar, yxe yxeVar) {
        aveVar.zzi = yxeVar.a;
        aveVar.zzd |= 4;
    }

    public static /* synthetic */ void q(ave aveVar, axe axeVar) {
        aveVar.zzh = axeVar;
        aveVar.zzd |= 2;
    }

    public static /* synthetic */ void r(ave aveVar, b2f b2fVar) {
        aveVar.zzf = b2fVar;
        aveVar.zze = 7;
    }

    public static /* synthetic */ void s(ave aveVar, z4f z4fVar) {
        aveVar.zzf = z4fVar;
        aveVar.zze = 6;
    }

    public static /* synthetic */ void t(ave aveVar, int i) {
        aveVar.zzg = i - 1;
        aveVar.zzd |= 1;
    }

    public static oue u() {
        return (oue) zzb.f();
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", u4e.c, "zzh", h0f.class, "zzi", u4e.e, z4f.class, b2f.class});
        }
        if (i2 == 3) {
            return new ave();
        }
        if (i2 == 4) {
            return new oue(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final b2f o() {
        return this.zze == 7 ? (b2f) this.zzf : b2f.o();
    }
}
