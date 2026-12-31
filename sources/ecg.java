// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ecg {
    public static final ecg a;
    public static final ecg b;
    public static final ecg c;
    public static final ecg d;
    public static final ecg e;
    public static final ecg f;
    public static final ecg h;
    public static final ecg n;
    public static final ecg r;
    public static final /* synthetic */ ecg[] s;

    static {
        ecg ecgVar = new ecg("INT", 0);
        a = ecgVar;
        ecg ecgVar2 = new ecg("LONG", 1);
        b = ecgVar2;
        ecg ecgVar3 = new ecg("FLOAT", 2);
        c = ecgVar3;
        ecg ecgVar4 = new ecg("DOUBLE", 3);
        d = ecgVar4;
        ecg ecgVar5 = new ecg("BOOLEAN", 4);
        e = ecgVar5;
        ecg ecgVar6 = new ecg("STRING", 5);
        f = ecgVar6;
        v61 v61Var = v61.c;
        ecg ecgVar7 = new ecg("BYTE_STRING", 6);
        h = ecgVar7;
        ecg ecgVar8 = new ecg("ENUM", 7);
        n = ecgVar8;
        ecg ecgVar9 = new ecg("MESSAGE", 8);
        r = ecgVar9;
        s = new ecg[]{ecgVar, ecgVar2, ecgVar3, ecgVar4, ecgVar5, ecgVar6, ecgVar7, ecgVar8, ecgVar9};
    }

    public static ecg valueOf(String str) {
        return (ecg) Enum.valueOf(ecg.class, str);
    }

    public static ecg[] values() {
        return (ecg[]) s.clone();
    }
}
