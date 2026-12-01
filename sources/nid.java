// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nid {
    public static final nid a;
    public static final /* synthetic */ nid[] b;

    static {
        nid nidVar = new nid("DEFAULT", 0);
        a = nidVar;
        b = new nid[]{nidVar, new nid("SIGNED", 1), new nid("FIXED", 2)};
    }

    public static nid[] values() {
        return (nid[]) b.clone();
    }
}
