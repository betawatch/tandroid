// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class huh extends hfh {
    private static final huh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private hwh zzh;
    private int zzi;

    static {
        huh huhVar = new huh();
        zzb = huhVar;
        hfh.k(huh.class, huhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [doh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [hfh, java.lang.Object] */
    public static huh n(byte[] bArr, sah sahVar) {
        huh huhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (hfh) huhVar.d(4);
            try {
                ?? a = mnh.c.a(r2.getClass());
                pn6 pn6Var = new pn6();
                sahVar.getClass();
                a.a(r2, bArr, 0, length, pn6Var);
                a.zzf(r2);
                huhVar = r2;
            } catch (IOException e) {
                if (e.getCause() instanceof ygh) {
                    throw ((ygh) e.getCause());
                }
                throw new ygh(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                tag.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (xqh e2) {
                tag.n(e2.getMessage());
                return null;
            } catch (ygh e3) {
                throw e3;
            }
        }
        if (huhVar == null || hfh.c(huhVar, true)) {
            return huhVar;
        }
        tag.n(new xqh().getMessage());
        return null;
    }

    public static void p(huh huhVar, fxh fxhVar) {
        huhVar.zzi = fxhVar.a;
        huhVar.zzd |= 4;
    }

    public static /* synthetic */ void q(huh huhVar, hwh hwhVar) {
        huhVar.zzh = hwhVar;
        huhVar.zzd |= 2;
    }

    public static /* synthetic */ void r(huh huhVar, h1i h1iVar) {
        huhVar.zzf = h1iVar;
        huhVar.zze = 7;
    }

    public static /* synthetic */ void s(huh huhVar, f4i f4iVar) {
        huhVar.zzf = f4iVar;
        huhVar.zze = 6;
    }

    public static /* synthetic */ void t(huh huhVar, int i) {
        huhVar.zzg = i - 1;
        huhVar.zzd |= 1;
    }

    public static vth u() {
        return (vth) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", d4h.c, "zzh", nzh.class, "zzi", d4h.e, f4i.class, h1i.class});
        }
        if (i2 == 3) {
            return new huh();
        }
        if (i2 == 4) {
            return new vth(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final h1i o() {
        return this.zze == 7 ? (h1i) this.zzf : h1i.o();
    }
}
