// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u16 {
    public static final /* synthetic */ u16[] a = {new u16("PUBLIC", 0), new u16("PROTECTED", 1), new u16("INTERNAL", 2), new u16("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    u16 EF5;

    public static u16 valueOf(String str) {
        return (u16) Enum.valueOf(u16.class, str);
    }

    public static u16[] values() {
        return (u16[]) a.clone();
    }
}
