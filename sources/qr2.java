// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qr2 {
    public static final qr2 a;
    public static final /* synthetic */ qr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qr2 EF0;

    static {
        qr2 qr2Var = new qr2("NOT_SET", 0);
        qr2 qr2Var2 = new qr2("EVENT_OVERRIDE", 1);
        a = qr2Var2;
        b = new qr2[]{qr2Var, qr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, qr2Var);
        sparseArray.put(5, qr2Var2);
    }

    public static qr2 valueOf(String str) {
        return (qr2) Enum.valueOf(qr2.class, str);
    }

    public static qr2[] values() {
        return (qr2[]) b.clone();
    }
}
