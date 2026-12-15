// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gbc {
    public static final gbc a;
    public static final gbc b;
    public static final gbc c;
    public static final /* synthetic */ gbc[] d;

    static {
        gbc gbcVar = new gbc("TOP", 0);
        a = gbcVar;
        gbc gbcVar2 = new gbc("LEFT", 1);
        b = gbcVar2;
        gbc gbcVar3 = new gbc("BOTTOM", 2);
        c = gbcVar3;
        d = new gbc[]{gbcVar, gbcVar2, gbcVar3};
    }

    public static gbc valueOf(String str) {
        return (gbc) Enum.valueOf(gbc.class, str);
    }

    public static gbc[] values() {
        return (gbc[]) d.clone();
    }
}
