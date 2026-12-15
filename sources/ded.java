// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ded {
    public static final ded a;
    public static final ded b;
    public static final ded c;
    public static final ded d;
    public static final ded e;
    public static final ded f;
    public static final ded h;
    public static final ded n;
    public static final ded r;
    public static final /* synthetic */ ded[] s;

    static {
        ded dedVar = new ded("INT", 0);
        a = dedVar;
        ded dedVar2 = new ded("LONG", 1);
        b = dedVar2;
        ded dedVar3 = new ded("FLOAT", 2);
        c = dedVar3;
        ded dedVar4 = new ded("DOUBLE", 3);
        d = dedVar4;
        ded dedVar5 = new ded("BOOLEAN", 4);
        e = dedVar5;
        ded dedVar6 = new ded("STRING", 5);
        f = dedVar6;
        z61 z61Var = z61.c;
        ded dedVar7 = new ded("BYTE_STRING", 6);
        h = dedVar7;
        ded dedVar8 = new ded("ENUM", 7);
        n = dedVar8;
        ded dedVar9 = new ded("MESSAGE", 8);
        r = dedVar9;
        s = new ded[]{dedVar, dedVar2, dedVar3, dedVar4, dedVar5, dedVar6, dedVar7, dedVar8, dedVar9};
    }

    public static ded valueOf(String str) {
        return (ded) Enum.valueOf(ded.class, str);
    }

    public static ded[] values() {
        return (ded[]) s.clone();
    }
}
