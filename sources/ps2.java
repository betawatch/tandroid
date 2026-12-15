// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ps2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public et2 f;
    public final HashSet g;

    public ps2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(n99.a(cls));
        for (Class cls2 : clsArr) {
            n7f.a(cls2, "Null interface");
            this.b.add(n99.a(cls2));
        }
    }

    public final void a(lh3 lh3Var) {
        if (this.b.contains(lh3Var.a)) {
            hi6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(lh3Var);
        }
    }

    public final qs2 b() {
        if (!(this.f != null)) {
            trb.b("Missing required property: factory.");
            return null;
        }
        return new qs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            trb.b("Instantiation type has already been set.");
        }
    }

    public ps2(n99 n99Var, n99... n99VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(n99Var);
        for (n99 n99Var2 : n99VarArr) {
            n7f.a(n99Var2, "Null interface");
        }
        Collections.addAll(this.b, n99VarArr);
    }
}
