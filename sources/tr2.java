// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tr2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ ur2 d;

    public tr2(ur2 ur2Var, int i) {
        super((byte) 0, false);
        this.d = ur2Var;
        Object obj = ur2.w;
        this.b = ur2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        ur2 ur2Var = this.d;
        if (i == -1 || i >= ur2Var.size() || !o9f.a(obj, ur2Var.g(this.c))) {
            Object obj2 = ur2.w;
            this.c = ur2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        ur2 ur2Var = this.d;
        Map d = ur2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return ur2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        ur2 ur2Var = this.d;
        Map d = ur2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            ur2Var.put(obj2, obj);
            return null;
        }
        Object l = ur2Var.l(i);
        int i2 = this.c;
        Object[] objArr = ur2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
