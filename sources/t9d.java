// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class t9d {
    public static final t9d a;
    public static final t9d b;
    public static final t9d c;
    public static final t9d d;
    public static final t9d e;
    public static final t9d f;
    public static final t9d h;
    public static final t9d n;
    public static final t9d r;
    public static final /* synthetic */ t9d[] s;

    static {
        t9d t9dVar = new t9d("INT", 0);
        a = t9dVar;
        t9d t9dVar2 = new t9d("LONG", 1);
        b = t9dVar2;
        t9d t9dVar3 = new t9d("FLOAT", 2);
        c = t9dVar3;
        t9d t9dVar4 = new t9d("DOUBLE", 3);
        d = t9dVar4;
        t9d t9dVar5 = new t9d("BOOLEAN", 4);
        e = t9dVar5;
        t9d t9dVar6 = new t9d("STRING", 5);
        f = t9dVar6;
        m61 m61Var = m61.c;
        t9d t9dVar7 = new t9d("BYTE_STRING", 6);
        h = t9dVar7;
        t9d t9dVar8 = new t9d("ENUM", 7);
        n = t9dVar8;
        t9d t9dVar9 = new t9d("MESSAGE", 8);
        r = t9dVar9;
        s = new t9d[]{t9dVar, t9dVar2, t9dVar3, t9dVar4, t9dVar5, t9dVar6, t9dVar7, t9dVar8, t9dVar9};
    }

    public static t9d valueOf(String str) {
        return (t9d) Enum.valueOf(t9d.class, str);
    }

    public static t9d[] values() {
        return (t9d[]) s.clone();
    }
}
