// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iy5 implements Iterator {
    public static final iy5 a;
    public static final /* synthetic */ iy5[] b;

    static {
        iy5 iy5Var = new iy5("INSTANCE", 0);
        a = iy5Var;
        b = new iy5[]{iy5Var};
    }

    public static iy5 valueOf(String str) {
        return (iy5) Enum.valueOf(iy5.class, str);
    }

    public static iy5[] values() {
        return (iy5[]) b.clone();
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
        a7i.p("no calls to next() since the last call to remove()", false);
    }
}
