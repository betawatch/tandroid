// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kzg implements y5h {
    public static final kzg b = new kzg(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ kzg(byte b2) {
        this.a = b2;
    }

    @Override // y5h
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return hzg.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // y5h
    public final m8h zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!hzg.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (m8h) hzg.f(cls.asSubclass(hzg.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
