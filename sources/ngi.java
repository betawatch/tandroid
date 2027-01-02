// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ngi extends tri {
    private static final ngi zzb;
    private int zzd;
    private iji zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private tmi zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ngi ngiVar = new ngi();
        zzb = ngiVar;
        tri.e(ngi.class, ngiVar);
    }

    public static mgi l() {
        return (mgi) zzb.j();
    }

    public static mgi m(ngi ngiVar) {
        sri j = zzb.j();
        tri triVar = j.a;
        if (!triVar.equals(ngiVar)) {
            if (!j.b.g()) {
                tri triVar2 = (tri) triVar.h(4, null);
                oti.c.a(triVar2.getClass()).d(triVar2, j.b);
                j.b = triVar2;
            }
            tri triVar3 = j.b;
            oti.c.a(triVar3.getClass()).d(triVar3, ngiVar);
        }
        return (mgi) j;
    }

    public static ngi n() {
        return zzb;
    }

    public static /* synthetic */ void o(ngi ngiVar, iji ijiVar) {
        ngiVar.zze = ijiVar;
        ngiVar.zzd |= 1;
    }

    public static /* synthetic */ void p(ngi ngiVar, boolean z) {
        ngiVar.zzd |= 2;
        ngiVar.zzf = z;
    }

    public static /* synthetic */ void q(ngi ngiVar, long j) {
        ngiVar.zzd |= 4;
        ngiVar.zzg = j;
    }

    public static /* synthetic */ void r(ngi ngiVar, int i) {
        ngiVar.zzd |= 64;
        ngiVar.zzk = i;
    }

    public static /* synthetic */ void s(ngi ngiVar, int i) {
        ngiVar.zzd |= 128;
        ngiVar.zzl = i;
    }

    public static /* synthetic */ void t(ngi ngiVar, int i) {
        ngiVar.zzd |= 1024;
        ngiVar.zzo = i;
    }

    public static /* synthetic */ void u(ngi ngiVar, boolean z) {
        ngiVar.zzd |= 2048;
        ngiVar.zzp = z;
    }

    public static /* synthetic */ void v(ngi ngiVar, int i) {
        ngiVar.zzd |= TLObject.FLAG_12;
        ngiVar.zzq = i;
    }

    public static /* synthetic */ void w(ngi ngiVar, int i) {
        ngiVar.zzd |= TLObject.FLAG_13;
        ngiVar.zzr = i;
    }

    public static /* synthetic */ void x(ngi ngiVar, boolean z) {
        ngiVar.zzd |= TLObject.FLAG_14;
        ngiVar.zzs = z;
    }

    @Override // tri
    public final Object h(int i, tri triVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qti(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", qii.n, "zzj", kfi.h, "zzk", "zzl", "zzm", "zzn", kci.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new ngi();
        }
        if (i2 == 4) {
            return new mgi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
