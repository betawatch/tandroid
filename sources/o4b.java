// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o4b {
    public static final o4b a;
    public static final o4b b;
    public static final /* synthetic */ o4b[] c;

    static {
        o4b o4bVar = new o4b("ICON", 0);
        a = o4bVar;
        o4b o4bVar2 = new o4b("TEXT", 1);
        b = o4bVar2;
        c = new o4b[]{o4bVar, o4bVar2};
    }

    public static o4b valueOf(String str) {
        return (o4b) Enum.valueOf(o4b.class, str);
    }

    public static o4b[] values() {
        return (o4b[]) c.clone();
    }
}
