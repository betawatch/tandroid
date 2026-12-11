// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sta {
    public static final sta a;
    public static final sta b;
    public static final /* synthetic */ sta[] c;

    static {
        sta staVar = new sta("GLASS", 0);
        a = staVar;
        sta staVar2 = new sta("ACCENT", 1);
        b = staVar2;
        c = new sta[]{staVar, staVar2};
    }

    public static sta valueOf(String str) {
        return (sta) Enum.valueOf(sta.class, str);
    }

    public static sta[] values() {
        return (sta[]) c.clone();
    }
}
