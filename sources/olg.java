// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class olg {
    public static final olg a;
    public static final /* synthetic */ olg[] b;

    static {
        olg olgVar = new olg("DEFAULT", 0);
        a = olgVar;
        b = new olg[]{olgVar, new olg("SIGNED", 1), new olg("FIXED", 2)};
    }

    public static olg[] values() {
        return (olg[]) b.clone();
    }
}
