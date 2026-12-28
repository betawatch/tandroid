// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fr2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public fr2(hr2 hr2Var, byte b) {
        this.e = hr2Var;
        this.b = hr2Var.f;
        this.c = hr2Var.isEmpty() ? -1 : 0;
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
                hr2 hr2Var = (hr2) abstractMap;
                if (hr2Var.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    ua5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < hr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                hr2 hr2Var2 = (hr2) abstractMap;
                if (hr2Var2.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    ua5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < hr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                hr2 hr2Var3 = (hr2) abstractMap;
                if (hr2Var3.f != this.b) {
                    sh.c();
                    break;
                } else if (!hasNext()) {
                    ua5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < hr2Var3.h ? i6 : -1;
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
                hr2 hr2Var = (hr2) abstractMap;
                if (hr2Var.f != this.b) {
                    sh.c();
                    break;
                } else {
                    evh.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = hr2.x;
                    hr2Var.remove(hr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                hr2 hr2Var2 = (hr2) abstractMap;
                int i2 = hr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    sh.c();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        vce.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = hr2Var2.d;
                        objArr.getClass();
                        hr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                hr2 hr2Var3 = (hr2) abstractMap;
                int i5 = hr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    sh.c();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        vce.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = hr2Var3.d;
                        objArr2.getClass();
                        hr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public fr2(hr2 hr2Var, char c) {
        this.e = hr2Var;
        this.b = hr2Var.f;
        this.c = hr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public fr2(hr2 hr2Var) {
        this.e = hr2Var;
        this.b = hr2Var.f;
        this.c = hr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
