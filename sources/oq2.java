// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public dr2 f;
    public final HashSet g;

    public oq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y39.a(cls));
        for (Class cls2 : clsArr) {
            v0f.a(cls2, "Null interface");
            this.b.add(y39.a(cls2));
        }
    }

    public final void a(cf3 cf3Var) {
        if (this.b.contains(cf3Var.a)) {
            wd6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(cf3Var);
        }
    }

    public final pq2 b() {
        if (!(this.f != null)) {
            llb.g("Missing required property: factory.");
            return null;
        }
        return new pq2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            llb.g("Instantiation type has already been set.");
        }
    }

    public oq2(y39 y39Var, y39... y39VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y39Var);
        for (y39 y39Var2 : y39VarArr) {
            v0f.a(y39Var2, "Null interface");
        }
        Collections.addAll(this.b, y39VarArr);
    }
}
