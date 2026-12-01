// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        hashSet.add(a59.a(cls));
        for (Class cls2 : clsArr) {
            y1f.a(cls2, "Null interface");
            this.b.add(a59.a(cls2));
        }
    }

    public final void a(wf3 wf3Var) {
        if (this.b.contains(wf3Var.a)) {
            ue6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(wf3Var);
        }
    }

    public final ir2 b() {
        if (!(this.f != null)) {
            qmb.g("Missing required property: factory.");
            return null;
        }
        return new ir2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            qmb.g("Instantiation type has already been set.");
        }
    }

    public hr2(a59 a59Var, a59... a59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(a59Var);
        for (a59 a59Var2 : a59VarArr) {
            y1f.a(a59Var2, "Null interface");
        }
        Collections.addAll(this.b, a59VarArr);
    }
}
