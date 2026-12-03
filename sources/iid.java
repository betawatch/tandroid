// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
