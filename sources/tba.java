// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tba {
    public static final tba a;
    public static final tba b;
    public static final /* synthetic */ tba[] c;

    static {
        tba tbaVar = new tba("LINE", 0);
        a = tbaVar;
        tba tbaVar2 = new tba("TAB", 1);
        b = tbaVar2;
        c = new tba[]{tbaVar, tbaVar2};
    }

    public static tba valueOf(String str) {
        return (tba) Enum.valueOf(tba.class, str);
    }

    public static tba[] values() {
        return (tba[]) c.clone();
    }
}
