// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mna {
    public static final mna a;
    public static final mna b;
    public static final /* synthetic */ mna[] c;

    static {
        mna mnaVar = new mna("DEFAULT", 0);
        a = mnaVar;
        mna mnaVar2 = new mna("RECORDING", 1);
        b = mnaVar2;
        c = new mna[]{mnaVar, mnaVar2};
    }

    public static mna valueOf(String str) {
        return (mna) Enum.valueOf(mna.class, str);
    }

    public static mna[] values() {
        return (mna[]) c.clone();
    }
}
