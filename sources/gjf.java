// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gjf extends puf {
    private static final gjf zzb;
    private int zzd;
    private bmf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private npf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        gjf gjfVar = new gjf();
        zzb = gjfVar;
        puf.e(gjf.class, gjfVar);
    }

    public static fjf l() {
        return (fjf) zzb.j();
    }

    public static fjf m(gjf gjfVar) {
        ouf j = zzb.j();
        puf pufVar = j.a;
        if (!pufVar.equals(gjfVar)) {
            if (!j.b.g()) {
                puf pufVar2 = (puf) pufVar.h(4, null);
                kwf.c.a(pufVar2.getClass()).c(pufVar2, j.b);
                j.b = pufVar2;
            }
            puf pufVar3 = j.b;
            kwf.c.a(pufVar3.getClass()).c(pufVar3, gjfVar);
        }
        return (fjf) j;
    }

    public static gjf n() {
        return zzb;
    }

    public static /* synthetic */ void o(gjf gjfVar, bmf bmfVar) {
        gjfVar.zze = bmfVar;
        gjfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(gjf gjfVar, boolean z) {
        gjfVar.zzd |= 2;
        gjfVar.zzf = z;
    }

    public static /* synthetic */ void q(gjf gjfVar, long j) {
        gjfVar.zzd |= 4;
        gjfVar.zzg = j;
    }

    public static /* synthetic */ void r(gjf gjfVar, int i) {
        gjfVar.zzd |= 64;
        gjfVar.zzk = i;
    }

    public static /* synthetic */ void s(gjf gjfVar, int i) {
        gjfVar.zzd |= 128;
        gjfVar.zzl = i;
    }

    public static /* synthetic */ void t(gjf gjfVar, int i) {
        gjfVar.zzd |= 1024;
        gjfVar.zzo = i;
    }

    public static /* synthetic */ void u(gjf gjfVar, boolean z) {
        gjfVar.zzd |= 2048;
        gjfVar.zzp = z;
    }

    public static /* synthetic */ void v(gjf gjfVar, int i) {
        gjfVar.zzd |= TLObject.FLAG_12;
        gjfVar.zzq = i;
    }

    public static /* synthetic */ void w(gjf gjfVar, int i) {
        gjfVar.zzd |= TLObject.FLAG_13;
        gjfVar.zzr = i;
    }

    public static /* synthetic */ void x(gjf gjfVar, boolean z) {
        gjfVar.zzd |= TLObject.FLAG_14;
        gjfVar.zzs = z;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", cff.n, "zzj", yle.f, "zzk", "zzl", "zzm", "zzn", kn7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new gjf();
        }
        if (i2 == 4) {
            return new fjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
