// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ri2 {
    public static final ri2 a;
    public static final /* synthetic */ ri2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ri2 EF0;

    static {
        ri2 ri2Var = new ri2("UNKNOWN", 0);
        ri2 ri2Var2 = new ri2("ANDROID_FIREBASE", 1);
        a = ri2Var2;
        b = new ri2[]{ri2Var, ri2Var2};
    }

    public static ri2 valueOf(String str) {
        return (ri2) Enum.valueOf(ri2.class, str);
    }

    public static ri2[] values() {
        return (ri2[]) b.clone();
    }
}
