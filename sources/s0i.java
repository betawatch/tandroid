// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s0i implements f7i {
    public static final s0i b = new s0i(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ s0i(byte b2) {
        this.a = b2;
    }

    @Override // f7i
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return p0i.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // f7i
    public final v9i zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!p0i.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (v9i) p0i.f(cls.asSubclass(p0i.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
