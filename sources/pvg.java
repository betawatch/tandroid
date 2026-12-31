// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pvg {
    public static final pvg a;
    public static final /* synthetic */ pvg[] b;

    static {
        pvg pvgVar = new pvg("DEFAULT", 0);
        a = pvgVar;
        b = new pvg[]{pvgVar, new pvg("SIGNED", 1), new pvg("FIXED", 2)};
    }

    public static pvg[] values() {
        return (pvg[]) b.clone();
    }
}
