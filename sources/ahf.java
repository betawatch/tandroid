// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ahf extends isf {
    private static final ahf zzb;
    private int zzd;
    private vjf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private hnf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ahf ahfVar = new ahf();
        zzb = ahfVar;
        isf.e(ahf.class, ahfVar);
    }

    public static zgf l() {
        return (zgf) zzb.j();
    }

    public static zgf m(ahf ahfVar) {
        hsf j = zzb.j();
        isf isfVar = j.a;
        if (!isfVar.equals(ahfVar)) {
            if (!j.b.g()) {
                isf isfVar2 = (isf) isfVar.h(4, null);
                duf.c.a(isfVar2.getClass()).c(isfVar2, j.b);
                j.b = isfVar2;
            }
            isf isfVar3 = j.b;
            duf.c.a(isfVar3.getClass()).c(isfVar3, ahfVar);
        }
        return (zgf) j;
    }

    public static ahf n() {
        return zzb;
    }

    public static /* synthetic */ void o(ahf ahfVar, vjf vjfVar) {
        ahfVar.zze = vjfVar;
        ahfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(ahf ahfVar, boolean z) {
        ahfVar.zzd |= 2;
        ahfVar.zzf = z;
    }

    public static /* synthetic */ void q(ahf ahfVar, long j) {
        ahfVar.zzd |= 4;
        ahfVar.zzg = j;
    }

    public static /* synthetic */ void r(ahf ahfVar, int i) {
        ahfVar.zzd |= 64;
        ahfVar.zzk = i;
    }

    public static /* synthetic */ void s(ahf ahfVar, int i) {
        ahfVar.zzd |= 128;
        ahfVar.zzl = i;
    }

    public static /* synthetic */ void t(ahf ahfVar, int i) {
        ahfVar.zzd |= 1024;
        ahfVar.zzo = i;
    }

    public static /* synthetic */ void u(ahf ahfVar, boolean z) {
        ahfVar.zzd |= 2048;
        ahfVar.zzp = z;
    }

    public static /* synthetic */ void v(ahf ahfVar, int i) {
        ahfVar.zzd |= TLObject.FLAG_12;
        ahfVar.zzq = i;
    }

    public static /* synthetic */ void w(ahf ahfVar, int i) {
        ahfVar.zzd |= TLObject.FLAG_13;
        ahfVar.zzr = i;
    }

    public static /* synthetic */ void x(ahf ahfVar, boolean z) {
        ahfVar.zzd |= TLObject.FLAG_14;
        ahfVar.zzs = z;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", wcf.n, "zzj", rje.f, "zzk", "zzl", "zzm", "zzn", hm7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new ahf();
        }
        if (i2 == 4) {
            return new zgf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
