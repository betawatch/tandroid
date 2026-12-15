// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fnd extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ wr2 d;

    public fnd(wr2 wr2Var, int i) {
        super((byte) 2, false);
        this.d = wr2Var;
        Object[] objArr = wr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        wr2 wr2Var = this.d;
        if (i != -1 && i < wr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = wr2Var.d;
            objArr.getClass();
            if (nhf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = wr2.w;
        this.c = wr2Var.s(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        wr2 wr2Var = this.d;
        Map m = wr2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = wr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        wr2 wr2Var = this.d;
        Map m = wr2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            wr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = wr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
