// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ly5 implements Iterator {
    public static final ly5 a;
    public static final /* synthetic */ ly5[] b;

    static {
        ly5 ly5Var = new ly5("INSTANCE", 0);
        a = ly5Var;
        b = new ly5[]{ly5Var};
    }

    public static ly5 valueOf(String str) {
        return (ly5) Enum.valueOf(ly5.class, str);
    }

    public static ly5[] values() {
        return (ly5[]) b.clone();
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
        v2f.o("no calls to next() since the last call to remove()", false);
    }
}
