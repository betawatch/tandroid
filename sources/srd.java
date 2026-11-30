// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class srd {
    public static final srd a;
    public static final /* synthetic */ srd[] b;

    static {
        srd srdVar = new srd("DEFAULT", 0);
        a = srdVar;
        b = new srd[]{srdVar, new srd("SIGNED", 1), new srd("FIXED", 2)};
    }

    public static srd[] values() {
        return (srd[]) b.clone();
    }
}
