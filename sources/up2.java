// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class up2 extends n3 {
    public final Object b;
    public int c;
    public final /* synthetic */ vp2 d;

    public up2(vp2 vp2Var, int i) {
        super((byte) 0, false);
        this.d = vp2Var;
        Object obj = vp2.w;
        this.b = vp2Var.g(i);
        this.c = i;
    }

    public final void a() {
        int i = this.c;
        Object obj = this.b;
        vp2 vp2Var = this.d;
        if (i == -1 || i >= vp2Var.size() || !mze.a(obj, vp2Var.g(this.c))) {
            Object obj2 = vp2.w;
            this.c = vp2Var.f(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        vp2 vp2Var = this.d;
        Map d = vp2Var.d();
        if (d != null) {
            return d.get(this.b);
        }
        a();
        int i = this.c;
        if (i == -1) {
            return null;
        }
        return vp2Var.l(i);
    }

    @Override // n3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        vp2 vp2Var = this.d;
        Map d = vp2Var.d();
        Object obj2 = this.b;
        if (d != null) {
            return d.put(obj2, obj);
        }
        a();
        int i = this.c;
        if (i == -1) {
            vp2Var.put(obj2, obj);
            return null;
        }
        Object l = vp2Var.l(i);
        int i2 = this.c;
        Object[] objArr = vp2Var.e;
        Objects.requireNonNull(objArr);
        objArr[i2] = obj;
        return l;
    }
}
