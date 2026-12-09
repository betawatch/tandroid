// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lt(ot otVar, byte b) {
        this(otVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = otVar;
                this(otVar.c);
                break;
            default:
                this.e = otVar;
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
            pb5.o();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((ot) obj).f(i);
                break;
            case 1:
                f = ((ot) obj).i(i);
                break;
            default:
                f = ((qt) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            bqb.d("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((ot) obj).g(i);
                break;
            case 1:
                ((ot) obj).g(i);
                break;
            default:
                ((qt) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lt(qt qtVar) {
        this(qtVar.c);
        this.d = (byte) 2;
        this.e = qtVar;
    }

    public lt(int i) {
        this.a = i;
    }
}
