// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qv5 implements Iterator {
    public static final qv5 a;
    public static final /* synthetic */ qv5[] b;

    static {
        qv5 qv5Var = new qv5("INSTANCE", 0);
        a = qv5Var;
        b = new qv5[]{qv5Var};
    }

    public static qv5 valueOf(String str) {
        return (qv5) Enum.valueOf(qv5.class, str);
    }

    public static qv5[] values() {
        return (qv5[]) b.clone();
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
        yye.o("no calls to next() since the last call to remove()", false);
    }
}
