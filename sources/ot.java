// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ot implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ot(rt rtVar, byte b) {
        this(rtVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = rtVar;
                this(rtVar.c);
                break;
            default:
                this.e = rtVar;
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
            wd5.o();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((rt) obj).f(i);
                break;
            case 1:
                f = ((rt) obj).i(i);
                break;
            default:
                f = ((tt) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            wzb.b("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((rt) obj).g(i);
                break;
            case 1:
                ((rt) obj).g(i);
                break;
            default:
                ((tt) obj).f(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ot(tt ttVar) {
        this(ttVar.c);
        this.d = (byte) 2;
        this.e = ttVar;
    }

    public ot(int i) {
        this.a = i;
    }
}
