// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class at2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ bt2 d;

    public at2(bt2 bt2Var, int i) {
        super((byte) 0, false);
        this.d = bt2Var;
        Object obj = bt2.w;
        this.b = bt2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        bt2 bt2Var = this.d;
        if (i == -1 || i >= bt2Var.size() || !chf.a(obj, bt2Var.g(this.c))) {
            Object obj2 = bt2.w;
            this.c = bt2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        bt2 bt2Var = this.d;
        Map d = bt2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return bt2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        bt2 bt2Var = this.d;
        Map d = bt2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            bt2Var.put(obj2, obj);
            return null;
        }
        Object l = bt2Var.l(i);
        int i2 = this.c;
        Object[] objArr = bt2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
