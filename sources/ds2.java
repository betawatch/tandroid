// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ds2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ss2 f;
    public final HashSet g;

    public ds2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(i89.a(cls));
        for (Class cls2 : clsArr) {
            h5f.a(cls2, "Null interface");
            this.b.add(i89.a(cls2));
        }
    }

    public final void a(zg3 zg3Var) {
        if (this.b.contains(zg3Var.a)) {
            ih6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(zg3Var);
        }
    }

    public final es2 b() {
        if (!(this.f != null)) {
            xpb.d("Missing required property: factory.");
            return null;
        }
        return new es2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            xpb.d("Instantiation type has already been set.");
        }
    }

    public ds2(i89 i89Var, i89... i89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(i89Var);
        for (i89 i89Var2 : i89VarArr) {
            h5f.a(i89Var2, "Null interface");
        }
        Collections.addAll(this.b, i89VarArr);
    }
}
