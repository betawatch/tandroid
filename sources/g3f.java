// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class g3f implements u9f {
    public static final g3f b = new g3f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ g3f(byte b2) {
        this.a = b2;
    }

    @Override // u9f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return d3f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // u9f
    public final icf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!d3f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (icf) d3f.f(cls.asSubclass(d3f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
