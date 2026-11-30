// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ms implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ms(ps psVar, byte b) {
        this(psVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = psVar;
                this(psVar.c);
                break;
            default:
                this.e = psVar;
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
            d85.m();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((ps) obj).f(i);
                break;
            case 1:
                f = ((ps) obj).i(i);
                break;
            default:
                f = ((rs) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            llb.g("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((ps) obj).g(i);
                break;
            case 1:
                ((ps) obj).g(i);
                break;
            default:
                ((rs) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ms(rs rsVar) {
        this(rsVar.c);
        this.d = (byte) 2;
        this.e = rsVar;
    }

    public ms(int i) {
        this.a = i;
    }
}
