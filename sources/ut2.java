// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ut2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public ut2(wt2 wt2Var, byte b) {
        this.e = wt2Var;
        this.b = wt2Var.f;
        this.c = wt2Var.isEmpty() ? -1 : 0;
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
                wt2 wt2Var = (wt2) abstractMap;
                if (wt2Var.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    ye5.p();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < wt2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                wt2 wt2Var2 = (wt2) abstractMap;
                if (wt2Var2.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    ye5.p();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < wt2Var2.h ? i4 : -1;
                    break;
                }
            default:
                wt2 wt2Var3 = (wt2) abstractMap;
                if (wt2Var3.f != this.b) {
                    vh.b();
                    break;
                } else if (!hasNext()) {
                    ye5.p();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < wt2Var3.h ? i6 : -1;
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
                wt2 wt2Var = (wt2) abstractMap;
                if (wt2Var.f != this.b) {
                    vh.b();
                    break;
                } else {
                    i4h.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = wt2.w;
                    wt2Var.remove(wt2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                wt2 wt2Var2 = (wt2) abstractMap;
                int i2 = wt2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    vh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        dld.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = wt2Var2.d;
                        objArr.getClass();
                        wt2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                wt2 wt2Var3 = (wt2) abstractMap;
                int i5 = wt2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    vh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        dld.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = wt2Var3.d;
                        objArr2.getClass();
                        wt2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public ut2(wt2 wt2Var, char c) {
        this.e = wt2Var;
        this.b = wt2Var.f;
        this.c = wt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public ut2(wt2 wt2Var) {
        this.e = wt2Var;
        this.b = wt2Var.f;
        this.c = wt2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
