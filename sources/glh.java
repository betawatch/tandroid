// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class glh extends g4h {
    private static final glh zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        glh glhVar = new glh();
        zzb = glhVar;
        g4h.k(glh.class, glhVar);
    }

    public static /* synthetic */ void n(glh glhVar, String str) {
        glhVar.zzd |= 8;
        glhVar.zzh = str;
    }

    public static /* synthetic */ void o(glh glhVar, String str) {
        str.getClass();
        glhVar.zzd |= 2;
        glhVar.zzf = str;
    }

    public static /* synthetic */ void p(glh glhVar, int i) {
        glhVar.zzd |= 16;
        glhVar.zzi = i;
    }

    public static void q(glh glhVar, int i) {
        glhVar.zzg = fhg.c(i);
        glhVar.zzd |= 4;
    }

    public static /* synthetic */ void r(glh glhVar, int i) {
        glhVar.zzd |= 1;
        glhVar.zze = i;
    }

    public static nkh s() {
        return (nkh) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", btg.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new glh();
        }
        if (i2 == 4) {
            return new nkh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
