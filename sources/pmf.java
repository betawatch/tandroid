// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pmf extends xxf {
    private static final pmf zzb;
    private int zzd;
    private kpf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wsf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        pmf pmfVar = new pmf();
        zzb = pmfVar;
        xxf.e(pmf.class, pmfVar);
    }

    public static omf l() {
        return (omf) zzb.j();
    }

    public static omf m(pmf pmfVar) {
        wxf j = zzb.j();
        xxf xxfVar = j.a;
        if (!xxfVar.equals(pmfVar)) {
            if (!j.b.g()) {
                xxf xxfVar2 = (xxf) xxfVar.h(4, null);
                szf.c.a(xxfVar2.getClass()).c(xxfVar2, j.b);
                j.b = xxfVar2;
            }
            xxf xxfVar3 = j.b;
            szf.c.a(xxfVar3.getClass()).c(xxfVar3, pmfVar);
        }
        return (omf) j;
    }

    public static pmf n() {
        return zzb;
    }

    public static /* synthetic */ void o(pmf pmfVar, kpf kpfVar) {
        pmfVar.zze = kpfVar;
        pmfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(pmf pmfVar, boolean z) {
        pmfVar.zzd |= 2;
        pmfVar.zzf = z;
    }

    public static /* synthetic */ void q(pmf pmfVar, long j) {
        pmfVar.zzd |= 4;
        pmfVar.zzg = j;
    }

    public static /* synthetic */ void r(pmf pmfVar, int i) {
        pmfVar.zzd |= 64;
        pmfVar.zzk = i;
    }

    public static /* synthetic */ void s(pmf pmfVar, int i) {
        pmfVar.zzd |= 128;
        pmfVar.zzl = i;
    }

    public static /* synthetic */ void t(pmf pmfVar, int i) {
        pmfVar.zzd |= 1024;
        pmfVar.zzo = i;
    }

    public static /* synthetic */ void u(pmf pmfVar, boolean z) {
        pmfVar.zzd |= 2048;
        pmfVar.zzp = z;
    }

    public static /* synthetic */ void v(pmf pmfVar, int i) {
        pmfVar.zzd |= TLObject.FLAG_12;
        pmfVar.zzq = i;
    }

    public static /* synthetic */ void w(pmf pmfVar, int i) {
        pmfVar.zzd |= TLObject.FLAG_13;
        pmfVar.zzr = i;
    }

    public static /* synthetic */ void x(pmf pmfVar, boolean z) {
        pmfVar.zzd |= TLObject.FLAG_14;
        pmfVar.zzs = z;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", lif.n, "zzj", gpe.f, "zzk", "zzl", "zzm", "zzn", mo7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new pmf();
        }
        if (i2 == 4) {
            return new omf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
