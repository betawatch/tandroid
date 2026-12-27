// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
