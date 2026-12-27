// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i5e {
    public static final i5e a;
    public static final i5e b;
    public static final i5e c;
    public static final /* synthetic */ i5e[] d;

    static {
        i5e i5eVar = new i5e("TOP", 0);
        a = i5eVar;
        i5e i5eVar2 = new i5e("LEFT", 1);
        b = i5eVar2;
        i5e i5eVar3 = new i5e("BOTTOM", 2);
        c = i5eVar3;
        d = new i5e[]{i5eVar, i5eVar2, i5eVar3};
    }

    public static i5e valueOf(String str) {
        return (i5e) Enum.valueOf(i5e.class, str);
    }

    public static i5e[] values() {
        return (i5e[]) d.clone();
    }
}
