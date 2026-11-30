// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eve implements r1f {
    public static final eve b = new eve(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ eve(byte b2) {
        this.a = b2;
    }

    @Override // r1f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return bve.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // r1f
    public final g4f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!bve.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (g4f) bve.f(cls.asSubclass(bve.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
