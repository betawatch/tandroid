// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class jr2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public jr2(lr2 lr2Var, byte b) {
        this.e = lr2Var;
        this.b = lr2Var.f;
        this.c = lr2Var.isEmpty() ? -1 : 0;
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
                lr2 lr2Var = (lr2) abstractMap;
                if (lr2Var.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    pb5.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < lr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                lr2 lr2Var2 = (lr2) abstractMap;
                if (lr2Var2.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    pb5.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < lr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                lr2 lr2Var3 = (lr2) abstractMap;
                if (lr2Var3.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    pb5.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < lr2Var3.h ? i6 : -1;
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
                lr2 lr2Var = (lr2) abstractMap;
                if (lr2Var.f != this.b) {
                    vg.b();
                    break;
                } else {
                    p5f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = lr2.w;
                    lr2Var.remove(lr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                lr2 lr2Var2 = (lr2) abstractMap;
                int i2 = lr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    vg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        bqb.d("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = lr2Var2.d;
                        objArr.getClass();
                        lr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                lr2 lr2Var3 = (lr2) abstractMap;
                int i5 = lr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    vg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        bqb.d("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = lr2Var3.d;
                        objArr2.getClass();
                        lr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public jr2(lr2 lr2Var, char c) {
        this.e = lr2Var;
        this.b = lr2Var.f;
        this.c = lr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public jr2(lr2 lr2Var) {
        this.e = lr2Var;
        this.b = lr2Var.f;
        this.c = lr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
