// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rw5 {
    public static final rw5 a;
    public static final rw5 b;
    public static final /* synthetic */ rw5[] c;

    static {
        rw5 rw5Var = new rw5("BACK", 0);
        a = rw5Var;
        rw5 rw5Var2 = new rw5("MENU", 1);
        b = rw5Var2;
        c = new rw5[]{rw5Var, rw5Var2};
    }

    public static rw5 valueOf(String str) {
        return (rw5) Enum.valueOf(rw5.class, str);
    }

    public static rw5[] values() {
        return (rw5[]) c.clone();
    }
}
