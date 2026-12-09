// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m1f implements a8f {
    public static final m1f b = new m1f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ m1f(byte b2) {
        this.a = b2;
    }

    @Override // a8f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return j1f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // a8f
    public final oaf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!j1f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (oaf) j1f.f(cls.asSubclass(j1f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
