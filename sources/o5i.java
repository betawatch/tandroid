// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o5i extends vgi {
    private static final o5i zzb;
    private int zzd;
    private j8i zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ubi zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        o5i o5iVar = new o5i();
        zzb = o5iVar;
        vgi.e(o5i.class, o5iVar);
    }

    public static n5i l() {
        return (n5i) zzb.j();
    }

    public static n5i m(o5i o5iVar) {
        ugi j = zzb.j();
        vgi vgiVar = j.a;
        if (!vgiVar.equals(o5iVar)) {
            if (!j.b.g()) {
                vgi vgiVar2 = (vgi) vgiVar.h(4, null);
                qii.c.a(vgiVar2.getClass()).c(vgiVar2, j.b);
                j.b = vgiVar2;
            }
            vgi vgiVar3 = j.b;
            qii.c.a(vgiVar3.getClass()).c(vgiVar3, o5iVar);
        }
        return (n5i) j;
    }

    public static o5i n() {
        return zzb;
    }

    public static /* synthetic */ void o(o5i o5iVar, j8i j8iVar) {
        o5iVar.zze = j8iVar;
        o5iVar.zzd |= 1;
    }

    public static /* synthetic */ void p(o5i o5iVar, boolean z) {
        o5iVar.zzd |= 2;
        o5iVar.zzf = z;
    }

    public static /* synthetic */ void q(o5i o5iVar, long j) {
        o5iVar.zzd |= 4;
        o5iVar.zzg = j;
    }

    public static /* synthetic */ void r(o5i o5iVar, int i) {
        o5iVar.zzd |= 64;
        o5iVar.zzk = i;
    }

    public static /* synthetic */ void s(o5i o5iVar, int i) {
        o5iVar.zzd |= 128;
        o5iVar.zzl = i;
    }

    public static /* synthetic */ void t(o5i o5iVar, int i) {
        o5iVar.zzd |= 1024;
        o5iVar.zzo = i;
    }

    public static /* synthetic */ void u(o5i o5iVar, boolean z) {
        o5iVar.zzd |= 2048;
        o5iVar.zzp = z;
    }

    public static /* synthetic */ void v(o5i o5iVar, int i) {
        o5iVar.zzd |= TLObject.FLAG_12;
        o5iVar.zzq = i;
    }

    public static /* synthetic */ void w(o5i o5iVar, int i) {
        o5iVar.zzd |= TLObject.FLAG_13;
        o5iVar.zzr = i;
    }

    public static /* synthetic */ void x(o5i o5iVar, boolean z) {
        o5iVar.zzd |= TLObject.FLAG_14;
        o5iVar.zzs = z;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", q7i.n, "zzj", k4i.n, "zzk", "zzl", "zzm", "zzn", k1i.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new o5i();
        }
        if (i2 == 4) {
            return new n5i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
