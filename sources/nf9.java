// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nf9 {
    public static final nf9 a;
    public static final nf9 b;
    public static final nf9 c;
    public static final /* synthetic */ nf9[] d;

    static {
        nf9 nf9Var = new nf9("BY_PRICE", 0);
        a = nf9Var;
        nf9 nf9Var2 = new nf9("BY_DATE", 1);
        b = nf9Var2;
        nf9 nf9Var3 = new nf9("BY_NUMBER", 2);
        c = nf9Var3;
        d = new nf9[]{nf9Var, nf9Var2, nf9Var3};
    }

    public static nf9 valueOf(String str) {
        return (nf9) Enum.valueOf(nf9.class, str);
    }

    public static nf9[] values() {
        return (nf9[]) d.clone();
    }
}
