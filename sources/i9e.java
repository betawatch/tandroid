// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i9e {
    public static final i9e a;
    public static final /* synthetic */ i9e[] b;

    static {
        i9e i9eVar = new i9e("DEFAULT", 0);
        a = i9eVar;
        b = new i9e[]{i9eVar, new i9e("SIGNED", 1), new i9e("FIXED", 2)};
    }

    public static i9e[] values() {
        return (i9e[]) b.clone();
    }
}
