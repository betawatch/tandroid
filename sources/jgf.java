// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jgf extends rrf {
    private static final jgf zzb;
    private int zzd;
    private ejf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private qmf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        jgf jgfVar = new jgf();
        zzb = jgfVar;
        rrf.e(jgf.class, jgfVar);
    }

    public static igf l() {
        return (igf) zzb.j();
    }

    public static igf m(jgf jgfVar) {
        qrf j = zzb.j();
        rrf rrfVar = j.a;
        if (!rrfVar.equals(jgfVar)) {
            if (!j.b.g()) {
                rrf rrfVar2 = (rrf) rrfVar.h(4, null);
                mtf.c.a(rrfVar2.getClass()).c(rrfVar2, j.b);
                j.b = rrfVar2;
            }
            rrf rrfVar3 = j.b;
            mtf.c.a(rrfVar3.getClass()).c(rrfVar3, jgfVar);
        }
        return (igf) j;
    }

    public static jgf n() {
        return zzb;
    }

    public static /* synthetic */ void o(jgf jgfVar, ejf ejfVar) {
        jgfVar.zze = ejfVar;
        jgfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(jgf jgfVar, boolean z) {
        jgfVar.zzd |= 2;
        jgfVar.zzf = z;
    }

    public static /* synthetic */ void q(jgf jgfVar, long j) {
        jgfVar.zzd |= 4;
        jgfVar.zzg = j;
    }

    public static /* synthetic */ void r(jgf jgfVar, int i) {
        jgfVar.zzd |= 64;
        jgfVar.zzk = i;
    }

    public static /* synthetic */ void s(jgf jgfVar, int i) {
        jgfVar.zzd |= 128;
        jgfVar.zzl = i;
    }

    public static /* synthetic */ void t(jgf jgfVar, int i) {
        jgfVar.zzd |= 1024;
        jgfVar.zzo = i;
    }

    public static /* synthetic */ void u(jgf jgfVar, boolean z) {
        jgfVar.zzd |= 2048;
        jgfVar.zzp = z;
    }

    public static /* synthetic */ void v(jgf jgfVar, int i) {
        jgfVar.zzd |= TLObject.FLAG_12;
        jgfVar.zzq = i;
    }

    public static /* synthetic */ void w(jgf jgfVar, int i) {
        jgfVar.zzd |= TLObject.FLAG_13;
        jgfVar.zzr = i;
    }

    public static /* synthetic */ void x(jgf jgfVar, boolean z) {
        jgfVar.zzd |= TLObject.FLAG_14;
        jgfVar.zzs = z;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", fcf.n, "zzj", aje.f, "zzk", "zzl", "zzm", "zzn", il7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new jgf();
        }
        if (i2 == 4) {
            return new igf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
