// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oj {
    public static final oj a;
    public static final oj b;
    public static final /* synthetic */ oj[] c;

    static {
        oj ojVar = new oj("STARS", 0);
        a = ojVar;
        oj ojVar2 = new oj("TON", 1);
        b = ojVar2;
        c = new oj[]{ojVar, ojVar2};
    }

    public static oj valueOf(String str) {
        return (oj) Enum.valueOf(oj.class, str);
    }

    public static oj[] values() {
        return (oj[]) c.clone();
    }
}
