// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class frd {
    public static final frd a;
    public static final frd b;
    public static final frd c;
    public static final frd d;
    public static final frd e;
    public static final frd f;
    public static final frd h;
    public static final frd n;
    public static final frd r;
    public static final /* synthetic */ frd[] s;

    static {
        frd frdVar = new frd("INT", 0);
        a = frdVar;
        frd frdVar2 = new frd("LONG", 1);
        b = frdVar2;
        frd frdVar3 = new frd("FLOAT", 2);
        c = frdVar3;
        frd frdVar4 = new frd("DOUBLE", 3);
        d = frdVar4;
        frd frdVar5 = new frd("BOOLEAN", 4);
        e = frdVar5;
        frd frdVar6 = new frd("STRING", 5);
        f = frdVar6;
        q81 q81Var = q81.c;
        frd frdVar7 = new frd("BYTE_STRING", 6);
        h = frdVar7;
        frd frdVar8 = new frd("ENUM", 7);
        n = frdVar8;
        frd frdVar9 = new frd("MESSAGE", 8);
        r = frdVar9;
        s = new frd[]{frdVar, frdVar2, frdVar3, frdVar4, frdVar5, frdVar6, frdVar7, frdVar8, frdVar9};
    }

    public static frd valueOf(String str) {
        return (frd) Enum.valueOf(frd.class, str);
    }

    public static frd[] values() {
        return (frd[]) s.clone();
    }
}
