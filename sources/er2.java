// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class er2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public er2(gr2 gr2Var, byte b) {
        this.e = gr2Var;
        this.b = gr2Var.f;
        this.c = gr2Var.isEmpty() ? -1 : 0;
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
                gr2 gr2Var = (gr2) abstractMap;
                if (gr2Var.f != this.b) {
                    pg.b();
                    break;
                } else if (!hasNext()) {
                    ka5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < gr2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                gr2 gr2Var2 = (gr2) abstractMap;
                if (gr2Var2.f != this.b) {
                    pg.b();
                    break;
                } else if (!hasNext()) {
                    ka5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < gr2Var2.h ? i4 : -1;
                    break;
                }
            default:
                gr2 gr2Var3 = (gr2) abstractMap;
                if (gr2Var3.f != this.b) {
                    pg.b();
                    break;
                } else if (!hasNext()) {
                    ka5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < gr2Var3.h ? i6 : -1;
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
                gr2 gr2Var = (gr2) abstractMap;
                if (gr2Var.f != this.b) {
                    pg.b();
                    break;
                } else {
                    u4f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = gr2.w;
                    gr2Var.remove(gr2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                gr2 gr2Var2 = (gr2) abstractMap;
                int i2 = gr2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    pg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        fpb.c("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = gr2Var2.d;
                        objArr.getClass();
                        gr2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                gr2 gr2Var3 = (gr2) abstractMap;
                int i5 = gr2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    pg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        fpb.c("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = gr2Var3.d;
                        objArr2.getClass();
                        gr2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public er2(gr2 gr2Var, char c) {
        this.e = gr2Var;
        this.b = gr2Var.f;
        this.c = gr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public er2(gr2 gr2Var) {
        this.e = gr2Var;
        this.b = gr2Var.f;
        this.c = gr2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
