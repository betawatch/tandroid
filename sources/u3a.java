// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u3a {
    public static final u3a a;
    public static final u3a b;
    public static final /* synthetic */ u3a[] c;

    static {
        u3a u3aVar = new u3a("LINE", 0);
        a = u3aVar;
        u3a u3aVar2 = new u3a("TAB", 1);
        b = u3aVar2;
        c = new u3a[]{u3aVar, u3aVar2};
    }

    public static u3a valueOf(String str) {
        return (u3a) Enum.valueOf(u3a.class, str);
    }

    public static u3a[] values() {
        return (u3a[]) c.clone();
    }
}
