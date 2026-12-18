// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a3b {
    public static final a3b a;
    public static final a3b b;
    public static final /* synthetic */ a3b[] c;

    static {
        a3b a3bVar = new a3b("ICON", 0);
        a = a3bVar;
        a3b a3bVar2 = new a3b("TEXT", 1);
        b = a3bVar2;
        c = new a3b[]{a3bVar, a3bVar2};
    }

    public static a3b valueOf(String str) {
        return (a3b) Enum.valueOf(a3b.class, str);
    }

    public static a3b[] values() {
        return (a3b[]) c.clone();
    }
}
