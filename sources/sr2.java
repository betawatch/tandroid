// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class sr2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public sr2(ur2 ur2Var, byte b) {
        this.e = ur2Var;
        this.b = ur2Var.f;
        this.c = ur2Var.isEmpty() ? -1 : 0;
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
                ur2 ur2Var = (ur2) abstractMap;
                if (ur2Var.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    ad5.n();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < ur2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                ur2 ur2Var2 = (ur2) abstractMap;
                if (ur2Var2.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    ad5.n();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < ur2Var2.h ? i4 : -1;
                    break;
                }
            default:
                ur2 ur2Var3 = (ur2) abstractMap;
                if (ur2Var3.f != this.b) {
                    vg.b();
                    break;
                } else if (!hasNext()) {
                    ad5.n();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < ur2Var3.h ? i6 : -1;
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
                ur2 ur2Var = (ur2) abstractMap;
                if (ur2Var.f != this.b) {
                    vg.b();
                    break;
                } else {
                    vaf.o("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = ur2.w;
                    ur2Var.remove(ur2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                ur2 ur2Var2 = (ur2) abstractMap;
                int i2 = ur2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    vg.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        cub.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = ur2Var2.d;
                        objArr.getClass();
                        ur2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                ur2 ur2Var3 = (ur2) abstractMap;
                int i5 = ur2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    vg.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        cub.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = ur2Var3.d;
                        objArr2.getClass();
                        ur2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public sr2(ur2 ur2Var, char c) {
        this.e = ur2Var;
        this.b = ur2Var.f;
        this.c = ur2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public sr2(ur2 ur2Var) {
        this.e = ur2Var;
        this.b = ur2Var.f;
        this.c = ur2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
