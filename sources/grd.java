// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class grd {
    public static final grd a;
    public static final /* synthetic */ grd[] b;

    static {
        grd grdVar = new grd("DEFAULT", 0);
        a = grdVar;
        b = new grd[]{grdVar, new grd("SIGNED", 1), new grd("FIXED", 2)};
    }

    public static grd[] values() {
        return (grd[]) b.clone();
    }
}
