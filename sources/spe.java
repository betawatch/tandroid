// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class spe {
    public static final spe a;
    public static final spe b;
    public static final spe c;
    public static final /* synthetic */ spe[] d;

    static {
        spe speVar = new spe("LEFT", 0);
        a = speVar;
        spe speVar2 = new spe("CENTER", 1);
        b = speVar2;
        spe speVar3 = new spe("RIGHT", 2);
        c = speVar3;
        d = new spe[]{speVar, speVar2, speVar3};
    }

    public static spe valueOf(String str) {
        return (spe) Enum.valueOf(spe.class, str);
    }

    public static spe[] values() {
        return (spe[]) d.clone();
    }
}
