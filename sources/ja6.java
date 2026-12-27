// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ja6 {
    public static final ja6 a;
    public static final ja6 b;
    public static final ja6 c;
    public static final ja6 d;
    public static final /* synthetic */ ja6[] e;

    static {
        ja6 ja6Var = new ja6("STATE_FULLY_HIDDEN", 0);
        a = ja6Var;
        ja6 ja6Var2 = new ja6("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = ja6Var2;
        ja6 ja6Var3 = new ja6("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = ja6Var3;
        ja6 ja6Var4 = new ja6("STATE_FULLY_VISIBLE", 3);
        d = ja6Var4;
        e = new ja6[]{ja6Var, ja6Var2, ja6Var3, ja6Var4};
    }

    public static ja6 valueOf(String str) {
        return (ja6) Enum.valueOf(ja6.class, str);
    }

    public static ja6[] values() {
        return (ja6[]) e.clone();
    }
}
