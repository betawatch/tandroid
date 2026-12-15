// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rxd {
    public static final rxd a;
    public static final /* synthetic */ rxd[] b;

    static {
        rxd rxdVar = new rxd("DEFAULT", 0);
        a = rxdVar;
        b = new rxd[]{rxdVar, new rxd("SIGNED", 1), new rxd("FIXED", 2)};
    }

    public static rxd[] values() {
        return (rxd[]) b.clone();
    }
}
