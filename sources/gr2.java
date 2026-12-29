// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class gr2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public gr2(ir2 ir2Var, byte b) {
        this.e = ir2Var;
        this.b = ir2Var.f;
        this.c = ir2Var.isEmpty() ? -1 : 0;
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
                ir2 ir2Var = (ir2) abstractMap;
                if (ir2Var.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    wa5.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < ir2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                ir2 ir2Var2 = (ir2) abstractMap;
                if (ir2Var2.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    wa5.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < ir2Var2.h ? i4 : -1;
                    break;
                }
            default:
                ir2 ir2Var3 = (ir2) abstractMap;
                if (ir2Var3.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    wa5.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < ir2Var3.h ? i6 : -1;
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
                ir2 ir2Var = (ir2) abstractMap;
                if (ir2Var.f != this.b) {
                    sh.c();
                    break;
                } else {
                    wyh.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = ir2.x;
                    ir2Var.remove(ir2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                ir2 ir2Var2 = (ir2) abstractMap;
                int i2 = ir2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    sh.c();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        rfe.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = ir2Var2.d;
                        objArr.getClass();
                        ir2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                ir2 ir2Var3 = (ir2) abstractMap;
                int i5 = ir2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    sh.c();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        rfe.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = ir2Var3.d;
                        objArr2.getClass();
                        ir2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public gr2(ir2 ir2Var, char c) {
        this.e = ir2Var;
        this.b = ir2Var.f;
        this.c = ir2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public gr2(ir2 ir2Var) {
        this.e = ir2Var;
        this.b = ir2Var.f;
        this.c = ir2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
