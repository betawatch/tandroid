// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ovd {
    public static final ovd a;
    public static final /* synthetic */ ovd[] b;

    static {
        ovd ovdVar = new ovd("DEFAULT", 0);
        a = ovdVar;
        b = new ovd[]{ovdVar, new ovd("SIGNED", 1), new ovd("FIXED", 2)};
    }

    public static ovd[] values() {
        return (ovd[]) b.clone();
    }
}
