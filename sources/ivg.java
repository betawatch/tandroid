// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ivg {
    public static final ivg a;
    public static final /* synthetic */ ivg[] b;

    static {
        ivg ivgVar = new ivg("DEFAULT", 0);
        a = ivgVar;
        b = new ivg[]{ivgVar, new ivg("SIGNED", 1), new ivg("FIXED", 2)};
    }

    public static ivg[] values() {
        return (ivg[]) b.clone();
    }
}
