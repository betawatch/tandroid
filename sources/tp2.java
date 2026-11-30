// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class tp2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public tp2(vp2 vp2Var, byte b) {
        this.e = vp2Var;
        this.b = vp2Var.f;
        this.c = vp2Var.isEmpty() ? -1 : 0;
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
                vp2 vp2Var = (vp2) abstractMap;
                if (vp2Var.f != this.b) {
                    bg.b();
                    break;
                } else if (!hasNext()) {
                    d85.m();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < vp2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                vp2 vp2Var2 = (vp2) abstractMap;
                if (vp2Var2.f != this.b) {
                    bg.b();
                    break;
                } else if (!hasNext()) {
                    d85.m();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < vp2Var2.h ? i4 : -1;
                    break;
                }
            default:
                vp2 vp2Var3 = (vp2) abstractMap;
                if (vp2Var3.f != this.b) {
                    bg.b();
                    break;
                } else if (!hasNext()) {
                    d85.m();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < vp2Var3.h ? i6 : -1;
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
                vp2 vp2Var = (vp2) abstractMap;
                if (vp2Var.f != this.b) {
                    bg.b();
                    break;
                } else {
                    u0f.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = vp2.w;
                    vp2Var.remove(vp2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                vp2 vp2Var2 = (vp2) abstractMap;
                int i2 = vp2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    bg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        llb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = vp2Var2.d;
                        objArr.getClass();
                        vp2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                vp2 vp2Var3 = (vp2) abstractMap;
                int i5 = vp2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    bg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        llb.g("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = vp2Var3.d;
                        objArr2.getClass();
                        vp2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public tp2(vp2 vp2Var, char c) {
        this.e = vp2Var;
        this.b = vp2Var.f;
        this.c = vp2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public tp2(vp2 vp2Var) {
        this.e = vp2Var;
        this.b = vp2Var.f;
        this.c = vp2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
