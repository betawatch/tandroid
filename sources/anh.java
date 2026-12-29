// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class anh extends a8h {
    private static final anh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private aph zzh;
    private int zzi;

    static {
        anh anhVar = new anh();
        zzb = anhVar;
        a8h.k(anh.class, anhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [wgh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [a8h, java.lang.Object] */
    public static anh n(byte[] bArr, l3h l3hVar) {
        anh anhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (a8h) anhVar.d(4);
            try {
                ?? a = egh.c.a(r2.getClass());
                qt6 qt6Var = new qt6();
                l3hVar.getClass();
                a.b(r2, bArr, 0, length, qt6Var);
                a.zzf(r2);
                anhVar = r2;
            } catch (IndexOutOfBoundsException unused) {
                i3g.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (r9h e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof r9h) {
                    throw ((r9h) e2.getCause());
                }
                throw new r9h(e2.getMessage(), e2);
            } catch (qjh e3) {
                i3g.n(e3.getMessage());
                return null;
            }
        }
        if (anhVar == null || a8h.c(anhVar, true)) {
            return anhVar;
        }
        i3g.n(new qjh().getMessage());
        return null;
    }

    public static void p(anh anhVar, yph yphVar) {
        anhVar.zzi = yphVar.a;
        anhVar.zzd |= 4;
    }

    public static /* synthetic */ void q(anh anhVar, aph aphVar) {
        anhVar.zzh = aphVar;
        anhVar.zzd |= 2;
    }

    public static /* synthetic */ void r(anh anhVar, auh auhVar) {
        anhVar.zzf = auhVar;
        anhVar.zze = 7;
    }

    public static /* synthetic */ void s(anh anhVar, ywh ywhVar) {
        anhVar.zzf = ywhVar;
        anhVar.zze = 6;
    }

    public static /* synthetic */ void t(anh anhVar, int i) {
        anhVar.zzg = i - 1;
        anhVar.zzd |= 1;
    }

    public static omh u() {
        return (omh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", wwg.c, "zzh", gsh.class, "zzi", wwg.e, ywh.class, auh.class});
        }
        if (i2 == 3) {
            return new anh();
        }
        if (i2 == 4) {
            return new omh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final auh o() {
        return this.zze == 7 ? (auh) this.zzf : auh.o();
    }
}
