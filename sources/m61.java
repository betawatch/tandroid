// default package

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m61 implements Iterator {
    public final /* synthetic */ byte a = 2;
    public int b = 0;
    public final int c;
    public final /* synthetic */ Object d;

    public m61(mqg mqgVar) {
        this.d = mqgVar;
        this.c = mqgVar.size();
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
                    return Byte.valueOf(((p61) obj).m(i2));
                }
                g65.o();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((mqg) obj).h(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((e8h) obj).g(i4));
                }
                g65.o();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((tnh) obj).g(i5));
                }
                g65.o();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((uvh) obj).k(i6));
                }
                g65.o();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((vqi) obj).g(i7));
                }
                g65.o();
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

    public m61(e8h e8hVar) {
        this.d = e8hVar;
        this.c = e8hVar.h();
    }

    public m61(tnh tnhVar) {
        this.d = tnhVar;
        this.c = tnhVar.k();
    }

    public m61(vqi vqiVar) {
        this.d = vqiVar;
        this.c = vqiVar.h();
    }

    public m61(uvh uvhVar) {
        this.d = uvhVar;
        this.c = uvhVar.g();
    }

    public m61(p61 p61Var) {
        this.d = p61Var;
        this.c = p61Var.size();
    }
}
