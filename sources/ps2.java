// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        hashSet.add(j99.a(cls));
        for (Class cls2 : clsArr) {
            b7f.a(cls2, "Null interface");
            this.b.add(j99.a(cls2));
        }
    }

    public final void a(lh3 lh3Var) {
        if (this.b.contains(lh3Var.a)) {
            ei6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(lh3Var);
        }
    }

    public final qs2 b() {
        if (!(this.f != null)) {
            irb.b("Missing required property: factory.");
            return null;
        }
        return new qs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            irb.b("Instantiation type has already been set.");
        }
    }

    public ps2(j99 j99Var, j99... j99VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(j99Var);
        for (j99 j99Var2 : j99VarArr) {
            b7f.a(j99Var2, "Null interface");
        }
        Collections.addAll(this.b, j99VarArr);
    }
}
