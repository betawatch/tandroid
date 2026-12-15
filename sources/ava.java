// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ava {
    public static final ava a;
    public static final ava b;
    public static final /* synthetic */ ava[] c;

    static {
        ava avaVar = new ava("GLASS", 0);
        a = avaVar;
        ava avaVar2 = new ava("ACCENT", 1);
        b = avaVar2;
        c = new ava[]{avaVar, avaVar2};
    }

    public static ava valueOf(String str) {
        return (ava) Enum.valueOf(ava.class, str);
    }

    public static ava[] values() {
        return (ava[]) c.clone();
    }
}
