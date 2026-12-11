// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uxd {
    public static final uxd a;
    public static final /* synthetic */ uxd[] b;

    static {
        uxd uxdVar = new uxd("DEFAULT", 0);
        a = uxdVar;
        b = new uxd[]{uxdVar, new uxd("SIGNED", 1), new uxd("FIXED", 2)};
    }

    public static uxd[] values() {
        return (uxd[]) b.clone();
    }
}
