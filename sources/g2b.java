// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g2b {
    public static final g2b a;
    public static final g2b b;
    public static final /* synthetic */ g2b[] c;

    static {
        g2b g2bVar = new g2b("DEFAULT", 0);
        a = g2bVar;
        g2b g2bVar2 = new g2b("RECORDING", 1);
        b = g2bVar2;
        c = new g2b[]{g2bVar, g2bVar2};
    }

    public static g2b valueOf(String str) {
        return (g2b) Enum.valueOf(g2b.class, str);
    }

    public static g2b[] values() {
        return (g2b[]) c.clone();
    }
}
