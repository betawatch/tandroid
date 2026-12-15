// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q3a {
    public static final q3a a;
    public static final q3a b;
    public static final /* synthetic */ q3a[] c;

    static {
        q3a q3aVar = new q3a("LINE", 0);
        a = q3aVar;
        q3a q3aVar2 = new q3a("TAB", 1);
        b = q3aVar2;
        c = new q3a[]{q3aVar, q3aVar2};
    }

    public static q3a valueOf(String str) {
        return (q3a) Enum.valueOf(q3a.class, str);
    }

    public static q3a[] values() {
        return (q3a[]) c.clone();
    }
}
