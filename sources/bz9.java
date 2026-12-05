// default package

import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bz9 extends ez9 implements Iterator {
    public cz9 a;
    public cz9 b;
    public final /* synthetic */ byte c;

    public bz9(cz9 cz9Var, cz9 cz9Var2, byte b) {
        this.c = b;
        this.a = cz9Var2;
        this.b = cz9Var;
    }

    @Override // ez9
    public final void a(cz9 cz9Var) {
        cz9 cz9Var2;
        cz9 cz9Var3 = this.a;
        cz9 cz9Var4 = null;
        if (cz9Var3 == cz9Var && cz9Var == this.b) {
            this.b = null;
            this.a = null;
            cz9Var3 = null;
        }
        cz9 cz9Var5 = cz9Var3;
        if (cz9Var3 == cz9Var) {
            switch (this.c) {
                case 0:
                    cz9Var2 = cz9Var3.d;
                    break;
                default:
                    cz9Var2 = cz9Var3.c;
                    break;
            }
            cz9Var5 = cz9Var2;
            this.a = cz9Var5;
        }
        cz9 cz9Var6 = this.b;
        if (cz9Var6 == cz9Var) {
            if (cz9Var6 != cz9Var5 && cz9Var5 != null) {
                cz9Var4 = b(cz9Var6);
            }
            this.b = cz9Var4;
        }
    }

    public final cz9 b(cz9 cz9Var) {
        switch (this.c) {
            case 0:
                return cz9Var.c;
            default:
                return cz9Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        cz9 cz9Var = this.b;
        cz9 cz9Var2 = this.a;
        this.b = (cz9Var == cz9Var2 || cz9Var2 == null) ? null : b(cz9Var);
        return cz9Var;
    }
}
