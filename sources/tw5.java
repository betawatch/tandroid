// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tw5 implements Iterator {
    public static final tw5 a;
    public static final /* synthetic */ tw5[] b;

    static {
        tw5 tw5Var = new tw5("INSTANCE", 0);
        a = tw5Var;
        b = new tw5[]{tw5Var};
    }

    public static tw5 valueOf(String str) {
        return (tw5) Enum.valueOf(tw5.class, str);
    }

    public static tw5[] values() {
        return (tw5[]) b.clone();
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
        u0f.o("no calls to next() since the last call to remove()", false);
    }
}
