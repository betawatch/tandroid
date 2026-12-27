// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q3b {
    public static final q3b a;
    public static final q3b b;
    public static final /* synthetic */ q3b[] c;

    static {
        q3b q3bVar = new q3b("GLASS", 0);
        a = q3bVar;
        q3b q3bVar2 = new q3b("ACCENT", 1);
        b = q3bVar2;
        c = new q3b[]{q3bVar, q3bVar2};
    }

    public static q3b valueOf(String str) {
        return (q3b) Enum.valueOf(q3b.class, str);
    }

    public static q3b[] values() {
        return (q3b[]) c.clone();
    }
}
