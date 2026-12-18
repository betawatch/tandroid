// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jyd {
    public static final jyd a;
    public static final /* synthetic */ jyd[] b;

    static {
        jyd jydVar = new jyd("DEFAULT", 0);
        a = jydVar;
        b = new jyd[]{jydVar, new jyd("SIGNED", 1), new jyd("FIXED", 2)};
    }

    public static jyd[] values() {
        return (jyd[]) b.clone();
    }
}
