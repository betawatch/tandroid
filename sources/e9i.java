// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e9i extends pki {
    private static final e9i zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        e9i e9iVar = new e9i();
        zzb = e9iVar;
        pki.e(e9i.class, e9iVar);
    }

    public static b9i l() {
        return (b9i) zzb.j();
    }

    public static /* synthetic */ void m(e9i e9iVar, String str) {
        str.getClass();
        e9iVar.zzd |= 1;
        e9iVar.zze = str;
    }

    public static /* synthetic */ void n(e9i e9iVar, String str) {
        str.getClass();
        e9iVar.zzd |= 2;
        e9iVar.zzf = str;
    }

    @Override // pki
    public final Object h(int i, pki pkiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new e9i();
        }
        if (i2 == 4) {
            return new b9i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
