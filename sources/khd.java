// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
