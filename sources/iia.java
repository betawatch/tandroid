// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iia {
    public static final iia a;
    public static final iia b;
    public static final /* synthetic */ iia[] c;

    static {
        iia iiaVar = new iia("CRASHLYTICS", 0);
        a = iiaVar;
        iia iiaVar2 = new iia("PERFORMANCE", 1);
        b = iiaVar2;
        c = new iia[]{iiaVar, iiaVar2, new iia("MATT_SAYS_HI", 2)};
    }

    public static iia valueOf(String str) {
        return (iia) Enum.valueOf(iia.class, str);
    }

    public static iia[] values() {
        return (iia[]) c.clone();
    }
}
