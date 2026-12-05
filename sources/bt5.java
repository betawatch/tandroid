// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bt5 extends ls5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient yf9 b;
    public transient dt5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bt5)) {
            return false;
        }
        bt5 bt5Var = (bt5) obj;
        eg9 eg9Var = (eg9) this;
        if (eg9Var.size() != bt5Var.size() || o().size() != bt5Var.o().size()) {
            return false;
        }
        for (cx7 cx7Var : bt5Var.o()) {
            if (eg9Var.e.b(cx7Var.a) != cx7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // ls5
    public final rs5 h() {
        yf9 yf9Var = this.b;
        if (yf9Var != null) {
            return yf9Var;
        }
        rs5 h = super.h();
        this.b = (yf9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return f7f.c(o());
    }

    @Override // ls5
    public final int i(int i, Object[] objArr) {
        khc it = o().iterator();
        while (it.hasNext()) {
            cx7 cx7Var = (cx7) it.next();
            Arrays.fill(objArr, i, cx7Var.a() + i, cx7Var.a);
            i += cx7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final khc iterator() {
        return new ys5(o().iterator());
    }

    public final dt5 o() {
        dt5 dt5Var = this.c;
        if (dt5Var == null) {
            dt5Var = isEmpty() ? fg9.s : new at5(this, (byte) 0);
            this.c = dt5Var;
        }
        return dt5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
