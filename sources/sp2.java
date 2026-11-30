// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class sp2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public sp2(up2 up2Var, byte b) {
        this.e = up2Var;
        this.b = up2Var.f;
        this.c = up2Var.isEmpty() ? -1 : 0;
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
                up2 up2Var = (up2) abstractMap;
                if (up2Var.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    kr5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < up2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                up2 up2Var2 = (up2) abstractMap;
                if (up2Var2.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    kr5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < up2Var2.h ? i4 : -1;
                    break;
                }
            default:
                up2 up2Var3 = (up2) abstractMap;
                if (up2Var3.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    kr5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < up2Var3.h ? i6 : -1;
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
                up2 up2Var = (up2) abstractMap;
                if (up2Var.f != this.b) {
                    ag.b();
                    break;
                } else {
                    yye.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = up2.w;
                    up2Var.remove(up2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                up2 up2Var2 = (up2) abstractMap;
                int i2 = up2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    ag.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        wtb.i("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = up2Var2.d;
                        objArr.getClass();
                        up2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                up2 up2Var3 = (up2) abstractMap;
                int i5 = up2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    ag.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        wtb.i("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = up2Var3.d;
                        objArr2.getClass();
                        up2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public sp2(up2 up2Var, char c) {
        this.e = up2Var;
        this.b = up2Var.f;
        this.c = up2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public sp2(up2 up2Var) {
        this.e = up2Var;
        this.b = up2Var.f;
        this.c = up2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
