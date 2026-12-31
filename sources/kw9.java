// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kw9 extends lw9 implements Iterator {
    public jw9 a;
    public boolean b = true;
    public final /* synthetic */ mw9 c;

    public kw9(mw9 mw9Var) {
        this.c = mw9Var;
    }

    @Override // lw9
    public final void a(jw9 jw9Var) {
        jw9 jw9Var2 = this.a;
        if (jw9Var == jw9Var2) {
            jw9 jw9Var3 = jw9Var2.d;
            this.a = jw9Var3;
            this.b = jw9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        jw9 jw9Var = this.a;
        return (jw9Var == null || jw9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            jw9 jw9Var = this.c.a;
            this.a = jw9Var;
            return jw9Var;
        }
        jw9 jw9Var2 = this.a;
        jw9 jw9Var3 = jw9Var2 != null ? jw9Var2.c : null;
        this.a = jw9Var3;
        return jw9Var3;
    }
}
