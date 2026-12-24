// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h0f extends gle {
    private static final h0f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private h2f zzh;
    private int zzi;

    static {
        h0f h0fVar = new h0f();
        zzb = h0fVar;
        gle.k(h0f.class, h0fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [due] */
    /* JADX WARN: Type inference failed for: r2v1, types: [gle, java.lang.Object] */
    public static h0f n(byte[] bArr, rge rgeVar) {
        h0f h0fVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (gle) h0fVar.d(4);
            try {
                ?? a = lte.c.a(r2.getClass());
                nt6 nt6Var = new nt6();
                rgeVar.getClass();
                a.a(r2, bArr, 0, length, nt6Var);
                a.zzf(r2);
                h0fVar = r2;
            } catch (xme e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof xme) {
                    throw ((xme) e2.getCause());
                }
                throw new xme(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                hed.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (xwe e3) {
                hed.h(e3.getMessage());
                return null;
            }
        }
        if (h0fVar == null || gle.c(h0fVar, true)) {
            return h0fVar;
        }
        hed.h(new xwe().getMessage());
        return null;
    }

    public static void p(h0f h0fVar, f3f f3fVar) {
        h0fVar.zzi = f3fVar.a;
        h0fVar.zzd |= 4;
    }

    public static /* synthetic */ void q(h0f h0fVar, h2f h2fVar) {
        h0fVar.zzh = h2fVar;
        h0fVar.zzd |= 2;
    }

    public static /* synthetic */ void r(h0f h0fVar, h7f h7fVar) {
        h0fVar.zzf = h7fVar;
        h0fVar.zze = 7;
    }

    public static /* synthetic */ void s(h0f h0fVar, faf fafVar) {
        h0fVar.zzf = fafVar;
        h0fVar.zze = 6;
    }

    public static /* synthetic */ void t(h0f h0fVar, int i) {
        h0fVar.zzg = i - 1;
        h0fVar.zzd |= 1;
    }

    public static vze u() {
        return (vze) zzb.f();
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", bae.c, "zzh", n5f.class, "zzi", bae.e, faf.class, h7f.class});
        }
        if (i2 == 3) {
            return new h0f();
        }
        if (i2 == 4) {
            return new vze(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h7f o() {
        return this.zze == 7 ? (h7f) this.zzf : h7f.o();
    }
}
