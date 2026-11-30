// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dna {
    public static final dna a;
    public static final dna b;
    public static final /* synthetic */ dna[] c;

    static {
        dna dnaVar = new dna("DEFAULT", 0);
        a = dnaVar;
        dna dnaVar2 = new dna("RECORDING", 1);
        b = dnaVar2;
        c = new dna[]{dnaVar, dnaVar2};
    }

    public static dna valueOf(String str) {
        return (dna) Enum.valueOf(dna.class, str);
    }

    public static dna[] values() {
        return (dna[]) c.clone();
    }
}
