// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ou2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public dv2 f;
    public final HashSet g;

    public ou2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(zg9.a(cls));
        for (Class cls2 : clsArr) {
            w2h.a(cls2, "Null interface");
            this.b.add(zg9.a(cls2));
        }
    }

    public final void a(wk3 wk3Var) {
        if (this.b.contains(wk3Var.a)) {
            no6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(wk3Var);
        }
    }

    public final pu2 b() {
        if (!(this.f != null)) {
            ujd.b("Missing required property: factory.");
            return null;
        }
        return new pu2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            ujd.b("Instantiation type has already been set.");
        }
    }

    public ou2(zg9 zg9Var, zg9... zg9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(zg9Var);
        for (zg9 zg9Var2 : zg9VarArr) {
            w2h.a(zg9Var2, "Null interface");
        }
        Collections.addAll(this.b, zg9VarArr);
    }
}
