// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ls implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ls(os osVar, byte b) {
        this(osVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = osVar;
                this(osVar.c);
                break;
            default:
                this.e = osVar;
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
            a95.m();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((os) obj).f(i);
                break;
            case 1:
                f = ((os) obj).i(i);
                break;
            default:
                f = ((qs) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            rmb.g("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((os) obj).g(i);
                break;
            case 1:
                ((os) obj).g(i);
                break;
            default:
                ((qs) obj).h(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ls(qs qsVar) {
        this(qsVar.c);
        this.d = (byte) 2;
        this.e = qsVar;
    }

    public ls(int i) {
        this.a = i;
    }
}
