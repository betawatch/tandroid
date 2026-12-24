// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class omf extends xxf {
    private static final omf zzb;
    private int zzd;
    private jpf zze;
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
        omf omfVar = new omf();
        zzb = omfVar;
        xxf.e(omf.class, omfVar);
    }

    public static nmf l() {
        return (nmf) zzb.j();
    }

    public static nmf m(omf omfVar) {
        wxf j = zzb.j();
        xxf xxfVar = j.a;
        if (!xxfVar.equals(omfVar)) {
            if (!j.b.g()) {
                xxf xxfVar2 = (xxf) xxfVar.h(4, null);
                szf.c.a(xxfVar2.getClass()).c(xxfVar2, j.b);
                j.b = xxfVar2;
            }
            xxf xxfVar3 = j.b;
            szf.c.a(xxfVar3.getClass()).c(xxfVar3, omfVar);
        }
        return (nmf) j;
    }

    public static omf n() {
        return zzb;
    }

    public static /* synthetic */ void o(omf omfVar, jpf jpfVar) {
        omfVar.zze = jpfVar;
        omfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(omf omfVar, boolean z) {
        omfVar.zzd |= 2;
        omfVar.zzf = z;
    }

    public static /* synthetic */ void q(omf omfVar, long j) {
        omfVar.zzd |= 4;
        omfVar.zzg = j;
    }

    public static /* synthetic */ void r(omf omfVar, int i) {
        omfVar.zzd |= 64;
        omfVar.zzk = i;
    }

    public static /* synthetic */ void s(omf omfVar, int i) {
        omfVar.zzd |= 128;
        omfVar.zzl = i;
    }

    public static /* synthetic */ void t(omf omfVar, int i) {
        omfVar.zzd |= 1024;
        omfVar.zzo = i;
    }

    public static /* synthetic */ void u(omf omfVar, boolean z) {
        omfVar.zzd |= 2048;
        omfVar.zzp = z;
    }

    public static /* synthetic */ void v(omf omfVar, int i) {
        omfVar.zzd |= TLObject.FLAG_12;
        omfVar.zzq = i;
    }

    public static /* synthetic */ void w(omf omfVar, int i) {
        omfVar.zzd |= TLObject.FLAG_13;
        omfVar.zzr = i;
    }

    public static /* synthetic */ void x(omf omfVar, boolean z) {
        omfVar.zzd |= TLObject.FLAG_14;
        omfVar.zzs = z;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", kif.n, "zzj", gpe.f, "zzk", "zzl", "zzm", "zzn", mo7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new omf();
        }
        if (i2 == 4) {
            return new nmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
