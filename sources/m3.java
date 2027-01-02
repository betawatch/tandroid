// default package

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m3 extends e3 implements ListIterator {
    public final /* synthetic */ n3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(n3 n3Var, int i) {
        super(n3Var, ((List) n3Var.c).listIterator(i));
        this.e = n3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        n3 n3Var = this.e;
        boolean isEmpty = n3Var.isEmpty();
        c().add(obj);
        ((a3) n3Var.h).f++;
        if (isEmpty) {
            n3Var.c();
        }
    }

    public final ListIterator c() {
        a();
        return (ListIterator) this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return c().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return c().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return c().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return c().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        c().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(n3 n3Var) {
        super(n3Var);
        this.e = n3Var;
    }
}
