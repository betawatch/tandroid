// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class krg extends jcg {
    private static final krg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private ktg zzh;
    private int zzi;

    static {
        krg krgVar = new krg();
        zzb = krgVar;
        jcg.k(krg.class, krgVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [glg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, jcg] */
    public static krg n(byte[] bArr, v7g v7gVar) {
        krg krgVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (jcg) krgVar.d(4);
            try {
                ?? a = okg.c.a(r2.getClass());
                ty6 ty6Var = new ty6();
                v7gVar.getClass();
                a.a(r2, bArr, 0, length, ty6Var);
                a.zzf(r2);
                krgVar = r2;
            } catch (aeg e) {
                throw e;
            } catch (aog e2) {
                j9f.m(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof aeg) {
                    throw ((aeg) e3.getCause());
                }
                throw new aeg(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                j9f.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (krgVar == null || jcg.c(krgVar, true)) {
            return krgVar;
        }
        j9f.m(new aog().getMessage());
        return null;
    }

    public static void p(krg krgVar, iug iugVar) {
        krgVar.zzi = iugVar.a;
        krgVar.zzd |= 4;
    }

    public static /* synthetic */ void q(krg krgVar, ktg ktgVar) {
        krgVar.zzh = ktgVar;
        krgVar.zzd |= 2;
    }

    public static /* synthetic */ void r(krg krgVar, kyg kygVar) {
        krgVar.zzf = kygVar;
        krgVar.zze = 7;
    }

    public static /* synthetic */ void s(krg krgVar, i1h i1hVar) {
        krgVar.zzf = i1hVar;
        krgVar.zze = 6;
    }

    public static /* synthetic */ void t(krg krgVar, int i) {
        krgVar.zzg = i - 1;
        krgVar.zzd |= 1;
    }

    public static yqg u() {
        return (yqg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", f1g.c, "zzh", qwg.class, "zzi", f1g.e, i1h.class, kyg.class});
        }
        if (i2 == 3) {
            return new krg();
        }
        if (i2 == 4) {
            return new yqg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final kyg o() {
        return this.zze == 7 ? (kyg) this.zzf : kyg.o();
    }
}
