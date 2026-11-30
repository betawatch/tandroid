// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kq2 {
    public static final kq2 a;
    public static final /* synthetic */ kq2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    kq2 EF0;

    static {
        kq2 kq2Var = new kq2("NOT_SET", 0);
        kq2 kq2Var2 = new kq2("EVENT_OVERRIDE", 1);
        a = kq2Var2;
        b = new kq2[]{kq2Var, kq2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, kq2Var);
        sparseArray.put(5, kq2Var2);
    }

    public static kq2 valueOf(String str) {
        return (kq2) Enum.valueOf(kq2.class, str);
    }

    public static kq2[] values() {
        return (kq2[]) b.clone();
    }
}
