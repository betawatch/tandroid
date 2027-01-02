// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tja {
    public static final tja a;
    public static final tja b;
    public static final /* synthetic */ tja[] c;

    static {
        tja tjaVar = new tja("ICON", 0);
        a = tjaVar;
        tja tjaVar2 = new tja("TEXT", 1);
        b = tjaVar2;
        c = new tja[]{tjaVar, tjaVar2};
    }

    public static tja valueOf(String str) {
        return (tja) Enum.valueOf(tja.class, str);
    }

    public static tja[] values() {
        return (tja[]) c.clone();
    }
}
