// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pq2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public pq2(rq2 rq2Var, byte b) {
        this.e = rq2Var;
        this.b = rq2Var.f;
        this.c = rq2Var.isEmpty() ? -1 : 0;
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
                rq2 rq2Var = (rq2) abstractMap;
                if (rq2Var.f != this.b) {
                    bh.b();
                    break;
                } else if (!hasNext()) {
                    no5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < rq2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                rq2 rq2Var2 = (rq2) abstractMap;
                if (rq2Var2.f != this.b) {
                    bh.b();
                    break;
                } else if (!hasNext()) {
                    no5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < rq2Var2.h ? i4 : -1;
                    break;
                }
            default:
                rq2 rq2Var3 = (rq2) abstractMap;
                if (rq2Var3.f != this.b) {
                    bh.b();
                    break;
                } else if (!hasNext()) {
                    no5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < rq2Var3.h ? i6 : -1;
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
                rq2 rq2Var = (rq2) abstractMap;
                if (rq2Var.f != this.b) {
                    bh.b();
                    break;
                } else {
                    kze.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = rq2.w;
                    rq2Var.remove(rq2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                rq2 rq2Var2 = (rq2) abstractMap;
                int i2 = rq2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    bh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        okb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = rq2Var2.d;
                        objArr.getClass();
                        rq2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                rq2 rq2Var3 = (rq2) abstractMap;
                int i5 = rq2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    bh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        okb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = rq2Var3.d;
                        objArr2.getClass();
                        rq2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public pq2(rq2 rq2Var, char c) {
        this.e = rq2Var;
        this.b = rq2Var.f;
        this.c = rq2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public pq2(rq2 rq2Var) {
        this.e = rq2Var;
        this.b = rq2Var.f;
        this.c = rq2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
