// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dz9 extends ez9 implements Iterator {
    public cz9 a;
    public boolean b = true;
    public final /* synthetic */ fz9 c;

    public dz9(fz9 fz9Var) {
        this.c = fz9Var;
    }

    @Override // ez9
    public final void a(cz9 cz9Var) {
        cz9 cz9Var2 = this.a;
        if (cz9Var == cz9Var2) {
            cz9 cz9Var3 = cz9Var2.d;
            this.a = cz9Var3;
            this.b = cz9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        cz9 cz9Var = this.a;
        return (cz9Var == null || cz9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            cz9 cz9Var = this.c.a;
            this.a = cz9Var;
            return cz9Var;
        }
        cz9 cz9Var2 = this.a;
        cz9 cz9Var3 = cz9Var2 != null ? cz9Var2.c : null;
        this.a = cz9Var3;
        return cz9Var3;
    }
}
