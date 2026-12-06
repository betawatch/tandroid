// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class omd extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ gr2 d;

    public omd(gr2 gr2Var, int i) {
        super((byte) 1, false);
        this.d = gr2Var;
        Object[] objArr = gr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        gr2 gr2Var = this.d;
        if (i != -1 && i < gr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = gr2Var.d;
            objArr.getClass();
            if (nhf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = gr2.w;
        this.c = gr2Var.x(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        gr2 gr2Var = this.d;
        Map n = gr2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = gr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        gr2 gr2Var = this.d;
        Map n = gr2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            gr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = gr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = gr2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
