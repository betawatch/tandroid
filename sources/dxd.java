// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dxd {
    public static final dxd a;
    public static final /* synthetic */ dxd[] b;

    static {
        dxd dxdVar = new dxd("DEFAULT", 0);
        a = dxdVar;
        b = new dxd[]{dxdVar, new dxd("SIGNED", 1), new dxd("FIXED", 2)};
    }

    public static dxd[] values() {
        return (dxd[]) b.clone();
    }
}
