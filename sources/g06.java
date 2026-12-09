// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g06 implements Iterator {
    public static final g06 a;
    public static final /* synthetic */ g06[] b;

    static {
        g06 g06Var = new g06("INSTANCE", 0);
        a = g06Var;
        b = new g06[]{g06Var};
    }

    public static g06 valueOf(String str) {
        return (g06) Enum.valueOf(g06.class, str);
    }

    public static g06[] values() {
        return (g06[]) b.clone();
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
        p5f.o("no calls to next() since the last call to remove()", false);
    }
}
