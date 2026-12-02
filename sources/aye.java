// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class aye implements n4f {
    public static final aye b = new aye(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ aye(byte b2) {
        this.a = b2;
    }

    @Override // n4f
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return xxe.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // n4f
    public final b7f zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!xxe.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
                }
                try {
                    return (b7f) xxe.f(cls.asSubclass(xxe.class)).d(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
