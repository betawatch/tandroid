// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jk {
    public static final jk a;
    public static final jk b;
    public static final /* synthetic */ jk[] c;

    static {
        jk jkVar = new jk("STARS", 0);
        a = jkVar;
        jk jkVar2 = new jk("TON", 1);
        b = jkVar2;
        c = new jk[]{jkVar, jkVar2};
    }

    public static jk valueOf(String str) {
        return (jk) Enum.valueOf(jk.class, str);
    }

    public static jk[] values() {
        return (jk[]) c.clone();
    }
}
