// default package

import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
            ad5.n();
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
            cub.b("Call next() before removing an element.");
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
                ((rt) obj).c(i);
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
