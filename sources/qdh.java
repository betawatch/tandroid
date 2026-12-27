// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qdh extends zoh {
    private static final qdh zzb;
    private int zzd;
    private mgh zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private xjh zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        qdh qdhVar = new qdh();
        zzb = qdhVar;
        zoh.e(qdh.class, qdhVar);
    }

    public static pdh l() {
        return (pdh) zzb.j();
    }

    public static pdh m(qdh qdhVar) {
        yoh j = zzb.j();
        zoh zohVar = j.a;
        if (!zohVar.equals(qdhVar)) {
            if (!j.b.g()) {
                zoh zohVar2 = (zoh) zohVar.h(4, null);
                uqh.c.a(zohVar2.getClass()).d(zohVar2, j.b);
                j.b = zohVar2;
            }
            zoh zohVar3 = j.b;
            uqh.c.a(zohVar3.getClass()).d(zohVar3, qdhVar);
        }
        return (pdh) j;
    }

    public static qdh n() {
        return zzb;
    }

    public static /* synthetic */ void o(qdh qdhVar, mgh mghVar) {
        qdhVar.zze = mghVar;
        qdhVar.zzd |= 1;
    }

    public static /* synthetic */ void p(qdh qdhVar, boolean z) {
        qdhVar.zzd |= 2;
        qdhVar.zzf = z;
    }

    public static /* synthetic */ void q(qdh qdhVar, long j) {
        qdhVar.zzd |= 4;
        qdhVar.zzg = j;
    }

    public static /* synthetic */ void r(qdh qdhVar, int i) {
        qdhVar.zzd |= 64;
        qdhVar.zzk = i;
    }

    public static /* synthetic */ void s(qdh qdhVar, int i) {
        qdhVar.zzd |= 128;
        qdhVar.zzl = i;
    }

    public static /* synthetic */ void t(qdh qdhVar, int i) {
        qdhVar.zzd |= 1024;
        qdhVar.zzo = i;
    }

    public static /* synthetic */ void u(qdh qdhVar, boolean z) {
        qdhVar.zzd |= 2048;
        qdhVar.zzp = z;
    }

    public static /* synthetic */ void v(qdh qdhVar, int i) {
        qdhVar.zzd |= TLObject.FLAG_12;
        qdhVar.zzq = i;
    }

    public static /* synthetic */ void w(qdh qdhVar, int i) {
        qdhVar.zzd |= TLObject.FLAG_13;
        qdhVar.zzr = i;
    }

    public static /* synthetic */ void x(qdh qdhVar, boolean z) {
        qdhVar.zzd |= TLObject.FLAG_14;
        qdhVar.zzs = z;
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", tfh.n, "zzj", nch.n, "zzk", "zzl", "zzm", "zzn", m9h.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new qdh();
        }
        if (i2 == 4) {
            return new pdh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
