// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ou implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ou(ru ruVar, byte b) {
        this(ruVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ruVar;
                this(ruVar.c);
                break;
            default:
                this.e = ruVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f;
        if (!hasNext()) {
            ff5.o();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((ru) obj).f(i);
                break;
            case 1:
                f = ((ru) obj).i(i);
                break;
            default:
                f = ((tu) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            w5c.h("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((ru) obj).g(i);
                break;
            case 1:
                ((ru) obj).g(i);
                break;
            default:
                ((tu) obj).c(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ou(tu tuVar) {
        this(tuVar.c);
        this.d = (byte) 2;
        this.e = tuVar;
    }

    public ou(int i) {
        this.a = i;
    }
}
