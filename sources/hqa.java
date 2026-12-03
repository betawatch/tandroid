// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hqa {
    public static final hqa a;
    public static final hqa b;
    public static final /* synthetic */ hqa[] c;

    static {
        hqa hqaVar = new hqa("DEFAULT", 0);
        a = hqaVar;
        hqa hqaVar2 = new hqa("RECORDING", 1);
        b = hqaVar2;
        c = new hqa[]{hqaVar, hqaVar2};
    }

    public static hqa valueOf(String str) {
        return (hqa) Enum.valueOf(hqa.class, str);
    }

    public static hqa[] values() {
        return (hqa[]) c.clone();
    }
}
