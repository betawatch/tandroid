// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g81 implements Iterator {
    public final /* synthetic */ byte a = 5;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public g81(nnf nnfVar) {
        this.d = nnfVar;
        this.c = nnfVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                }
                break;
            case 1:
                if (this.b < this.c) {
                }
                break;
            case 2:
                if (this.b < this.c) {
                }
                break;
            case 3:
                if (this.b < this.c) {
                }
                break;
            case 4:
                if (this.b < this.c) {
                }
                break;
            default:
                if (this.b < this.c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i2 = this.b;
                if (i2 < i) {
                    this.b = i2 + 1;
                    return Byte.valueOf(((j81) obj).m(i2));
                }
                we5.n();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((nnf) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((h5g) obj).g(i4));
                }
                we5.n();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((vkg) obj).g(i5));
                }
                we5.n();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((xsg) obj).k(i6));
                }
                we5.n();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((aoh) obj).g(i7));
                }
                we5.n();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public g81(h5g h5gVar) {
        this.d = h5gVar;
        this.c = h5gVar.h();
    }

    public g81(vkg vkgVar) {
        this.d = vkgVar;
        this.c = vkgVar.k();
    }

    public g81(aoh aohVar) {
        this.d = aohVar;
        this.c = aohVar.h();
    }

    public g81(xsg xsgVar) {
        this.d = xsgVar;
        this.c = xsgVar.g();
    }

    public g81(j81 j81Var) {
        this.d = j81Var;
        this.c = j81Var.size();
    }
}
