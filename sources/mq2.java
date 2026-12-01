// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class mq2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public mq2(oq2 oq2Var, byte b) {
        this.e = oq2Var;
        this.b = oq2Var.f;
        this.c = oq2Var.isEmpty() ? -1 : 0;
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
                oq2 oq2Var = (oq2) abstractMap;
                if (oq2Var.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    a95.m();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < oq2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                oq2 oq2Var2 = (oq2) abstractMap;
                if (oq2Var2.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    a95.m();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < oq2Var2.h ? i4 : -1;
                    break;
                }
            default:
                oq2 oq2Var3 = (oq2) abstractMap;
                if (oq2Var3.f != this.b) {
                    ag.b();
                    break;
                } else if (!hasNext()) {
                    a95.m();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < oq2Var3.h ? i6 : -1;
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
                oq2 oq2Var = (oq2) abstractMap;
                if (oq2Var.f != this.b) {
                    ag.b();
                    break;
                } else {
                    y1f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = oq2.w;
                    oq2Var.remove(oq2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                oq2 oq2Var2 = (oq2) abstractMap;
                int i2 = oq2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    ag.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        rmb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = oq2Var2.d;
                        objArr.getClass();
                        oq2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                oq2 oq2Var3 = (oq2) abstractMap;
                int i5 = oq2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    ag.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        rmb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = oq2Var3.d;
                        objArr2.getClass();
                        oq2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public mq2(oq2 oq2Var, char c) {
        this.e = oq2Var;
        this.b = oq2Var.f;
        this.c = oq2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public mq2(oq2 oq2Var) {
        this.e = oq2Var;
        this.b = oq2Var.f;
        this.c = oq2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
