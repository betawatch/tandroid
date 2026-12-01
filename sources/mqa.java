// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mqa {
    public static final mqa a;
    public static final mqa b;
    public static final /* synthetic */ mqa[] c;

    static {
        mqa mqaVar = new mqa("GLASS", 0);
        a = mqaVar;
        mqa mqaVar2 = new mqa("ACCENT", 1);
        b = mqaVar2;
        c = new mqa[]{mqaVar, mqaVar2};
    }

    public static mqa valueOf(String str) {
        return (mqa) Enum.valueOf(mqa.class, str);
    }

    public static mqa[] values() {
        return (mqa[]) c.clone();
    }
}
