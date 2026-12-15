// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r96 {
    public static final r96 a;
    public static final r96 b;
    public static final r96 c;
    public static final r96 d;
    public static final r96 e;
    public static final /* synthetic */ r96[] f;

    static {
        r96 r96Var = new r96("DESTROYED", 0);
        a = r96Var;
        r96 r96Var2 = new r96("INITIALIZED", 1);
        b = r96Var2;
        r96 r96Var3 = new r96("CREATED", 2);
        c = r96Var3;
        r96 r96Var4 = new r96("STARTED", 3);
        d = r96Var4;
        r96 r96Var5 = new r96("RESUMED", 4);
        e = r96Var5;
        f = new r96[]{r96Var, r96Var2, r96Var3, r96Var4, r96Var5};
    }

    public static r96 valueOf(String str) {
        return (r96) Enum.valueOf(r96.class, str);
    }

    public static r96[] values() {
        return (r96[]) f.clone();
    }
}
