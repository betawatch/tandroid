// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class obd {
    public static final obd a;
    public static final obd b;
    public static final obd c;
    public static final obd d;
    public static final obd e;
    public static final obd f;
    public static final obd h;
    public static final obd n;
    public static final obd r;
    public static final /* synthetic */ obd[] s;

    static {
        obd obdVar = new obd("INT", 0);
        a = obdVar;
        obd obdVar2 = new obd("LONG", 1);
        b = obdVar2;
        obd obdVar3 = new obd("FLOAT", 2);
        c = obdVar3;
        obd obdVar4 = new obd("DOUBLE", 3);
        d = obdVar4;
        obd obdVar5 = new obd("BOOLEAN", 4);
        e = obdVar5;
        obd obdVar6 = new obd("STRING", 5);
        f = obdVar6;
        r61 r61Var = r61.c;
        obd obdVar7 = new obd("BYTE_STRING", 6);
        h = obdVar7;
        obd obdVar8 = new obd("ENUM", 7);
        n = obdVar8;
        obd obdVar9 = new obd("MESSAGE", 8);
        r = obdVar9;
        s = new obd[]{obdVar, obdVar2, obdVar3, obdVar4, obdVar5, obdVar6, obdVar7, obdVar8, obdVar9};
    }

    public static obd valueOf(String str) {
        return (obd) Enum.valueOf(obd.class, str);
    }

    public static obd[] values() {
        return (obd[]) s.clone();
    }
}
