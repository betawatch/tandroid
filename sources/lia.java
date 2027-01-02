// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lia {
    public static final lia a;
    public static final lia b;
    public static final /* synthetic */ lia[] c;

    static {
        lia liaVar = new lia("DEFAULT", 0);
        a = liaVar;
        lia liaVar2 = new lia("RECORDING", 1);
        b = liaVar2;
        c = new lia[]{liaVar, liaVar2};
    }

    public static lia valueOf(String str) {
        return (lia) Enum.valueOf(lia.class, str);
    }

    public static lia[] values() {
        return (lia[]) c.clone();
    }
}
