// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p3b {
    public static final p3b a;
    public static final p3b b;
    public static final /* synthetic */ p3b[] c;

    static {
        p3b p3bVar = new p3b("ICON", 0);
        a = p3bVar;
        p3b p3bVar2 = new p3b("TEXT", 1);
        b = p3bVar2;
        c = new p3b[]{p3bVar, p3bVar2};
    }

    public static p3b valueOf(String str) {
        return (p3b) Enum.valueOf(p3b.class, str);
    }

    public static p3b[] values() {
        return (p3b[]) c.clone();
    }
}
