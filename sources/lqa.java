// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lqa {
    public static final lqa a;
    public static final lqa b;
    public static final /* synthetic */ lqa[] c;

    static {
        lqa lqaVar = new lqa("ICON", 0);
        a = lqaVar;
        lqa lqaVar2 = new lqa("TEXT", 1);
        b = lqaVar2;
        c = new lqa[]{lqaVar, lqaVar2};
    }

    public static lqa valueOf(String str) {
        return (lqa) Enum.valueOf(lqa.class, str);
    }

    public static lqa[] values() {
        return (lqa[]) c.clone();
    }
}
