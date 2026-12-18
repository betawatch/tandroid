// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fxd {
    public static final fxd a;
    public static final /* synthetic */ fxd[] b;

    static {
        fxd fxdVar = new fxd("DEFAULT", 0);
        a = fxdVar;
        b = new fxd[]{fxdVar, new fxd("SIGNED", 1), new fxd("FIXED", 2)};
    }

    public static fxd[] values() {
        return (fxd[]) b.clone();
    }
}
