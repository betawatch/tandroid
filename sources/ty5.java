// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ty5 {
    public static final /* synthetic */ ty5[] a = {new ty5("PUBLIC", 0), new ty5("PROTECTED", 1), new ty5("INTERNAL", 2), new ty5("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    ty5 EF5;

    public static ty5 valueOf(String str) {
        return (ty5) Enum.valueOf(ty5.class, str);
    }

    public static ty5[] values() {
        return (ty5[]) a.clone();
    }
}
