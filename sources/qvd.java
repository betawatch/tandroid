// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qvd {
    public static final qvd a;
    public static final /* synthetic */ qvd[] b;

    static {
        qvd qvdVar = new qvd("DEFAULT", 0);
        a = qvdVar;
        b = new qvd[]{qvdVar, new qvd("SIGNED", 1), new qvd("FIXED", 2)};
    }

    public static qvd[] values() {
        return (qvd[]) b.clone();
    }
}
