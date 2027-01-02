// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rri implements bti {
    public static final rri b = new rri(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ rri(byte b2) {
        this.a = b2;
    }

    @Override // bti
    public final qti zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!tri.class.isAssignableFrom(cls)) {
                    ld6.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (qti) tri.k(cls.asSubclass(tri.class)).h(3, null);
                } catch (Exception e) {
                    o7f.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // bti
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return tri.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
