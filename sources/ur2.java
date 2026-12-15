// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ur2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public ur2(wr2 wr2Var, byte b) {
        this.e = wr2Var;
        this.b = wr2Var.f;
        this.c = wr2Var.isEmpty() ? -1 : 0;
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
                wr2 wr2Var = (wr2) abstractMap;
                if (wr2Var.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    g95.p();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < wr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                wr2 wr2Var2 = (wr2) abstractMap;
                if (wr2Var2.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    g95.p();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < wr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                wr2 wr2Var3 = (wr2) abstractMap;
                if (wr2Var3.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    g95.p();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < wr2Var3.h ? i6 : -1;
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
                wr2 wr2Var = (wr2) abstractMap;
                if (wr2Var.f != this.b) {
                    vg.b();
                    break;
                } else {
                    k7f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = wr2.w;
                    wr2Var.remove(wr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                wr2 wr2Var2 = (wr2) abstractMap;
                int i2 = wr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    vg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        prb.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = wr2Var2.d;
                        objArr.getClass();
                        wr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                wr2 wr2Var3 = (wr2) abstractMap;
                int i5 = wr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    vg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        prb.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = wr2Var3.d;
                        objArr2.getClass();
                        wr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public ur2(wr2 wr2Var, char c) {
        this.e = wr2Var;
        this.b = wr2Var.f;
        this.c = wr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public ur2(wr2 wr2Var) {
        this.e = wr2Var;
        this.b = wr2Var.f;
        this.c = wr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
