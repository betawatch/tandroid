// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mtf extends v4g {
    private static final mtf zzb;
    private int zzd;
    private hwf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private uzf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        mtf mtfVar = new mtf();
        zzb = mtfVar;
        v4g.e(mtf.class, mtfVar);
    }

    public static ltf l() {
        return (ltf) zzb.j();
    }

    public static ltf m(mtf mtfVar) {
        u4g j = zzb.j();
        v4g v4gVar = j.a;
        if (!v4gVar.equals(mtfVar)) {
            if (!j.b.g()) {
                v4g v4gVar2 = (v4g) v4gVar.h(4, null);
                q6g.c.a(v4gVar2.getClass()).c(v4gVar2, j.b);
                j.b = v4gVar2;
            }
            v4g v4gVar3 = j.b;
            q6g.c.a(v4gVar3.getClass()).c(v4gVar3, mtfVar);
        }
        return (ltf) j;
    }

    public static mtf n() {
        return zzb;
    }

    public static /* synthetic */ void o(mtf mtfVar, hwf hwfVar) {
        mtfVar.zze = hwfVar;
        mtfVar.zzd |= 1;
    }

    public static /* synthetic */ void p(mtf mtfVar, boolean z) {
        mtfVar.zzd |= 2;
        mtfVar.zzf = z;
    }

    public static /* synthetic */ void q(mtf mtfVar, long j) {
        mtfVar.zzd |= 4;
        mtfVar.zzg = j;
    }

    public static /* synthetic */ void r(mtf mtfVar, int i) {
        mtfVar.zzd |= 64;
        mtfVar.zzk = i;
    }

    public static /* synthetic */ void s(mtf mtfVar, int i) {
        mtfVar.zzd |= 128;
        mtfVar.zzl = i;
    }

    public static /* synthetic */ void t(mtf mtfVar, int i) {
        mtfVar.zzd |= 1024;
        mtfVar.zzo = i;
    }

    public static /* synthetic */ void u(mtf mtfVar, boolean z) {
        mtfVar.zzd |= 2048;
        mtfVar.zzp = z;
    }

    public static /* synthetic */ void v(mtf mtfVar, int i) {
        mtfVar.zzd |= TLObject.FLAG_12;
        mtfVar.zzq = i;
    }

    public static /* synthetic */ void w(mtf mtfVar, int i) {
        mtfVar.zzd |= TLObject.FLAG_13;
        mtfVar.zzr = i;
    }

    public static /* synthetic */ void x(mtf mtfVar, boolean z) {
        mtfVar.zzd |= TLObject.FLAG_14;
        mtfVar.zzs = z;
    }

    @Override // v4g
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new s6g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", pvf.n, "zzj", jsf.n, "zzk", "zzl", "zzm", "zzn", ipf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new mtf();
        }
        if (i2 == 4) {
            return new ltf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
