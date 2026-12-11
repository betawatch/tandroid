// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g2f extends rfe {
    private static final g2f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private yye zzg;
    private kze zzh;

    static {
        g2f g2fVar = new g2f();
        zzb = g2fVar;
        rfe.k(g2f.class, g2fVar);
    }

    public static /* synthetic */ void n(g2f g2fVar, sue sueVar) {
        g2fVar.zzf = sueVar;
        g2fVar.zze = 2;
    }

    public static /* synthetic */ void o(g2f g2fVar, sve sveVar) {
        g2fVar.zzf = sveVar;
        g2fVar.zze = 3;
    }

    public static /* synthetic */ void p(g2f g2fVar, ixe ixeVar) {
        ixeVar.getClass();
        g2fVar.zzf = ixeVar;
        g2fVar.zze = 7;
    }

    public static /* synthetic */ void q(g2f g2fVar, yye yyeVar) {
        yyeVar.getClass();
        g2fVar.zzg = yyeVar;
        g2fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(g2f g2fVar, m3f m3fVar) {
        g2fVar.zzf = m3fVar;
        g2fVar.zze = 8;
    }

    public static /* synthetic */ void s(g2f g2fVar, b4f b4fVar) {
        g2fVar.zzf = b4fVar;
        g2fVar.zze = 4;
    }

    public static y1f t() {
        return (y1f) zzb.f();
    }

    @Override // rfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ioe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", sue.class, sve.class, b4f.class, iye.class, "zzh", ixe.class, m3f.class});
        }
        if (i2 == 3) {
            return new g2f();
        }
        if (i2 == 4) {
            return new y1f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
