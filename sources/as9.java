// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class as9 extends ds9 implements Iterator {
    public bs9 a;
    public bs9 b;
    public final /* synthetic */ byte c;

    public as9(bs9 bs9Var, bs9 bs9Var2, byte b) {
        this.c = b;
        this.a = bs9Var2;
        this.b = bs9Var;
    }

    @Override // ds9
    public final void a(bs9 bs9Var) {
        bs9 bs9Var2;
        bs9 bs9Var3 = this.a;
        bs9 bs9Var4 = null;
        if (bs9Var3 == bs9Var && bs9Var == this.b) {
            this.b = null;
            this.a = null;
            bs9Var3 = null;
        }
        bs9 bs9Var5 = bs9Var3;
        if (bs9Var3 == bs9Var) {
            switch (this.c) {
                case 0:
                    bs9Var2 = bs9Var3.d;
                    break;
                default:
                    bs9Var2 = bs9Var3.c;
                    break;
            }
            bs9Var5 = bs9Var2;
            this.a = bs9Var5;
        }
        bs9 bs9Var6 = this.b;
        if (bs9Var6 == bs9Var) {
            if (bs9Var6 != bs9Var5 && bs9Var5 != null) {
                bs9Var4 = b(bs9Var6);
            }
            this.b = bs9Var4;
        }
    }

    public final bs9 b(bs9 bs9Var) {
        switch (this.c) {
            case 0:
                return bs9Var.c;
            default:
                return bs9Var.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        bs9 bs9Var = this.b;
        bs9 bs9Var2 = this.a;
        this.b = (bs9Var == bs9Var2 || bs9Var2 == null) ? null : b(bs9Var);
        return bs9Var;
    }
}
