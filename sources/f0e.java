// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f0e extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ eu2 d;

    public f0e(eu2 eu2Var, int i) {
        super((byte) 2, false);
        this.d = eu2Var;
        Object[] objArr = eu2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        eu2 eu2Var = this.d;
        if (i != -1 && i < eu2Var.size()) {
            int i2 = this.c;
            Object[] objArr = eu2Var.d;
            objArr.getClass();
            if (ruf.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = eu2.w;
        this.c = eu2Var.s(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        eu2 eu2Var = this.d;
        Map m = eu2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = eu2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        eu2 eu2Var = this.d;
        Map m = eu2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            eu2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = eu2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
