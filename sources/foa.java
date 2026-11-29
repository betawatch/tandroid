// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class foa {
    public static final foa a;
    public static final foa b;
    public static final /* synthetic */ foa[] c;

    static {
        foa foaVar = new foa("ICON", 0);
        a = foaVar;
        foa foaVar2 = new foa("TEXT", 1);
        b = foaVar2;
        c = new foa[]{foaVar, foaVar2};
    }

    public static foa valueOf(String str) {
        return (foa) Enum.valueOf(foa.class, str);
    }

    public static foa[] values() {
        return (foa[]) c.clone();
    }
}
