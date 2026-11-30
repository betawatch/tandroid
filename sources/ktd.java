// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ktd {
    public static final ktd a;
    public static final /* synthetic */ ktd[] b;

    static {
        ktd ktdVar = new ktd("DEFAULT", 0);
        a = ktdVar;
        b = new ktd[]{ktdVar, new ktd("SIGNED", 1), new ktd("FIXED", 2)};
    }

    public static ktd[] values() {
        return (ktd[]) b.clone();
    }
}
