// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fk9 {
    public static final fk9 a;
    public static final fk9 b;
    public static final fk9 c;
    public static final /* synthetic */ fk9[] d;

    static {
        fk9 fk9Var = new fk9("BY_PRICE", 0);
        a = fk9Var;
        fk9 fk9Var2 = new fk9("BY_DATE", 1);
        b = fk9Var2;
        fk9 fk9Var3 = new fk9("BY_NUMBER", 2);
        c = fk9Var3;
        d = new fk9[]{fk9Var, fk9Var2, fk9Var3};
    }

    public static fk9 valueOf(String str) {
        return (fk9) Enum.valueOf(fk9.class, str);
    }

    public static fk9[] values() {
        return (fk9[]) d.clone();
    }
}
