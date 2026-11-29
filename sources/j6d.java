// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j6d {
    public static final j6d a;
    public static final j6d b;
    public static final j6d c;
    public static final j6d d;
    public static final j6d e;
    public static final j6d f;
    public static final j6d h;
    public static final j6d n;
    public static final j6d r;
    public static final /* synthetic */ j6d[] s;

    static {
        j6d j6dVar = new j6d("INT", 0);
        a = j6dVar;
        j6d j6dVar2 = new j6d("LONG", 1);
        b = j6dVar2;
        j6d j6dVar3 = new j6d("FLOAT", 2);
        c = j6dVar3;
        j6d j6dVar4 = new j6d("DOUBLE", 3);
        d = j6dVar4;
        j6d j6dVar5 = new j6d("BOOLEAN", 4);
        e = j6dVar5;
        j6d j6dVar6 = new j6d("STRING", 5);
        f = j6dVar6;
        n61 n61Var = n61.c;
        j6d j6dVar7 = new j6d("BYTE_STRING", 6);
        h = j6dVar7;
        j6d j6dVar8 = new j6d("ENUM", 7);
        n = j6dVar8;
        j6d j6dVar9 = new j6d("MESSAGE", 8);
        r = j6dVar9;
        s = new j6d[]{j6dVar, j6dVar2, j6dVar3, j6dVar4, j6dVar5, j6dVar6, j6dVar7, j6dVar8, j6dVar9};
    }

    public static j6d valueOf(String str) {
        return (j6d) Enum.valueOf(j6d.class, str);
    }

    public static j6d[] values() {
        return (j6d[]) s.clone();
    }
}
