// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ur2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public js2 f;
    public final HashSet g;

    public ur2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(s59.a(cls));
        for (Class cls2 : clsArr) {
            w2f.a(cls2, "Null interface");
            this.b.add(s59.a(cls2));
        }
    }

    public final void a(pg3 pg3Var) {
        if (this.b.contains(pg3Var.a)) {
            nf6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(pg3Var);
        }
    }

    public final vr2 b() {
        if (!(this.f != null)) {
            jnb.g("Missing required property: factory.");
            return null;
        }
        return new vr2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            jnb.g("Instantiation type has already been set.");
        }
    }

    public ur2(s59 s59Var, s59... s59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(s59Var);
        for (s59 s59Var2 : s59VarArr) {
            w2f.a(s59Var2, "Null interface");
        }
        Collections.addAll(this.b, s59VarArr);
    }
}
