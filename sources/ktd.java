// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
