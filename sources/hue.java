// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hue extends ffe {
    private static final hue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private hwe zzh;
    private int zzi;

    static {
        hue hueVar = new hue();
        zzb = hueVar;
        ffe.k(hue.class, hueVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [doe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ffe, java.lang.Object] */
    public static hue n(byte[] bArr, qae qaeVar) {
        hue hueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (ffe) hueVar.d(4);
            try {
                ?? a = lne.c.a(r2.getClass());
                fq6 fq6Var = new fq6();
                qaeVar.getClass();
                a.a(r2, bArr, 0, length, fq6Var);
                a.zzf(r2);
                hueVar = r2;
            } catch (IOException e) {
                if (e.getCause() instanceof wge) {
                    throw ((wge) e.getCause());
                }
                throw new wge(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (wge e2) {
                throw e2;
            } catch (xqe e3) {
                i8d.m(e3.getMessage());
                return null;
            }
        }
        if (hueVar == null || ffe.c(hueVar, true)) {
            return hueVar;
        }
        i8d.m(new xqe().getMessage());
        return null;
    }

    public static void p(hue hueVar, fxe fxeVar) {
        hueVar.zzi = fxeVar.a;
        hueVar.zzd |= 4;
    }

    public static /* synthetic */ void q(hue hueVar, hwe hweVar) {
        hueVar.zzh = hweVar;
        hueVar.zzd |= 2;
    }

    public static /* synthetic */ void r(hue hueVar, h1f h1fVar) {
        hueVar.zzf = h1fVar;
        hueVar.zze = 7;
    }

    public static /* synthetic */ void s(hue hueVar, f4f f4fVar) {
        hueVar.zzf = f4fVar;
        hueVar.zze = 6;
    }

    public static /* synthetic */ void t(hue hueVar, int i) {
        hueVar.zzg = i - 1;
        hueVar.zzd |= 1;
    }

    public static vte u() {
        return (vte) zzb.f();
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", b4e.c, "zzh", nze.class, "zzi", b4e.e, f4f.class, h1f.class});
        }
        if (i2 == 3) {
            return new hue();
        }
        if (i2 == 4) {
            return new vte(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h1f o() {
        return this.zze == 7 ? (h1f) this.zzf : h1f.o();
    }
}
