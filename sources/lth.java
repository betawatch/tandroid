// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lth implements yzh {
    public static final lth b = new lth(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ lth(byte b2) {
        this.a = b2;
    }

    @Override // yzh
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return ith.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // yzh
    public final n2i zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!ith.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (n2i) ith.f(cls.asSubclass(ith.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
