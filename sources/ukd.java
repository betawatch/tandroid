// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ukd extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ br2 d;

    public ukd(br2 br2Var, int i) {
        super((byte) 1, false);
        this.d = br2Var;
        Object[] objArr = br2Var.d;
        objArr.getClass();
        this.b = objArr[i];
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        br2 br2Var = this.d;
        if (i != -1 && i < br2Var.size()) {
            int i2 = this.c;
            Object[] objArr = br2Var.d;
            objArr.getClass();
            if (pff.a(obj, objArr[i2])) {
                return;
            }
        }
        Object obj2 = br2.w;
        this.c = br2Var.x(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        br2 br2Var = this.d;
        Map n = br2Var.n();
        if (n != null) {
            return n.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        Object[] objArr = br2Var.e;
        objArr.getClass();
        return objArr[i];
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        br2 br2Var = this.d;
        Map n = br2Var.n();
        Object obj2 = this.b;
        if (n != null) {
            return n.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            br2Var.put(obj2, obj);
            return null;
        }
        Object[] objArr = br2Var.e;
        objArr.getClass();
        Object obj3 = objArr[i];
        int i2 = this.c;
        Object[] objArr2 = br2Var.e;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj3;
    }
}
