// default package

import java.util.AbstractMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class uo2 implements Iterator {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ AbstractMap e;

    public uo2(wo2 wo2Var, byte b) {
        this.e = wo2Var;
        this.b = wo2Var.f;
        this.c = wo2Var.isEmpty() ? -1 : 0;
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
                wo2 wo2Var = (wo2) abstractMap;
                if (wo2Var.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    g65.o();
                    break;
                } else {
                    int i = this.c;
                    this.d = i;
                    obj = a(i);
                    int i2 = this.c + 1;
                    this.c = i2 < wo2Var.h ? i2 : -1;
                    break;
                }
            case 1:
                wo2 wo2Var2 = (wo2) abstractMap;
                if (wo2Var2.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    g65.o();
                    break;
                } else {
                    int i3 = this.c;
                    this.d = i3;
                    obj = b(i3);
                    int i4 = this.c + 1;
                    this.c = i4 < wo2Var2.h ? i4 : -1;
                    break;
                }
            default:
                wo2 wo2Var3 = (wo2) abstractMap;
                if (wo2Var3.f != this.b) {
                    wh.b();
                    break;
                } else if (!hasNext()) {
                    g65.o();
                    break;
                } else {
                    int i5 = this.c;
                    this.d = i5;
                    obj = b(i5);
                    int i6 = this.c + 1;
                    this.c = i6 < wo2Var3.h ? i6 : -1;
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
                wo2 wo2Var = (wo2) abstractMap;
                if (wo2Var.f != this.b) {
                    wh.b();
                    break;
                } else {
                    d7i.p("no calls to next() since the last call to remove()", this.d >= 0);
                    this.b += 32;
                    int i = this.d;
                    Object obj = wo2.x;
                    wo2Var.remove(wo2Var.g(i));
                    this.c--;
                    this.d = -1;
                    break;
                }
            case 1:
                wo2 wo2Var2 = (wo2) abstractMap;
                int i2 = wo2Var2.f;
                int i3 = this.b;
                if (i2 != i3) {
                    wh.b();
                    break;
                } else {
                    int i4 = this.d;
                    if (!(i4 >= 0)) {
                        fce.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i3 + 32;
                        Object[] objArr = wo2Var2.d;
                        objArr.getClass();
                        wo2Var2.remove(objArr[i4]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
            default:
                wo2 wo2Var3 = (wo2) abstractMap;
                int i5 = wo2Var3.f;
                int i6 = this.b;
                if (i5 != i6) {
                    wh.b();
                    break;
                } else {
                    int i7 = this.d;
                    if (!(i7 >= 0)) {
                        fce.b("no calls to next() since the last call to remove()");
                        break;
                    } else {
                        this.b = i6 + 32;
                        Object[] objArr2 = wo2Var3.d;
                        objArr2.getClass();
                        wo2Var3.remove(objArr2[i7]);
                        this.c--;
                        this.d = -1;
                        break;
                    }
                }
        }
    }

    public uo2(wo2 wo2Var, char c) {
        this.e = wo2Var;
        this.b = wo2Var.f;
        this.c = wo2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }

    public uo2(wo2 wo2Var) {
        this.e = wo2Var;
        this.b = wo2Var.f;
        this.c = wo2Var.isEmpty() ? -1 : 0;
        this.d = -1;
    }
}
