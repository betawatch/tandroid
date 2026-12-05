// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class o0f implements b7f {
    public static final o0f b = new o0f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ o0f(byte b2) {
        this.a = b2;
    }

    @Override // b7f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return l0f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // b7f
    public final p9f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!l0f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (p9f) l0f.f(cls.asSubclass(l0f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
