// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uja {
    public static final uja a;
    public static final uja b;
    public static final /* synthetic */ uja[] c;

    static {
        uja ujaVar = new uja("GLASS", 0);
        a = ujaVar;
        uja ujaVar2 = new uja("ACCENT", 1);
        b = ujaVar2;
        c = new uja[]{ujaVar, ujaVar2};
    }

    public static uja valueOf(String str) {
        return (uja) Enum.valueOf(uja.class, str);
    }

    public static uja[] values() {
        return (uja[]) c.clone();
    }
}
