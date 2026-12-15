// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        hashSet.add(m99.a(cls));
        for (Class cls2 : clsArr) {
            l7f.a(cls2, "Null interface");
            this.b.add(m99.a(cls2));
        }
    }

    public final void a(lh3 lh3Var) {
        if (this.b.contains(lh3Var.a)) {
            gi6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(lh3Var);
        }
    }

    public final qs2 b() {
        if (!(this.f != null)) {
            prb.b("Missing required property: factory.");
            return null;
        }
        return new qs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            prb.b("Instantiation type has already been set.");
        }
    }

    public ps2(m99 m99Var, m99... m99VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(m99Var);
        for (m99 m99Var2 : m99VarArr) {
            l7f.a(m99Var2, "Null interface");
        }
        Collections.addAll(this.b, m99VarArr);
    }
}
