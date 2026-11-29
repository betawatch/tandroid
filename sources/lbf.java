// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lbf extends umf {
    private static final lbf zzb;
    private int zzd;
    private hef zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private thf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        lbf lbfVar = new lbf();
        zzb = lbfVar;
        umf.e(lbf.class, lbfVar);
    }

    public static kbf l() {
        return (kbf) zzb.j();
    }

    public static kbf m(lbf lbfVar) {
        tmf j = zzb.j();
        umf umfVar = j.a;
        if (!umfVar.equals(lbfVar)) {
            if (!j.b.g()) {
                umf umfVar2 = (umf) umfVar.h(4, null);
                pof.c.a(umfVar2.getClass()).c(umfVar2, j.b);
                j.b = umfVar2;
            }
            umf umfVar3 = j.b;
            pof.c.a(umfVar3.getClass()).c(umfVar3, lbfVar);
        }
        return (kbf) j;
    }

    public static lbf n() {
        return zzb;
    }

    public static /* synthetic */ void o(lbf lbfVar, hef hefVar) {
        lbfVar.zze = hefVar;
        lbfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(lbf lbfVar, boolean z) {
        lbfVar.zzd |= 2;
        lbfVar.zzf = z;
    }

    public static /* synthetic */ void q(lbf lbfVar, long j) {
        lbfVar.zzd |= 4;
        lbfVar.zzg = j;
    }

    public static /* synthetic */ void r(lbf lbfVar, int i) {
        lbfVar.zzd |= 64;
        lbfVar.zzk = i;
    }

    public static /* synthetic */ void s(lbf lbfVar, int i) {
        lbfVar.zzd |= 128;
        lbfVar.zzl = i;
    }

    public static /* synthetic */ void t(lbf lbfVar, int i) {
        lbfVar.zzd |= 1024;
        lbfVar.zzo = i;
    }

    public static /* synthetic */ void u(lbf lbfVar, boolean z) {
        lbfVar.zzd |= 2048;
        lbfVar.zzp = z;
    }

    public static /* synthetic */ void v(lbf lbfVar, int i) {
        lbfVar.zzd |= TLObject.FLAG_12;
        lbfVar.zzq = i;
    }

    public static /* synthetic */ void w(lbf lbfVar, int i) {
        lbfVar.zzd |= TLObject.FLAG_13;
        lbfVar.zzr = i;
    }

    public static /* synthetic */ void x(lbf lbfVar, boolean z) {
        lbfVar.zzd |= TLObject.FLAG_14;
        lbfVar.zzs = z;
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", i7f.n, "zzj", dee.f, "zzk", "zzl", "zzm", "zzn", vi7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new lbf();
        }
        if (i2 == 4) {
            return new kbf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
