// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class khd {
    public static final khd a;
    public static final /* synthetic */ khd[] b;

    static {
        khd khdVar = new khd("DEFAULT", 0);
        a = khdVar;
        b = new khd[]{khdVar, new khd("SIGNED", 1), new khd("FIXED", 2)};
    }

    public static khd[] values() {
        return (khd[]) b.clone();
    }
}
