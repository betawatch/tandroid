// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ada {
    public static final ada a;
    public static final ada b;
    public static final /* synthetic */ ada[] c;

    static {
        ada adaVar = new ada("LINE", 0);
        a = adaVar;
        ada adaVar2 = new ada("TAB", 1);
        b = adaVar2;
        c = new ada[]{adaVar, adaVar2};
    }

    public static ada valueOf(String str) {
        return (ada) Enum.valueOf(ada.class, str);
    }

    public static ada[] values() {
        return (ada[]) c.clone();
    }
}
