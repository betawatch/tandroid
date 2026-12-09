// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class es2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ts2 f;
    public final HashSet g;

    public es2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(r89.a(cls));
        for (Class cls2 : clsArr) {
            q5f.a(cls2, "Null interface");
            this.b.add(r89.a(cls2));
        }
    }

    public final void a(ah3 ah3Var) {
        if (this.b.contains(ah3Var.a)) {
            jh6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(ah3Var);
        }
    }

    public final fs2 b() {
        if (!(this.f != null)) {
            bqb.d("Missing required property: factory.");
            return null;
        }
        return new fs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            bqb.d("Instantiation type has already been set.");
        }
    }

    public es2(r89 r89Var, r89... r89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(r89Var);
        for (r89 r89Var2 : r89VarArr) {
            q5f.a(r89Var2, "Null interface");
        }
        Collections.addAll(this.b, r89VarArr);
    }
}
