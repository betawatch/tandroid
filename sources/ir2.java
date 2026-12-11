// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ir2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public ir2(kr2 kr2Var, byte b) {
        this.e = kr2Var;
        this.b = kr2Var.f;
        this.c = kr2Var.isEmpty() ? -1 : 0;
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
                kr2 kr2Var = (kr2) abstractMap;
                if (kr2Var.f != this.b) {
                    ug.b();
                    break;
                } else if (!hasNext()) {
                    pb5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < kr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                kr2 kr2Var2 = (kr2) abstractMap;
                if (kr2Var2.f != this.b) {
                    ug.b();
                    break;
                } else if (!hasNext()) {
                    pb5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < kr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                kr2 kr2Var3 = (kr2) abstractMap;
                if (kr2Var3.f != this.b) {
                    ug.b();
                    break;
                } else if (!hasNext()) {
                    pb5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < kr2Var3.h ? i6 : -1;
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
                kr2 kr2Var = (kr2) abstractMap;
                if (kr2Var.f != this.b) {
                    ug.b();
                    break;
                } else {
                    g5f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = kr2.w;
                    kr2Var.remove(kr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                kr2 kr2Var2 = (kr2) abstractMap;
                int i2 = kr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    ug.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        xpb.d("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = kr2Var2.d;
                        objArr.getClass();
                        kr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                kr2 kr2Var3 = (kr2) abstractMap;
                int i5 = kr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    ug.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        xpb.d("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = kr2Var3.d;
                        objArr2.getClass();
                        kr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public ir2(kr2 kr2Var, char c) {
        this.e = kr2Var;
        this.b = kr2Var.f;
        this.c = kr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public ir2(kr2 kr2Var) {
        this.e = kr2Var;
        this.b = kr2Var.f;
        this.c = kr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
