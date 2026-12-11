// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a0a extends b0a implements Iterator {
    public zz9 a;
    public boolean b = true;
    public final /* synthetic */ c0a c;

    public a0a(c0a c0aVar) {
        this.c = c0aVar;
    }

    @Override // b0a
    public final void a(zz9 zz9Var) {
        zz9 zz9Var2 = this.a;
        if (zz9Var == zz9Var2) {
            zz9 zz9Var3 = zz9Var2.d;
            this.a = zz9Var3;
            this.b = zz9Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        zz9 zz9Var = this.a;
        return (zz9Var == null || zz9Var.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            zz9 zz9Var = this.c.a;
            this.a = zz9Var;
            return zz9Var;
        }
        zz9 zz9Var2 = this.a;
        zz9 zz9Var3 = zz9Var2 != null ? zz9Var2.c : null;
        this.a = zz9Var3;
        return zz9Var3;
    }
}
