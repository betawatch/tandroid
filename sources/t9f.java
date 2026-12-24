// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t9f extends sue {
    private static final t9f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private tbf zzh;
    private int zzi;

    static {
        t9f t9fVar = new t9f();
        zzb = t9fVar;
        sue.k(t9f.class, t9fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [p3f] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, sue] */
    public static t9f n(byte[] bArr, dqe dqeVar) {
        t9f t9fVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (sue) t9fVar.d(4);
            try {
                ?? a = x2f.c.a(r2.getClass());
                pz6 pz6Var = new pz6();
                dqeVar.getClass();
                a.b(r2, bArr, 0, length, pz6Var);
                a.zzf(r2);
                t9fVar = r2;
            } catch (j6f e) {
                uod.n(e.getMessage());
                return null;
            } catch (IndexOutOfBoundsException unused) {
                uod.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (jwe e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof jwe) {
                    throw ((jwe) e3.getCause());
                }
                throw new jwe(e3.getMessage(), e3);
            }
        }
        if (t9fVar == null || sue.c(t9fVar, true)) {
            return t9fVar;
        }
        uod.n(new j6f().getMessage());
        return null;
    }

    public static void p(t9f t9fVar, rcf rcfVar) {
        t9fVar.zzi = rcfVar.a;
        t9fVar.zzd |= 4;
    }

    public static /* synthetic */ void q(t9f t9fVar, tbf tbfVar) {
        t9fVar.zzh = tbfVar;
        t9fVar.zzd |= 2;
    }

    public static /* synthetic */ void r(t9f t9fVar, tgf tgfVar) {
        t9fVar.zzf = tgfVar;
        t9fVar.zze = 7;
    }

    public static /* synthetic */ void s(t9f t9fVar, rjf rjfVar) {
        t9fVar.zzf = rjfVar;
        t9fVar.zze = 6;
    }

    public static /* synthetic */ void t(t9f t9fVar, int i) {
        t9fVar.zzg = i - 1;
        t9fVar.zzd |= 1;
    }

    public static h9f u() {
        return (h9f) zzb.f();
    }

    @Override // sue
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new j3f(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", oje.c, "zzh", zef.class, "zzi", oje.e, rjf.class, tgf.class});
        }
        if (i2 == 3) {
            return new t9f();
        }
        if (i2 == 4) {
            return new h9f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final tgf o() {
        return this.zze == 7 ? (tgf) this.zzf : tgf.o();
    }
}
