// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class au2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public au2(cu2 cu2Var, byte b) {
        this.e = cu2Var;
        this.b = cu2Var.f;
        this.c = cu2Var.isEmpty() ? -1 : 0;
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
                cu2 cu2Var = (cu2) abstractMap;
                if (cu2Var.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    bf5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < cu2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                cu2 cu2Var2 = (cu2) abstractMap;
                if (cu2Var2.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    bf5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < cu2Var2.h ? i4 : -1;
                    break;
                }
            default:
                cu2 cu2Var3 = (cu2) abstractMap;
                if (cu2Var3.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    bf5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < cu2Var3.h ? i6 : -1;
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
                cu2 cu2Var = (cu2) abstractMap;
                if (cu2Var.f != this.b) {
                    wh.b();
                    break;
                } else {
                    tjf.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = cu2.w;
                    cu2Var.remove(cu2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                cu2 cu2Var2 = (cu2) abstractMap;
                int i2 = cu2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    wh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        qac.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = cu2Var2.d;
                        objArr.getClass();
                        cu2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                cu2 cu2Var3 = (cu2) abstractMap;
                int i5 = cu2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    wh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        qac.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = cu2Var3.d;
                        objArr2.getClass();
                        cu2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public au2(cu2 cu2Var, char c) {
        this.e = cu2Var;
        this.b = cu2Var.f;
        this.c = cu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public au2(cu2 cu2Var) {
        this.e = cu2Var;
        this.b = cu2Var.f;
        this.c = cu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
