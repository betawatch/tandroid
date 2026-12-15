// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fed {
    public static final fed a;
    public static final fed b;
    public static final fed c;
    public static final fed d;
    public static final fed e;
    public static final fed f;
    public static final fed h;
    public static final fed n;
    public static final fed r;
    public static final /* synthetic */ fed[] s;

    static {
        fed fedVar = new fed("INT", 0);
        a = fedVar;
        fed fedVar2 = new fed("LONG", 1);
        b = fedVar2;
        fed fedVar3 = new fed("FLOAT", 2);
        c = fedVar3;
        fed fedVar4 = new fed("DOUBLE", 3);
        d = fedVar4;
        fed fedVar5 = new fed("BOOLEAN", 4);
        e = fedVar5;
        fed fedVar6 = new fed("STRING", 5);
        f = fedVar6;
        z61 z61Var = z61.c;
        fed fedVar7 = new fed("BYTE_STRING", 6);
        h = fedVar7;
        fed fedVar8 = new fed("ENUM", 7);
        n = fedVar8;
        fed fedVar9 = new fed("MESSAGE", 8);
        r = fedVar9;
        s = new fed[]{fedVar, fedVar2, fedVar3, fedVar4, fedVar5, fedVar6, fedVar7, fedVar8, fedVar9};
    }

    public static fed valueOf(String str) {
        return (fed) Enum.valueOf(fed.class, str);
    }

    public static fed[] values() {
        return (fed[]) s.clone();
    }
}
