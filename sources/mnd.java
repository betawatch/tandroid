// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mnd {
    public static final mnd a;
    public static final /* synthetic */ mnd[] b;

    static {
        mnd mndVar = new mnd("DEFAULT", 0);
        a = mndVar;
        b = new mnd[]{mndVar, new mnd("SIGNED", 1), new mnd("FIXED", 2)};
    }

    public static mnd[] values() {
        return (mnd[]) b.clone();
    }
}
