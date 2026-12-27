// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pu2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ev2 f;
    public final HashSet g;

    public pu2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(yh9.a(cls));
        for (Class cls2 : clsArr) {
            k4h.a(cls2, "Null interface");
            this.b.add(yh9.a(cls2));
        }
    }

    public final void a(xk3 xk3Var) {
        if (this.b.contains(xk3Var.a)) {
            po6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(xk3Var);
        }
    }

    public final qu2 b() {
        if (!(this.f != null)) {
            dld.b("Missing required property: factory.");
            return null;
        }
        return new qu2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            dld.b("Instantiation type has already been set.");
        }
    }

    public pu2(yh9 yh9Var, yh9... yh9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(yh9Var);
        for (yh9 yh9Var2 : yh9VarArr) {
            k4h.a(yh9Var2, "Null interface");
        }
        Collections.addAll(this.b, yh9VarArr);
    }
}
