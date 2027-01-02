// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pv4 implements b57 {
    public static final pv4 b = new pv4(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ pv4(byte b2) {
        this.a = b2;
    }

    @Override // b57
    public final h49 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!sv4.class.isAssignableFrom(cls)) {
                    ld6.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (h49) sv4.d(cls.asSubclass(sv4.class)).c(3);
                } catch (Exception e) {
                    o7f.g("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // b57
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return sv4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
