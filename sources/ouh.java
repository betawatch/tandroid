// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ouh extends ofh {
    private static final ouh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private owh zzh;
    private int zzi;

    static {
        ouh ouhVar = new ouh();
        zzb = ouhVar;
        ofh.k(ouh.class, ouhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [koh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, ofh] */
    public static ouh n(byte[] bArr, zah zahVar) {
        ouh ouhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (ofh) ouhVar.d(4);
            try {
                ?? a = tnh.c.a(r2.getClass());
                vp6 vp6Var = new vp6();
                zahVar.getClass();
                a.a(r2, bArr, 0, length, vp6Var);
                a.zzf(r2);
                ouhVar = r2;
            } catch (erh e) {
                scg.m(e.getMessage());
                return null;
            } catch (fhh e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof fhh) {
                    throw ((fhh) e3.getCause());
                }
                throw new fhh(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                scg.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (ouhVar == null || ofh.c(ouhVar, true)) {
            return ouhVar;
        }
        scg.m(new erh().getMessage());
        return null;
    }

    public static void p(ouh ouhVar, mxh mxhVar) {
        ouhVar.zzi = mxhVar.a;
        ouhVar.zzd |= 4;
    }

    public static /* synthetic */ void q(ouh ouhVar, owh owhVar) {
        ouhVar.zzh = owhVar;
        ouhVar.zzd |= 2;
    }

    public static /* synthetic */ void r(ouh ouhVar, o1i o1iVar) {
        ouhVar.zzf = o1iVar;
        ouhVar.zze = 7;
    }

    public static /* synthetic */ void s(ouh ouhVar, m4i m4iVar) {
        ouhVar.zzf = m4iVar;
        ouhVar.zze = 6;
    }

    public static /* synthetic */ void t(ouh ouhVar, int i) {
        ouhVar.zzg = i - 1;
        ouhVar.zzd |= 1;
    }

    public static cuh u() {
        return (cuh) zzb.f();
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", k4h.c, "zzh", uzh.class, "zzi", k4h.e, m4i.class, o1i.class});
        }
        if (i2 == 3) {
            return new ouh();
        }
        if (i2 == 4) {
            return new cuh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final o1i o() {
        return this.zze == 7 ? (o1i) this.zzf : o1i.o();
    }
}
