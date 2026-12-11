// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d1f implements r7f {
    public static final d1f b = new d1f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ d1f(byte b2) {
        this.a = b2;
    }

    @Override // r7f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return a1f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // r7f
    public final faf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!a1f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (faf) a1f.f(cls.asSubclass(a1f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
