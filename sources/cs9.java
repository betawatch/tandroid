// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cs9 extends ds9 implements Iterator {
    public bs9 a;
    public boolean b = true;
    public final /* synthetic */ es9 c;

    public cs9(es9 es9Var) {
        this.c = es9Var;
    }

    @Override // ds9
    public final void a(bs9 bs9Var) {
        bs9 bs9Var2 = this.a;
        if (bs9Var == bs9Var2) {
            bs9 bs9Var3 = bs9Var2.d;
            this.a = bs9Var3;
            this.b = bs9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        bs9 bs9Var = this.a;
        return (bs9Var == null || bs9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            bs9 bs9Var = this.c.a;
            this.a = bs9Var;
            return bs9Var;
        }
        bs9 bs9Var2 = this.a;
        bs9 bs9Var3 = bs9Var2 != null ? bs9Var2.c : null;
        this.a = bs9Var3;
        return bs9Var3;
    }
}
