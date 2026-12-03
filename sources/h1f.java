// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h1f extends lde {
    private static final h1f zzb;
    private int zzd;
    private nue zze;
    private long zzf;

    static {
        h1f h1fVar = new h1f();
        zzb = h1fVar;
        lde.k(h1f.class, h1fVar);
    }

    public static /* synthetic */ void n(h1f h1fVar, nue nueVar) {
        h1fVar.zze = nueVar;
        h1fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(h1f h1fVar, long j) {
        h1fVar.zzd |= 2;
        h1fVar.zzf = j;
    }

    public static w0f p() {
        return (w0f) zzb.f();
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new h1f();
        }
        if (i2 == 4) {
            return new w0f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
