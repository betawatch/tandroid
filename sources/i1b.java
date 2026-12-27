// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i1b {
    public static final i1b a;
    public static final i1b b;
    public static final /* synthetic */ i1b[] c;

    static {
        i1b i1bVar = new i1b("GENERAL", 0);
        a = i1bVar;
        i1b i1bVar2 = new i1b("FALLBACK", 1);
        b = i1bVar2;
        c = new i1b[]{i1bVar, i1bVar2};
    }

    public static i1b valueOf(String str) {
        return (i1b) Enum.valueOf(i1b.class, str);
    }

    public static i1b[] values() {
        return (i1b[]) c.clone();
    }
}
