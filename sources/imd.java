// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class imd {
    public static final imd a;
    public static final /* synthetic */ imd[] b;

    static {
        imd imdVar = new imd("DEFAULT", 0);
        a = imdVar;
        b = new imd[]{imdVar, new imd("SIGNED", 1), new imd("FIXED", 2)};
    }

    public static imd[] values() {
        return (imd[]) b.clone();
    }
}
