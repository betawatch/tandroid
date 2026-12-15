// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mzd {
    public static final mzd a;
    public static final /* synthetic */ mzd[] b;

    static {
        mzd mzdVar = new mzd("DEFAULT", 0);
        a = mzdVar;
        b = new mzd[]{mzdVar, new mzd("SIGNED", 1), new mzd("FIXED", 2)};
    }

    public static mzd[] values() {
        return (mzd[]) b.clone();
    }
}
