// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ibd {
    public static final ibd a;
    public static final ibd b;
    public static final ibd c;
    public static final ibd d;
    public static final ibd e;
    public static final ibd f;
    public static final ibd h;
    public static final ibd n;
    public static final ibd r;
    public static final /* synthetic */ ibd[] s;

    static {
        ibd ibdVar = new ibd("INT", 0);
        a = ibdVar;
        ibd ibdVar2 = new ibd("LONG", 1);
        b = ibdVar2;
        ibd ibdVar3 = new ibd("FLOAT", 2);
        c = ibdVar3;
        ibd ibdVar4 = new ibd("DOUBLE", 3);
        d = ibdVar4;
        ibd ibdVar5 = new ibd("BOOLEAN", 4);
        e = ibdVar5;
        ibd ibdVar6 = new ibd("STRING", 5);
        f = ibdVar6;
        m61 m61Var = m61.c;
        ibd ibdVar7 = new ibd("BYTE_STRING", 6);
        h = ibdVar7;
        ibd ibdVar8 = new ibd("ENUM", 7);
        n = ibdVar8;
        ibd ibdVar9 = new ibd("MESSAGE", 8);
        r = ibdVar9;
        s = new ibd[]{ibdVar, ibdVar2, ibdVar3, ibdVar4, ibdVar5, ibdVar6, ibdVar7, ibdVar8, ibdVar9};
    }

    public static ibd valueOf(String str) {
        return (ibd) Enum.valueOf(ibd.class, str);
    }

    public static ibd[] values() {
        return (ibd[]) s.clone();
    }
}
