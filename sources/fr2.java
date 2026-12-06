// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fr2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ gr2 d;

    public fr2(gr2 gr2Var, int i) {
        super((byte) 0, false);
        this.d = gr2Var;
        Object obj = gr2.w;
        this.b = gr2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        gr2 gr2Var = this.d;
        if (i == -1 || i >= gr2Var.size() || !n3f.a(obj, gr2Var.g(this.c))) {
            Object obj2 = gr2.w;
            this.c = gr2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        gr2 gr2Var = this.d;
        Map d = gr2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return gr2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        gr2 gr2Var = this.d;
        Map d = gr2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            gr2Var.put(obj2, obj);
            return null;
        }
        Object l = gr2Var.l(i);
        int i2 = this.c;
        Object[] objArr = gr2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
