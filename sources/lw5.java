// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lw5 implements Iterator {
    public static final lw5 a;
    public static final /* synthetic */ lw5[] b;

    static {
        lw5 lw5Var = new lw5("INSTANCE", 0);
        a = lw5Var;
        b = new lw5[]{lw5Var};
    }

    public static lw5 valueOf(String str) {
        return (lw5) Enum.valueOf(lw5.class, str);
    }

    public static lw5[] values() {
        return (lw5[]) b.clone();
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
        kze.o("no calls to next() since the last call to remove()", false);
    }
}
