// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class qp2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public qp2(sp2 sp2Var, byte b) {
        this.e = sp2Var;
        this.b = sp2Var.f;
        this.c = sp2Var.isEmpty() ? -1 : 0;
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
                sp2 sp2Var = (sp2) abstractMap;
                if (sp2Var.f != this.b) {
                    uh.c();
                    break;
                } else if (!hasNext()) {
                    c85.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < sp2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                sp2 sp2Var2 = (sp2) abstractMap;
                if (sp2Var2.f != this.b) {
                    uh.c();
                    break;
                } else if (!hasNext()) {
                    c85.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < sp2Var2.h ? i4 : -1;
                    break;
                }
            default:
                sp2 sp2Var3 = (sp2) abstractMap;
                if (sp2Var3.f != this.b) {
                    uh.c();
                    break;
                } else if (!hasNext()) {
                    c85.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < sp2Var3.h ? i6 : -1;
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
                sp2 sp2Var = (sp2) abstractMap;
                if (sp2Var.f != this.b) {
                    uh.c();
                    break;
                } else {
                    a7i.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = sp2.x;
                    sp2Var.remove(sp2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                sp2 sp2Var2 = (sp2) abstractMap;
                int i2 = sp2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    uh.c();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        une.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = sp2Var2.d;
                        objArr.getClass();
                        sp2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                sp2 sp2Var3 = (sp2) abstractMap;
                int i5 = sp2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    uh.c();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        une.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = sp2Var3.d;
                        objArr2.getClass();
                        sp2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public qp2(sp2 sp2Var, char c) {
        this.e = sp2Var;
        this.b = sp2Var.f;
        this.c = sp2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public qp2(sp2 sp2Var) {
        this.e = sp2Var;
        this.b = sp2Var.f;
        this.c = sp2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
