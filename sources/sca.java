// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sca {
    public static final sca a;
    public static final sca b;
    public static final /* synthetic */ sca[] c;

    static {
        sca scaVar = new sca("LINE", 0);
        a = scaVar;
        sca scaVar2 = new sca("TAB", 1);
        b = scaVar2;
        c = new sca[]{scaVar, scaVar2};
    }

    public static sca valueOf(String str) {
        return (sca) Enum.valueOf(sca.class, str);
    }

    public static sca[] values() {
        return (sca[]) c.clone();
    }
}
