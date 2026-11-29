// default package

import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fv9 extends gv9 implements Iterator {
    public ev9 a;
    public boolean b = true;
    public final /* synthetic */ hv9 c;

    public fv9(hv9 hv9Var) {
        this.c = hv9Var;
    }

    @Override // gv9
    public final void a(ev9 ev9Var) {
        ev9 ev9Var2 = this.a;
        if (ev9Var == ev9Var2) {
            ev9 ev9Var3 = ev9Var2.d;
            this.a = ev9Var3;
            this.b = ev9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        ev9 ev9Var = this.a;
        return (ev9Var == null || ev9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            ev9 ev9Var = this.c.a;
            this.a = ev9Var;
            return ev9Var;
        }
        ev9 ev9Var2 = this.a;
        ev9 ev9Var3 = ev9Var2 != null ? ev9Var2.c : null;
        this.a = ev9Var3;
        return ev9Var3;
    }
}
