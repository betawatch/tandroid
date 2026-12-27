// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ffh extends oqh {
    private static final ffh zzb;
    private int zzd;
    private aih zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private mlh zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ffh ffhVar = new ffh();
        zzb = ffhVar;
        oqh.e(ffh.class, ffhVar);
    }

    public static efh l() {
        return (efh) zzb.j();
    }

    public static efh m(ffh ffhVar) {
        nqh j = zzb.j();
        oqh oqhVar = j.a;
        if (!oqhVar.equals(ffhVar)) {
            if (!j.b.g()) {
                oqh oqhVar2 = (oqh) oqhVar.h(4, null);
                jsh.c.a(oqhVar2.getClass()).d(oqhVar2, j.b);
                j.b = oqhVar2;
            }
            oqh oqhVar3 = j.b;
            jsh.c.a(oqhVar3.getClass()).d(oqhVar3, ffhVar);
        }
        return (efh) j;
    }

    public static ffh n() {
        return zzb;
    }

    public static /* synthetic */ void o(ffh ffhVar, aih aihVar) {
        ffhVar.zze = aihVar;
        ffhVar.zzd |= 1;
    }

    public static /* synthetic */ void p(ffh ffhVar, boolean z) {
        ffhVar.zzd |= 2;
        ffhVar.zzf = z;
    }

    public static /* synthetic */ void q(ffh ffhVar, long j) {
        ffhVar.zzd |= 4;
        ffhVar.zzg = j;
    }

    public static /* synthetic */ void r(ffh ffhVar, int i) {
        ffhVar.zzd |= 64;
        ffhVar.zzk = i;
    }

    public static /* synthetic */ void s(ffh ffhVar, int i) {
        ffhVar.zzd |= 128;
        ffhVar.zzl = i;
    }

    public static /* synthetic */ void t(ffh ffhVar, int i) {
        ffhVar.zzd |= 1024;
        ffhVar.zzo = i;
    }

    public static /* synthetic */ void u(ffh ffhVar, boolean z) {
        ffhVar.zzd |= 2048;
        ffhVar.zzp = z;
    }

    public static /* synthetic */ void v(ffh ffhVar, int i) {
        ffhVar.zzd |= TLObject.FLAG_12;
        ffhVar.zzq = i;
    }

    public static /* synthetic */ void w(ffh ffhVar, int i) {
        ffhVar.zzd |= TLObject.FLAG_13;
        ffhVar.zzr = i;
    }

    public static /* synthetic */ void x(ffh ffhVar, boolean z) {
        ffhVar.zzd |= TLObject.FLAG_14;
        ffhVar.zzs = z;
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", ihh.n, "zzj", ceh.n, "zzk", "zzl", "zzm", "zzn", bbh.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new ffh();
        }
        if (i2 == 4) {
            return new efh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
