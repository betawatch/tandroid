// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
            bf5.n();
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
            qac.g("Call next() before removing an element.");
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
