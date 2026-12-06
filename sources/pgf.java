// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pgf extends xrf {
    private static final pgf zzb;
    private int zzd;
    private kjf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wmf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        pgf pgfVar = new pgf();
        zzb = pgfVar;
        xrf.e(pgf.class, pgfVar);
    }

    public static ogf l() {
        return (ogf) zzb.j();
    }

    public static ogf m(pgf pgfVar) {
        wrf j = zzb.j();
        xrf xrfVar = j.a;
        if (!xrfVar.equals(pgfVar)) {
            if (!j.b.g()) {
                xrf xrfVar2 = (xrf) xrfVar.h(4, null);
                stf.c.a(xrfVar2.getClass()).d(xrfVar2, j.b);
                j.b = xrfVar2;
            }
            xrf xrfVar3 = j.b;
            stf.c.a(xrfVar3.getClass()).d(xrfVar3, pgfVar);
        }
        return (ogf) j;
    }

    public static pgf n() {
        return zzb;
    }

    public static /* synthetic */ void o(pgf pgfVar, kjf kjfVar) {
        pgfVar.zze = kjfVar;
        pgfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(pgf pgfVar, boolean z) {
        pgfVar.zzd |= 2;
        pgfVar.zzf = z;
    }

    public static /* synthetic */ void q(pgf pgfVar, long j) {
        pgfVar.zzd |= 4;
        pgfVar.zzg = j;
    }

    public static /* synthetic */ void r(pgf pgfVar, int i) {
        pgfVar.zzd |= 64;
        pgfVar.zzk = i;
    }

    public static /* synthetic */ void s(pgf pgfVar, int i) {
        pgfVar.zzd |= 128;
        pgfVar.zzl = i;
    }

    public static /* synthetic */ void t(pgf pgfVar, int i) {
        pgfVar.zzd |= 1024;
        pgfVar.zzo = i;
    }

    public static /* synthetic */ void u(pgf pgfVar, boolean z) {
        pgfVar.zzd |= 2048;
        pgfVar.zzp = z;
    }

    public static /* synthetic */ void v(pgf pgfVar, int i) {
        pgfVar.zzd |= TLObject.FLAG_12;
        pgfVar.zzq = i;
    }

    public static /* synthetic */ void w(pgf pgfVar, int i) {
        pgfVar.zzd |= TLObject.FLAG_13;
        pgfVar.zzr = i;
    }

    public static /* synthetic */ void x(pgf pgfVar, boolean z) {
        pgfVar.zzd |= TLObject.FLAG_14;
        pgfVar.zzs = z;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", lcf.n, "zzj", fje.f, "zzk", "zzl", "zzm", "zzn", ol7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new pgf();
        }
        if (i2 == 4) {
            return new ogf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
