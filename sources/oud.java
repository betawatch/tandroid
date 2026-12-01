// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class oud {
    public static final oud a;
    public static final /* synthetic */ oud[] b;

    static {
        oud oudVar = new oud("DEFAULT", 0);
        a = oudVar;
        b = new oud[]{oudVar, new oud("SIGNED", 1), new oud("FIXED", 2)};
    }

    public static oud[] values() {
        return (oud[]) b.clone();
    }
}
