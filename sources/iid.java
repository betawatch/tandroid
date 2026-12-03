// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iid {
    public static final iid a;
    public static final /* synthetic */ iid[] b;

    static {
        iid iidVar = new iid("DEFAULT", 0);
        a = iidVar;
        b = new iid[]{iidVar, new iid("SIGNED", 1), new iid("FIXED", 2)};
    }

    public static iid[] values() {
        return (iid[]) b.clone();
    }
}
