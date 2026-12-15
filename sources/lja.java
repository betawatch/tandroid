// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lja {
    public static final lja a;
    public static final lja b;
    public static final /* synthetic */ lja[] c;

    static {
        lja ljaVar = new lja("CRASHLYTICS", 0);
        a = ljaVar;
        lja ljaVar2 = new lja("PERFORMANCE", 1);
        b = ljaVar2;
        c = new lja[]{ljaVar, ljaVar2, new lja("MATT_SAYS_HI", 2)};
    }

    public static lja valueOf(String str) {
        return (lja) Enum.valueOf(lja.class, str);
    }

    public static lja[] values() {
        return (lja[]) c.clone();
    }
}
