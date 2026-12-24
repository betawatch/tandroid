// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q5a {
    public static final q5a a;
    public static final q5a b;
    public static final /* synthetic */ q5a[] c;

    static {
        q5a q5aVar = new q5a("LINE", 0);
        a = q5aVar;
        q5a q5aVar2 = new q5a("TAB", 1);
        b = q5aVar2;
        c = new q5a[]{q5aVar, q5aVar2};
    }

    public static q5a valueOf(String str) {
        return (q5a) Enum.valueOf(q5a.class, str);
    }

    public static q5a[] values() {
        return (q5a[]) c.clone();
    }
}
