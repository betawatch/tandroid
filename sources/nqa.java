// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nqa {
    public static final nqa a;
    public static final nqa b;
    public static final /* synthetic */ nqa[] c;

    static {
        nqa nqaVar = new nqa("GLASS", 0);
        a = nqaVar;
        nqa nqaVar2 = new nqa("ACCENT", 1);
        b = nqaVar2;
        c = new nqa[]{nqaVar, nqaVar2};
    }

    public static nqa valueOf(String str) {
        return (nqa) Enum.valueOf(nqa.class, str);
    }

    public static nqa[] values() {
        return (nqa[]) c.clone();
    }
}
