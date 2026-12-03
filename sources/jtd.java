// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jtd {
    public static final jtd a;
    public static final /* synthetic */ jtd[] b;

    static {
        jtd jtdVar = new jtd("DEFAULT", 0);
        a = jtdVar;
        b = new jtd[]{jtdVar, new jtd("SIGNED", 1), new jtd("FIXED", 2)};
    }

    public static jtd[] values() {
        return (jtd[]) b.clone();
    }
}
