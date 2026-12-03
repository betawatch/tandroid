// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dob {
    public static final dob a;
    public static final dob b;
    public static final dob c;
    public static final /* synthetic */ dob[] d;

    static {
        dob dobVar = new dob("LEFT", 0);
        a = dobVar;
        dob dobVar2 = new dob("CENTER", 1);
        b = dobVar2;
        dob dobVar3 = new dob("RIGHT", 2);
        c = dobVar3;
        d = new dob[]{dobVar, dobVar2, dobVar3};
    }

    public static dob valueOf(String str) {
        return (dob) Enum.valueOf(dob.class, str);
    }

    public static dob[] values() {
        return (dob[]) d.clone();
    }
}
