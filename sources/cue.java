// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cue extends afe {
    private static final cue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private cwe zzh;
    private int zzi;

    static {
        cue cueVar = new cue();
        zzb = cueVar;
        afe.k(cue.class, cueVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [xne] */
    /* JADX WARN: Type inference failed for: r2v1, types: [afe, java.lang.Object] */
    public static cue n(byte[] bArr, lae laeVar) {
        cue cueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (afe) cueVar.d(4);
            try {
                ?? a = fne.c.a(r2.getClass());
                zp6 zp6Var = new zp6();
                laeVar.getClass();
                a.a(r2, bArr, 0, length, zp6Var);
                a.zzf(r2);
                cueVar = r2;
            } catch (rge e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof rge) {
                    throw ((rge) e2.getCause());
                }
                throw new rge(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                b8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (sqe e3) {
                b8d.l(e3.getMessage());
                return null;
            }
        }
        if (cueVar == null || afe.c(cueVar, true)) {
            return cueVar;
        }
        b8d.l(new sqe().getMessage());
        return null;
    }

    public static void p(cue cueVar, bxe bxeVar) {
        cueVar.zzi = bxeVar.a;
        cueVar.zzd |= 4;
    }

    public static /* synthetic */ void q(cue cueVar, cwe cweVar) {
        cueVar.zzh = cweVar;
        cueVar.zzd |= 2;
    }

    public static /* synthetic */ void r(cue cueVar, d1f d1fVar) {
        cueVar.zzf = d1fVar;
        cueVar.zze = 7;
    }

    public static /* synthetic */ void s(cue cueVar, b4f b4fVar) {
        cueVar.zzf = b4fVar;
        cueVar.zze = 6;
    }

    public static /* synthetic */ void t(cue cueVar, int i) {
        cueVar.zzg = i - 1;
        cueVar.zzd |= 1;
    }

    public static qte u() {
        return (qte) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", w3e.c, "zzh", jze.class, "zzi", w3e.e, b4f.class, d1f.class});
        }
        if (i2 == 3) {
            return new cue();
        }
        if (i2 == 4) {
            return new qte(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final d1f o() {
        return this.zze == 7 ? (d1f) this.zzf : d1f.o();
    }
}
