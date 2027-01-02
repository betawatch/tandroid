// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lxg {
    public static final lxg a;
    public static final /* synthetic */ lxg[] b;

    static {
        lxg lxgVar = new lxg("DEFAULT", 0);
        a = lxgVar;
        b = new lxg[]{lxgVar, new lxg("SIGNED", 1), new lxg("FIXED", 2)};
    }

    public static lxg[] values() {
        return (lxg[]) b.clone();
    }
}
