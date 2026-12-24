// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class cu2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public cu2(eu2 eu2Var, byte b) {
        this.e = eu2Var;
        this.b = eu2Var.f;
        this.c = eu2Var.isEmpty() ? -1 : 0;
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
                eu2 eu2Var = (eu2) abstractMap;
                if (eu2Var.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    ff5.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < eu2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                eu2 eu2Var2 = (eu2) abstractMap;
                if (eu2Var2.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    ff5.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < eu2Var2.h ? i4 : -1;
                    break;
                }
            default:
                eu2 eu2Var3 = (eu2) abstractMap;
                if (eu2Var3.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    ff5.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < eu2Var3.h ? i6 : -1;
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
                eu2 eu2Var = (eu2) abstractMap;
                if (eu2Var.f != this.b) {
                    wh.b();
                    break;
                } else {
                    alf.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = eu2.w;
                    eu2Var.remove(eu2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                eu2 eu2Var2 = (eu2) abstractMap;
                int i2 = eu2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    wh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        w5c.h("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = eu2Var2.d;
                        objArr.getClass();
                        eu2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                eu2 eu2Var3 = (eu2) abstractMap;
                int i5 = eu2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    wh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        w5c.h("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = eu2Var3.d;
                        objArr2.getClass();
                        eu2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public cu2(eu2 eu2Var, char c) {
        this.e = eu2Var;
        this.b = eu2Var.f;
        this.c = eu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public cu2(eu2 eu2Var) {
        this.e = eu2Var;
        this.b = eu2Var.f;
        this.c = eu2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
