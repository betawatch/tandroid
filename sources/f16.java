// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class f16 {
    public static final /* synthetic */ f16[] a = {new f16("PUBLIC", 0), new f16("PROTECTED", 1), new f16("INTERNAL", 2), new f16("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    f16 EF5;

    public static f16 valueOf(String str) {
        return (f16) Enum.valueOf(f16.class, str);
    }

    public static f16[] values() {
        return (f16[]) a.clone();
    }
}
