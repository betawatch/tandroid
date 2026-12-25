// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ha6 {
    public static final /* synthetic */ ha6[] a = {new ha6("PUBLIC", 0), new ha6("PROTECTED", 1), new ha6("INTERNAL", 2), new ha6("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    ha6 EF5;

    public static ha6 valueOf(String str) {
        return (ha6) Enum.valueOf(ha6.class, str);
    }

    public static ha6[] values() {
        return (ha6[]) a.clone();
    }
}
