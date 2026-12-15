// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mt(pt ptVar, byte b) {
        this(ptVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ptVar;
                this(ptVar.c);
                break;
            default:
                this.e = ptVar;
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
            h95.p();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((pt) obj).f(i);
                break;
            case 1:
                f = ((pt) obj).i(i);
                break;
            default:
                f = ((rt) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            trb.b("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((pt) obj).g(i);
                break;
            case 1:
                ((pt) obj).g(i);
                break;
            default:
                ((rt) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mt(rt rtVar) {
        this(rtVar.c);
        this.d = (byte) 2;
        this.e = rtVar;
    }

    public mt(int i) {
        this.a = i;
    }
}
