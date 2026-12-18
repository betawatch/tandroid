// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qod {
    public static final qod a;
    public static final qod b;
    public static final qod c;
    public static final qod d;
    public static final qod e;
    public static final qod f;
    public static final qod h;
    public static final qod n;
    public static final qod r;
    public static final /* synthetic */ qod[] s;

    static {
        qod qodVar = new qod("INT", 0);
        a = qodVar;
        qod qodVar2 = new qod("LONG", 1);
        b = qodVar2;
        qod qodVar3 = new qod("FLOAT", 2);
        c = qodVar3;
        qod qodVar4 = new qod("DOUBLE", 3);
        d = qodVar4;
        qod qodVar5 = new qod("BOOLEAN", 4);
        e = qodVar5;
        qod qodVar6 = new qod("STRING", 5);
        f = qodVar6;
        q71 q71Var = q71.c;
        qod qodVar7 = new qod("BYTE_STRING", 6);
        h = qodVar7;
        qod qodVar8 = new qod("ENUM", 7);
        n = qodVar8;
        qod qodVar9 = new qod("MESSAGE", 8);
        r = qodVar9;
        s = new qod[]{qodVar, qodVar2, qodVar3, qodVar4, qodVar5, qodVar6, qodVar7, qodVar8, qodVar9};
    }

    public static qod valueOf(String str) {
        return (qod) Enum.valueOf(qod.class, str);
    }

    public static qod[] values() {
        return (qod[]) s.clone();
    }
}
