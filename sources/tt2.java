// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tt2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public tt2(vt2 vt2Var, byte b) {
        this.e = vt2Var;
        this.b = vt2Var.f;
        this.c = vt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public abstract Object a(int i);

    public abstract Object b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.c >= 0) {
                }
                break;
            case 1:
                if (this.c >= 0) {
                }
                break;
            default:
                if (this.c >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        AbstractMap abstractMap = this.e;
        Object obj = null;
        switch (b) {
            case 0:
                vt2 vt2Var = (vt2) abstractMap;
                if (vt2Var.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    we5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < vt2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                vt2 vt2Var2 = (vt2) abstractMap;
                if (vt2Var2.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    we5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < vt2Var2.h ? i4 : -1;
                    break;
                }
            default:
                vt2 vt2Var3 = (vt2) abstractMap;
                if (vt2Var3.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    we5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < vt2Var3.h ? i6 : -1;
                    break;
                }
        }
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.a;
        AbstractMap abstractMap = this.e;
        switch (b) {
            case 0:
                vt2 vt2Var = (vt2) abstractMap;
                if (vt2Var.f != this.b) {
                    vh.b();
                    break;
                } else {
                    v2h.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = vt2.w;
                    vt2Var.remove(vt2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                vt2 vt2Var2 = (vt2) abstractMap;
                int i2 = vt2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    vh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        ujd.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = vt2Var2.d;
                        objArr.getClass();
                        vt2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                vt2 vt2Var3 = (vt2) abstractMap;
                int i5 = vt2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    vh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        ujd.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = vt2Var3.d;
                        objArr2.getClass();
                        vt2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public tt2(vt2 vt2Var, char c) {
        this.e = vt2Var;
        this.b = vt2Var.f;
        this.c = vt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public tt2(vt2 vt2Var) {
        this.e = vt2Var;
        this.b = vt2Var.f;
        this.c = vt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
