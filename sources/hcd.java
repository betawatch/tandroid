// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hcd {
    public static final hcd a;
    public static final hcd b;
    public static final hcd c;
    public static final hcd d;
    public static final hcd e;
    public static final hcd f;
    public static final hcd h;
    public static final hcd n;
    public static final hcd r;
    public static final /* synthetic */ hcd[] s;

    static {
        hcd hcdVar = new hcd("INT", 0);
        a = hcdVar;
        hcd hcdVar2 = new hcd("LONG", 1);
        b = hcdVar2;
        hcd hcdVar3 = new hcd("FLOAT", 2);
        c = hcdVar3;
        hcd hcdVar4 = new hcd("DOUBLE", 3);
        d = hcdVar4;
        hcd hcdVar5 = new hcd("BOOLEAN", 4);
        e = hcdVar5;
        hcd hcdVar6 = new hcd("STRING", 5);
        f = hcdVar6;
        w61 w61Var = w61.c;
        hcd hcdVar7 = new hcd("BYTE_STRING", 6);
        h = hcdVar7;
        hcd hcdVar8 = new hcd("ENUM", 7);
        n = hcdVar8;
        hcd hcdVar9 = new hcd("MESSAGE", 8);
        r = hcdVar9;
        s = new hcd[]{hcdVar, hcdVar2, hcdVar3, hcdVar4, hcdVar5, hcdVar6, hcdVar7, hcdVar8, hcdVar9};
    }

    public static hcd valueOf(String str) {
        return (hcd) Enum.valueOf(hcd.class, str);
    }

    public static hcd[] values() {
        return (hcd[]) s.clone();
    }
}
