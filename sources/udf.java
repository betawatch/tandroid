// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class udf extends cpf {
    private static final udf zzb;
    private int zzd;
    private pgf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private bkf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        udf udfVar = new udf();
        zzb = udfVar;
        cpf.e(udf.class, udfVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static tdf m(udf udfVar) {
        bpf j = zzb.j();
        cpf cpfVar = j.a;
        if (!cpfVar.equals(udfVar)) {
            if (!j.b.g()) {
                cpf cpfVar2 = (cpf) cpfVar.h(4, null);
                xqf.c.a(cpfVar2.getClass()).c(cpfVar2, j.b);
                j.b = cpfVar2;
            }
            cpf cpfVar3 = j.b;
            xqf.c.a(cpfVar3.getClass()).c(cpfVar3, udfVar);
        }
        return (tdf) j;
    }

    public static udf n() {
        return zzb;
    }

    public static /* synthetic */ void o(udf udfVar, pgf pgfVar) {
        udfVar.zze = pgfVar;
        udfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(udf udfVar, boolean z) {
        udfVar.zzd |= 2;
        udfVar.zzf = z;
    }

    public static /* synthetic */ void q(udf udfVar, long j) {
        udfVar.zzd |= 4;
        udfVar.zzg = j;
    }

    public static /* synthetic */ void r(udf udfVar, int i) {
        udfVar.zzd |= 64;
        udfVar.zzk = i;
    }

    public static /* synthetic */ void s(udf udfVar, int i) {
        udfVar.zzd |= 128;
        udfVar.zzl = i;
    }

    public static /* synthetic */ void t(udf udfVar, int i) {
        udfVar.zzd |= 1024;
        udfVar.zzo = i;
    }

    public static /* synthetic */ void u(udf udfVar, boolean z) {
        udfVar.zzd |= 2048;
        udfVar.zzp = z;
    }

    public static /* synthetic */ void v(udf udfVar, int i) {
        udfVar.zzd |= TLObject.FLAG_12;
        udfVar.zzq = i;
    }

    public static /* synthetic */ void w(udf udfVar, int i) {
        udfVar.zzd |= TLObject.FLAG_13;
        udfVar.zzr = i;
    }

    public static /* synthetic */ void x(udf udfVar, boolean z) {
        udfVar.zzd |= TLObject.FLAG_14;
        udfVar.zzs = z;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", q9f.n, "zzj", mge.f, "zzk", "zzl", "zzm", "zzn", dk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new udf();
        }
        if (i2 == 4) {
            return new tdf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
