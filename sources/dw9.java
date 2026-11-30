// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dw9 extends ew9 implements Iterator {
    public cw9 a;
    public boolean b = true;
    public final /* synthetic */ fw9 c;

    public dw9(fw9 fw9Var) {
        this.c = fw9Var;
    }

    @Override // ew9
    public final void a(cw9 cw9Var) {
        cw9 cw9Var2 = this.a;
        if (cw9Var == cw9Var2) {
            cw9 cw9Var3 = cw9Var2.d;
            this.a = cw9Var3;
            this.b = cw9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        cw9 cw9Var = this.a;
        return (cw9Var == null || cw9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            cw9 cw9Var = this.c.a;
            this.a = cw9Var;
            return cw9Var;
        }
        cw9 cw9Var2 = this.a;
        cw9 cw9Var3 = cw9Var2 != null ? cw9Var2.c : null;
        this.a = cw9Var3;
        return cw9Var3;
    }
}
