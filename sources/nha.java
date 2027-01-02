// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nha {
    public static final nha a;
    public static final nha b;
    public static final /* synthetic */ nha[] c;

    static {
        nha nhaVar = new nha("GENERAL", 0);
        a = nhaVar;
        nha nhaVar2 = new nha("FALLBACK", 1);
        b = nhaVar2;
        c = new nha[]{nhaVar, nhaVar2};
    }

    public static nha valueOf(String str) {
        return (nha) Enum.valueOf(nha.class, str);
    }

    public static nha[] values() {
        return (nha[]) c.clone();
    }
}
