// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rx5 implements Iterator {
    public static final rx5 a;
    public static final /* synthetic */ rx5[] b;

    static {
        rx5 rx5Var = new rx5("INSTANCE", 0);
        a = rx5Var;
        b = new rx5[]{rx5Var};
    }

    public static rx5 valueOf(String str) {
        return (rx5) Enum.valueOf(rx5.class, str);
    }

    public static rx5[] values() {
        return (rx5[]) b.clone();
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
        y1f.o("no calls to next() since the last call to remove()", false);
    }
}
