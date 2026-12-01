// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oid {
    public static final oid a;
    public static final /* synthetic */ oid[] b;

    static {
        oid oidVar = new oid("DEFAULT", 0);
        a = oidVar;
        b = new oid[]{oidVar, new oid("SIGNED", 1), new oid("FIXED", 2)};
    }

    public static oid[] values() {
        return (oid[]) b.clone();
    }
}
