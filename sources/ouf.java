// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ouf {
    public static final ouf a;
    public static final /* synthetic */ ouf[] b;

    static {
        ouf oufVar = new ouf("DEFAULT", 0);
        a = oufVar;
        b = new ouf[]{oufVar, new ouf("SIGNED", 1), new ouf("FIXED", 2)};
    }

    public static ouf[] values() {
        return (ouf[]) b.clone();
    }
}
