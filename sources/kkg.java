// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kkg {
    public static final kkg a;
    public static final /* synthetic */ kkg[] b;

    static {
        kkg kkgVar = new kkg("DEFAULT", 0);
        a = kkgVar;
        b = new kkg[]{kkgVar, new kkg("SIGNED", 1), new kkg("FIXED", 2)};
    }

    public static kkg[] values() {
        return (kkg[]) b.clone();
    }
}
