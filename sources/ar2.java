// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ar2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public ar2(cr2 cr2Var, byte b) {
        this.e = cr2Var;
        this.b = cr2Var.f;
        this.c = cr2Var.isEmpty() ? -1 : 0;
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
                cr2 cr2Var = (cr2) abstractMap;
                if (cr2Var.f != this.b) {
                    jg.b();
                    break;
                } else if (!hasNext()) {
                    w95.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < cr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                cr2 cr2Var2 = (cr2) abstractMap;
                if (cr2Var2.f != this.b) {
                    jg.b();
                    break;
                } else if (!hasNext()) {
                    w95.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < cr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                cr2 cr2Var3 = (cr2) abstractMap;
                if (cr2Var3.f != this.b) {
                    jg.b();
                    break;
                } else if (!hasNext()) {
                    w95.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < cr2Var3.h ? i6 : -1;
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
                cr2 cr2Var = (cr2) abstractMap;
                if (cr2Var.f != this.b) {
                    jg.b();
                    break;
                } else {
                    v2f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = cr2.w;
                    cr2Var.remove(cr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                cr2 cr2Var2 = (cr2) abstractMap;
                int i2 = cr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    jg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        knb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = cr2Var2.d;
                        objArr.getClass();
                        cr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                cr2 cr2Var3 = (cr2) abstractMap;
                int i5 = cr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    jg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        knb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = cr2Var3.d;
                        objArr2.getClass();
                        cr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public ar2(cr2 cr2Var, char c) {
        this.e = cr2Var;
        this.b = cr2Var.f;
        this.c = cr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public ar2(cr2 cr2Var) {
        this.e = cr2Var;
        this.b = cr2Var.f;
        this.c = cr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
