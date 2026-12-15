// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sif extends buf {
    private static final sif zzb;
    private int zzd;
    private nlf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zof zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        sif sifVar = new sif();
        zzb = sifVar;
        buf.e(sif.class, sifVar);
    }

    public static rif l() {
        return (rif) zzb.j();
    }

    public static rif m(sif sifVar) {
        auf j = zzb.j();
        buf bufVar = j.a;
        if (!bufVar.equals(sifVar)) {
            if (!j.b.g()) {
                buf bufVar2 = (buf) bufVar.h(4, null);
                wvf.c.a(bufVar2.getClass()).c(bufVar2, j.b);
                j.b = bufVar2;
            }
            buf bufVar3 = j.b;
            wvf.c.a(bufVar3.getClass()).c(bufVar3, sifVar);
        }
        return (rif) j;
    }

    public static sif n() {
        return zzb;
    }

    public static /* synthetic */ void o(sif sifVar, nlf nlfVar) {
        sifVar.zze = nlfVar;
        sifVar.zzd |= 1;
    }

    public static /* synthetic */ void p(sif sifVar, boolean z) {
        sifVar.zzd |= 2;
        sifVar.zzf = z;
    }

    public static /* synthetic */ void q(sif sifVar, long j) {
        sifVar.zzd |= 4;
        sifVar.zzg = j;
    }

    public static /* synthetic */ void r(sif sifVar, int i) {
        sifVar.zzd |= 64;
        sifVar.zzk = i;
    }

    public static /* synthetic */ void s(sif sifVar, int i) {
        sifVar.zzd |= 128;
        sifVar.zzl = i;
    }

    public static /* synthetic */ void t(sif sifVar, int i) {
        sifVar.zzd |= 1024;
        sifVar.zzo = i;
    }

    public static /* synthetic */ void u(sif sifVar, boolean z) {
        sifVar.zzd |= 2048;
        sifVar.zzp = z;
    }

    public static /* synthetic */ void v(sif sifVar, int i) {
        sifVar.zzd |= TLObject.FLAG_12;
        sifVar.zzq = i;
    }

    public static /* synthetic */ void w(sif sifVar, int i) {
        sifVar.zzd |= TLObject.FLAG_13;
        sifVar.zzr = i;
    }

    public static /* synthetic */ void x(sif sifVar, boolean z) {
        sifVar.zzd |= TLObject.FLAG_14;
        sifVar.zzs = z;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", oef.n, "zzj", kle.f, "zzk", "zzl", "zzm", "zzn", en7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new sif();
        }
        if (i2 == 4) {
            return new rif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
