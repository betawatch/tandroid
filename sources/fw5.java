// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fw5 implements Iterator {
    public static final fw5 a;
    public static final /* synthetic */ fw5[] b;

    static {
        fw5 fw5Var = new fw5("INSTANCE", 0);
        a = fw5Var;
        b = new fw5[]{fw5Var};
    }

    public static fw5 valueOf(String str) {
        return (fw5) Enum.valueOf(fw5.class, str);
    }

    public static fw5[] values() {
        return (fw5[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        d7i.p("no calls to next() since the last call to remove()", false);
    }
}
