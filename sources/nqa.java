// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
