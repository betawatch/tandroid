// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hce extends vye {
    private static final hce zzf;
    private static volatile l7f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        hce hceVar = new hce();
        zzf = hceVar;
        vye.g(hce.class, hceVar);
    }

    public static gce k() {
        return (gce) ((rye) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, l7f] */
    @Override // vye
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new hce();
            case 2:
                return new gce(zzf);
            case 3:
                return new a8f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l7f l7fVar2 = zzg;
                if (l7fVar2 != null) {
                    return l7fVar2;
                }
                synchronized (hce.class) {
                    l7f l7fVar3 = zzg;
                    l7fVar = l7fVar3;
                    if (l7fVar3 == null) {
                        ?? qyeVar = new qye();
                        zzg = qyeVar;
                        l7fVar = qyeVar;
                    }
                }
                return l7fVar;
            case 6:
                return (byte) 1;
            default:
                h7d.b();
            case 7:
                return null;
        }
    }

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
