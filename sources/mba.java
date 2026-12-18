// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mba {
    public static final mba a;
    public static final mba b;
    public static final /* synthetic */ mba[] c;

    static {
        mba mbaVar = new mba("LINE", 0);
        a = mbaVar;
        mba mbaVar2 = new mba("TAB", 1);
        b = mbaVar2;
        c = new mba[]{mbaVar, mbaVar2};
    }

    public static mba valueOf(String str) {
        return (mba) Enum.valueOf(mba.class, str);
    }

    public static mba[] values() {
        return (mba[]) c.clone();
    }
}
