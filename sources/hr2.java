// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public wr2 f;
    public final HashSet g;

    public hr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(c59.a(cls));
        for (Class cls2 : clsArr) {
            z1f.a(cls2, "Null interface");
            this.b.add(c59.a(cls2));
        }
    }

    public final void a(wf3 wf3Var) {
        if (this.b.contains(wf3Var.a)) {
            te6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(wf3Var);
        }
    }

    public final ir2 b() {
        if (!(this.f != null)) {
            rmb.g("Missing required property: factory.");
            return null;
        }
        return new ir2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            rmb.g("Instantiation type has already been set.");
        }
    }

    public hr2(c59 c59Var, c59... c59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(c59Var);
        for (c59 c59Var2 : c59VarArr) {
            z1f.a(c59Var2, "Null interface");
        }
        Collections.addAll(this.b, c59VarArr);
    }
}
