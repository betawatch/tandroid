// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class my5 implements Iterator {
    public static final my5 a;
    public static final /* synthetic */ my5[] b;

    static {
        my5 my5Var = new my5("INSTANCE", 0);
        a = my5Var;
        b = new my5[]{my5Var};
    }

    public static my5 valueOf(String str) {
        return (my5) Enum.valueOf(my5.class, str);
    }

    public static my5[] values() {
        return (my5[]) b.clone();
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
        w2f.o("no calls to next() since the last call to remove()", false);
    }
}
