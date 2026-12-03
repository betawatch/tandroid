// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ny5 implements Iterator {
    public static final ny5 a;
    public static final /* synthetic */ ny5[] b;

    static {
        ny5 ny5Var = new ny5("INSTANCE", 0);
        a = ny5Var;
        b = new ny5[]{ny5Var};
    }

    public static ny5 valueOf(String str) {
        return (ny5) Enum.valueOf(ny5.class, str);
    }

    public static ny5[] values() {
        return (ny5[]) b.clone();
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
