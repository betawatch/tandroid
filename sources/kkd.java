// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kkd extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ cr2 d;

    public kkd(cr2 cr2Var, int i) {
        super((byte) 2, false);
        this.d = cr2Var;
        Object[] objArr = cr2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        cr2 cr2Var = this.d;
        if (i != -1 && i < cr2Var.size()) {
            int i2 = this.c;
            Object[] objArr = cr2Var.d;
            objArr.getClass();
            if (pef.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = cr2.w;
        this.c = cr2Var.s(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        cr2 cr2Var = this.d;
        Map m = cr2Var.m();
        if (m != null) {
            return m.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = cr2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        cr2 cr2Var = this.d;
        Map m = cr2Var.m();
        Object obj2 = this.b;
        if (m != null) {
            return m.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            cr2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = cr2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        objArr[i] = obj;
        return obj3;
    }
}
