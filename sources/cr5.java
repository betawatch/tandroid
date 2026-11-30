// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class cr5 extends mq5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient yc9 b;
    public transient er5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cr5)) {
            return false;
        }
        cr5 cr5Var = (cr5) obj;
        ed9 ed9Var = (ed9) this;
        if (ed9Var.size() != cr5Var.size() || o().size() != cr5Var.o().size()) {
            return false;
        }
        for (yt7 yt7Var : cr5Var.o()) {
            if (ed9Var.e.b(yt7Var.a) != yt7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // mq5
    public final sq5 h() {
        yc9 yc9Var = this.b;
        if (yc9Var != null) {
            return yc9Var;
        }
        sq5 h = super.h();
        this.b = (yc9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return i3f.c(o());
    }

    @Override // mq5
    public final int i(int i, Object[] objArr) {
        tdc it = o().iterator();
        while (it.hasNext()) {
            yt7 yt7Var = (yt7) it.next();
            Arrays.fill(objArr, i, yt7Var.a() + i, yt7Var.a);
            i += yt7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final tdc iterator() {
        return new zq5(o().iterator());
    }

    public final er5 o() {
        er5 er5Var = this.c;
        if (er5Var == null) {
            er5Var = isEmpty() ? fd9.s : new br5(this, (byte) 0);
            this.c = er5Var;
        }
        return er5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
