// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mu implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mu(pu puVar, byte b) {
        this(puVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = puVar;
                this(puVar.c);
                break;
            default:
                this.e = puVar;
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
            we5.n();
            return null;
        }
        int i = this.b;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f = ((pu) obj).f(i);
                break;
            case 1:
                f = ((pu) obj).i(i);
                break;
            default:
                f = ((ru) obj).b[i];
                break;
        }
        this.b++;
        this.c = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            ujd.b("Call next() before removing an element.");
            return;
        }
        int i = this.b - 1;
        this.b = i;
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((pu) obj).g(i);
                break;
            case 1:
                ((pu) obj).g(i);
                break;
            default:
                ((ru) obj).c(i);
                break;
        }
        this.a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mu(ru ruVar) {
        this(ruVar.c);
        this.d = (byte) 2;
        this.e = ruVar;
    }

    public mu(int i) {
        this.a = i;
    }
}
