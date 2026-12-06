// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class s0f implements f7f {
    public static final s0f b = new s0f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ s0f(byte b2) {
        this.a = b2;
    }

    @Override // f7f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return p0f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // f7f
    public final u9f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!p0f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (u9f) p0f.f(cls.asSubclass(p0f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
