// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            pb5.n();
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
            xpb.d("Call next() before removing an element.");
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
