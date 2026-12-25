// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p76 implements Iterator {
    public static final p76 a;
    public static final /* synthetic */ p76[] b;

    static {
        p76 p76Var = new p76("INSTANCE", 0);
        a = p76Var;
        b = new p76[]{p76Var};
    }

    public static p76 valueOf(String str) {
        return (p76) Enum.valueOf(p76.class, str);
    }

    public static p76[] values() {
        return (p76[]) b.clone();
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
        tjf.p("no calls to next() since the last call to remove()", false);
    }
}
