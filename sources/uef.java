// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uef extends cqf {
    private static final uef zzb;
    private int zzd;
    private phf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private blf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        uef uefVar = new uef();
        zzb = uefVar;
        cqf.e(uef.class, uefVar);
    }

    public static tef l() {
        return (tef) zzb.j();
    }

    public static tef m(uef uefVar) {
        bqf j = zzb.j();
        cqf cqfVar = j.a;
        if (!cqfVar.equals(uefVar)) {
            if (!j.b.g()) {
                cqf cqfVar2 = (cqf) cqfVar.h(4, null);
                xrf.c.a(cqfVar2.getClass()).c(cqfVar2, j.b);
                j.b = cqfVar2;
            }
            cqf cqfVar3 = j.b;
            xrf.c.a(cqfVar3.getClass()).c(cqfVar3, uefVar);
        }
        return (tef) j;
    }

    public static uef n() {
        return zzb;
    }

    public static /* synthetic */ void o(uef uefVar, phf phfVar) {
        uefVar.zze = phfVar;
        uefVar.zzd |= 1;
    }

    public static /* synthetic */ void p(uef uefVar, boolean z) {
        uefVar.zzd |= 2;
        uefVar.zzf = z;
    }

    public static /* synthetic */ void q(uef uefVar, long j) {
        uefVar.zzd |= 4;
        uefVar.zzg = j;
    }

    public static /* synthetic */ void r(uef uefVar, int i) {
        uefVar.zzd |= 64;
        uefVar.zzk = i;
    }

    public static /* synthetic */ void s(uef uefVar, int i) {
        uefVar.zzd |= 128;
        uefVar.zzl = i;
    }

    public static /* synthetic */ void t(uef uefVar, int i) {
        uefVar.zzd |= 1024;
        uefVar.zzo = i;
    }

    public static /* synthetic */ void u(uef uefVar, boolean z) {
        uefVar.zzd |= 2048;
        uefVar.zzp = z;
    }

    public static /* synthetic */ void v(uef uefVar, int i) {
        uefVar.zzd |= TLObject.FLAG_12;
        uefVar.zzq = i;
    }

    public static /* synthetic */ void w(uef uefVar, int i) {
        uefVar.zzd |= TLObject.FLAG_13;
        uefVar.zzr = i;
    }

    public static /* synthetic */ void x(uef uefVar, boolean z) {
        uefVar.zzd |= TLObject.FLAG_14;
        uefVar.zzs = z;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", qaf.n, "zzj", khe.f, "zzk", "zzl", "zzm", "zzn", xk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new uef();
        }
        if (i2 == 4) {
            return new tef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
