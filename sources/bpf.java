// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bpf implements lqf {
    public static final bpf b = new bpf(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ bpf(byte b2) {
        this.a = b2;
    }

    @Override // lqf
    public final arf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (!dpf.class.isAssignableFrom(cls)) {
                    te6.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (arf) dpf.k(cls.asSubclass(dpf.class)).h(3, null);
                } catch (Exception e) {
                    nic.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // lqf
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return dpf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
