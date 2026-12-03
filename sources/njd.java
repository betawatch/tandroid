// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class njd {
    public static final njd a;
    public static final /* synthetic */ njd[] b;

    static {
        njd njdVar = new njd("DEFAULT", 0);
        a = njdVar;
        b = new njd[]{njdVar, new njd("SIGNED", 1), new njd("FIXED", 2)};
    }

    public static njd[] values() {
        return (njd[]) b.clone();
    }
}
