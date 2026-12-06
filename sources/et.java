// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class et implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public et(ht htVar, byte b) {
        this(htVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = htVar;
                this(htVar.c);
                break;
            default:
                this.e = htVar;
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
            ka5.n();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((ht) obj).f(i);
                break;
            case 1:
                f = ((ht) obj).i(i);
                break;
            default:
                f = ((kt) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            fpb.c("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((ht) obj).g(i);
                break;
            case 1:
                ((ht) obj).g(i);
                break;
            default:
                ((kt) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public et(kt ktVar) {
        this(ktVar.c);
        this.d = (byte) 2;
        this.e = ktVar;
    }

    public et(int i) {
        this.a = i;
    }
}
