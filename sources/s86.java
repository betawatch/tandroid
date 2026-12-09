// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s86 {
    public static final s86 a;
    public static final s86 b;
    public static final s86 c;
    public static final s86 d;
    public static final s86 e;
    public static final /* synthetic */ s86[] f;

    static {
        s86 s86Var = new s86("DESTROYED", 0);
        a = s86Var;
        s86 s86Var2 = new s86("INITIALIZED", 1);
        b = s86Var2;
        s86 s86Var3 = new s86("CREATED", 2);
        c = s86Var3;
        s86 s86Var4 = new s86("STARTED", 3);
        d = s86Var4;
        s86 s86Var5 = new s86("RESUMED", 4);
        e = s86Var5;
        f = new s86[]{s86Var, s86Var2, s86Var3, s86Var4, s86Var5};
    }

    public static s86 valueOf(String str) {
        return (s86) Enum.valueOf(s86.class, str);
    }

    public static s86[] values() {
        return (s86[]) f.clone();
    }
}
