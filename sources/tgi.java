// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tgi extends asi {
    private static final tgi zzb;
    private int zzd;
    private pji zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zmi zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        tgi tgiVar = new tgi();
        zzb = tgiVar;
        asi.e(tgi.class, tgiVar);
    }

    public static sgi l() {
        return (sgi) zzb.j();
    }

    public static sgi m(tgi tgiVar) {
        zri j = zzb.j();
        asi asiVar = j.a;
        if (!asiVar.equals(tgiVar)) {
            if (!j.b.g()) {
                asi asiVar2 = (asi) asiVar.h(4, null);
                vti.c.a(asiVar2.getClass()).c(asiVar2, j.b);
                j.b = asiVar2;
            }
            asi asiVar3 = j.b;
            vti.c.a(asiVar3.getClass()).c(asiVar3, tgiVar);
        }
        return (sgi) j;
    }

    public static tgi n() {
        return zzb;
    }

    public static /* synthetic */ void o(tgi tgiVar, pji pjiVar) {
        tgiVar.zze = pjiVar;
        tgiVar.zzd |= 1;
    }

    public static /* synthetic */ void p(tgi tgiVar, boolean z) {
        tgiVar.zzd |= 2;
        tgiVar.zzf = z;
    }

    public static /* synthetic */ void q(tgi tgiVar, long j) {
        tgiVar.zzd |= 4;
        tgiVar.zzg = j;
    }

    public static /* synthetic */ void r(tgi tgiVar, int i) {
        tgiVar.zzd |= 64;
        tgiVar.zzk = i;
    }

    public static /* synthetic */ void s(tgi tgiVar, int i) {
        tgiVar.zzd |= 128;
        tgiVar.zzl = i;
    }

    public static /* synthetic */ void t(tgi tgiVar, int i) {
        tgiVar.zzd |= 1024;
        tgiVar.zzo = i;
    }

    public static /* synthetic */ void u(tgi tgiVar, boolean z) {
        tgiVar.zzd |= 2048;
        tgiVar.zzp = z;
    }

    public static /* synthetic */ void v(tgi tgiVar, int i) {
        tgiVar.zzd |= TLObject.FLAG_12;
        tgiVar.zzq = i;
    }

    public static /* synthetic */ void w(tgi tgiVar, int i) {
        tgiVar.zzd |= TLObject.FLAG_13;
        tgiVar.zzr = i;
    }

    public static /* synthetic */ void x(tgi tgiVar, boolean z) {
        tgiVar.zzd |= TLObject.FLAG_14;
        tgiVar.zzs = z;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", wii.n, "zzj", rfi.h, "zzk", "zzl", "zzm", "zzn", qci.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new tgi();
        }
        if (i2 == 4) {
            return new sgi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
