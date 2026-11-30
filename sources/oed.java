// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oed {
    public static final oed a;
    public static final /* synthetic */ oed[] b;

    static {
        oed oedVar = new oed("DEFAULT", 0);
        a = oedVar;
        b = new oed[]{oedVar, new oed("SIGNED", 1), new oed("FIXED", 2)};
    }

    public static oed[] values() {
        return (oed[]) b.clone();
    }
}
