// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jsd {
    public static final jsd a;
    public static final /* synthetic */ jsd[] b;

    static {
        jsd jsdVar = new jsd("DEFAULT", 0);
        a = jsdVar;
        b = new jsd[]{jsdVar, new jsd("SIGNED", 1), new jsd("FIXED", 2)};
    }

    public static jsd[] values() {
        return (jsd[]) b.clone();
    }
}
