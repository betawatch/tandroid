// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cz5 implements Iterator {
    public static final cz5 a;
    public static final /* synthetic */ cz5[] b;

    static {
        cz5 cz5Var = new cz5("INSTANCE", 0);
        a = cz5Var;
        b = new cz5[]{cz5Var};
    }

    public static cz5 valueOf(String str) {
        return (cz5) Enum.valueOf(cz5.class, str);
    }

    public static cz5[] values() {
        return (cz5[]) b.clone();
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
        u4f.o("no calls to next() since the last call to remove()", false);
    }
}
