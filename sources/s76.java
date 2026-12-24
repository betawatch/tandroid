// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s76 implements Iterator {
    public static final s76 a;
    public static final /* synthetic */ s76[] b;

    static {
        s76 s76Var = new s76("INSTANCE", 0);
        a = s76Var;
        b = new s76[]{s76Var};
    }

    public static s76 valueOf(String str) {
        return (s76) Enum.valueOf(s76.class, str);
    }

    public static s76[] values() {
        return (s76[]) b.clone();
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
        alf.p("no calls to next() since the last call to remove()", false);
    }
}
