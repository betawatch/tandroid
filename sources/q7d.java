// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q7d {
    public static final q7d a;
    public static final q7d b;
    public static final q7d c;
    public static final q7d d;
    public static final q7d e;
    public static final q7d f;
    public static final q7d h;
    public static final q7d n;
    public static final q7d r;
    public static final /* synthetic */ q7d[] s;

    static {
        q7d q7dVar = new q7d("INT", 0);
        a = q7dVar;
        q7d q7dVar2 = new q7d("LONG", 1);
        b = q7dVar2;
        q7d q7dVar3 = new q7d("FLOAT", 2);
        c = q7dVar3;
        q7d q7dVar4 = new q7d("DOUBLE", 3);
        d = q7dVar4;
        q7d q7dVar5 = new q7d("BOOLEAN", 4);
        e = q7dVar5;
        q7d q7dVar6 = new q7d("STRING", 5);
        f = q7dVar6;
        o51 o51Var = o51.c;
        q7d q7dVar7 = new q7d("BYTE_STRING", 6);
        h = q7dVar7;
        q7d q7dVar8 = new q7d("ENUM", 7);
        n = q7dVar8;
        q7d q7dVar9 = new q7d("MESSAGE", 8);
        r = q7dVar9;
        s = new q7d[]{q7dVar, q7dVar2, q7dVar3, q7dVar4, q7dVar5, q7dVar6, q7dVar7, q7dVar8, q7dVar9};
    }

    public static q7d valueOf(String str) {
        return (q7d) Enum.valueOf(q7d.class, str);
    }

    public static q7d[] values() {
        return (q7d[]) s.clone();
    }
}
