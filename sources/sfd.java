// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sfd {
    public static final sfd a;
    public static final /* synthetic */ sfd[] b;

    static {
        sfd sfdVar = new sfd("DEFAULT", 0);
        a = sfdVar;
        b = new sfd[]{sfdVar, new sfd("SIGNED", 1), new sfd("FIXED", 2)};
    }

    public static sfd[] values() {
        return (sfd[]) b.clone();
    }
}
