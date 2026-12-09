// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class asa {
    public static final asa a;
    public static final asa b;
    public static final /* synthetic */ asa[] c;

    static {
        asa asaVar = new asa("GENERAL", 0);
        a = asaVar;
        asa asaVar2 = new asa("FALLBACK", 1);
        b = asaVar2;
        c = new asa[]{asaVar, asaVar2};
    }

    public static asa valueOf(String str) {
        return (asa) Enum.valueOf(asa.class, str);
    }

    public static asa[] values() {
        return (asa[]) c.clone();
    }
}
