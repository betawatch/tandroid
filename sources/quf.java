// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class quf extends y5g {
    private static final quf zzb;
    private int zzd;
    private lxf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private x0g zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        quf qufVar = new quf();
        zzb = qufVar;
        y5g.e(quf.class, qufVar);
    }

    public static puf l() {
        return (puf) zzb.j();
    }

    public static puf m(quf qufVar) {
        x5g j = zzb.j();
        y5g y5gVar = j.a;
        if (!y5gVar.equals(qufVar)) {
            if (!j.b.g()) {
                y5g y5gVar2 = (y5g) y5gVar.h(4, null);
                t7g.c.a(y5gVar2.getClass()).c(y5gVar2, j.b);
                j.b = y5gVar2;
            }
            y5g y5gVar3 = j.b;
            t7g.c.a(y5gVar3.getClass()).c(y5gVar3, qufVar);
        }
        return (puf) j;
    }

    public static quf n() {
        return zzb;
    }

    public static /* synthetic */ void o(quf qufVar, lxf lxfVar) {
        qufVar.zze = lxfVar;
        qufVar.zzd |= 1;
    }

    public static /* synthetic */ void p(quf qufVar, boolean z) {
        qufVar.zzd |= 2;
        qufVar.zzf = z;
    }

    public static /* synthetic */ void q(quf qufVar, long j) {
        qufVar.zzd |= 4;
        qufVar.zzg = j;
    }

    public static /* synthetic */ void r(quf qufVar, int i) {
        qufVar.zzd |= 64;
        qufVar.zzk = i;
    }

    public static /* synthetic */ void s(quf qufVar, int i) {
        qufVar.zzd |= 128;
        qufVar.zzl = i;
    }

    public static /* synthetic */ void t(quf qufVar, int i) {
        qufVar.zzd |= 1024;
        qufVar.zzo = i;
    }

    public static /* synthetic */ void u(quf qufVar, boolean z) {
        qufVar.zzd |= 2048;
        qufVar.zzp = z;
    }

    public static /* synthetic */ void v(quf qufVar, int i) {
        qufVar.zzd |= TLObject.FLAG_12;
        qufVar.zzq = i;
    }

    public static /* synthetic */ void w(quf qufVar, int i) {
        qufVar.zzd |= TLObject.FLAG_13;
        qufVar.zzr = i;
    }

    public static /* synthetic */ void x(quf qufVar, boolean z) {
        qufVar.zzd |= TLObject.FLAG_14;
        qufVar.zzs = z;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", twf.n, "zzj", ntf.n, "zzk", "zzl", "zzm", "zzn", mqf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new quf();
        }
        if (i2 == 4) {
            return new puf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
