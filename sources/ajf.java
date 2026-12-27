// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ajf {
    public static final ajf a;
    public static final /* synthetic */ ajf[] b;

    static {
        ajf ajfVar = new ajf("DEFAULT", 0);
        a = ajfVar;
        b = new ajf[]{ajfVar, new ajf("SIGNED", 1), new ajf("FIXED", 2)};
    }

    public static ajf[] values() {
        return (ajf[]) b.clone();
    }
}
