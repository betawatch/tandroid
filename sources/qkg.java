// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qkg {
    public static final qkg a;
    public static final /* synthetic */ qkg[] b;

    static {
        qkg qkgVar = new qkg("DEFAULT", 0);
        a = qkgVar;
        b = new qkg[]{qkgVar, new qkg("SIGNED", 1), new qkg("FIXED", 2)};
    }

    public static qkg[] values() {
        return (qkg[]) b.clone();
    }
}
