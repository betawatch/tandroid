// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class il {
    public static final il a;
    public static final il b;
    public static final /* synthetic */ il[] c;

    static {
        il ilVar = new il("STARS", 0);
        a = ilVar;
        il ilVar2 = new il("TON", 1);
        b = ilVar2;
        c = new il[]{ilVar, ilVar2};
    }

    public static il valueOf(String str) {
        return (il) Enum.valueOf(il.class, str);
    }

    public static il[] values() {
        return (il[]) c.clone();
    }
}
