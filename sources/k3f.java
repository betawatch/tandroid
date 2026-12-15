// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k3f implements y9f {
    public static final k3f b = new k3f(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ k3f(byte b2) {
        this.a = b2;
    }

    @Override // y9f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return h3f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // y9f
    public final mcf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!h3f.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (mcf) h3f.f(cls.asSubclass(h3f.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
