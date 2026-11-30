// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
