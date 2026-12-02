// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class f19 {
    public static final f19 a;
    public static final /* synthetic */ f19[] b;

    static {
        f19 f19Var = new f19("DEFAULT", 0);
        a = f19Var;
        b = new f19[]{f19Var, new f19("SIGNED", 1), new f19("FIXED", 2)};
    }

    public static f19 valueOf(String str) {
        return (f19) Enum.valueOf(f19.class, str);
    }

    public static f19[] values() {
        return (f19[]) b.clone();
    }
}
