// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kr2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public zr2 f;
    public final HashSet g;

    public kr2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z29.a(cls));
        for (Class cls2 : clsArr) {
            nze.a(cls2, "Null interface");
            this.b.add(z29.a(cls2));
        }
    }

    public final void a(zf3 zf3Var) {
        if (this.b.contains(zf3Var.a)) {
            no5.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(zf3Var);
        }
    }

    public final lr2 b() {
        if (!(this.f != null)) {
            okb.g("Missing required property: factory.");
            return null;
        }
        return new lr2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            okb.g("Instantiation type has already been set.");
        }
    }

    public kr2(z29 z29Var, z29... z29VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z29Var);
        for (z29 z29Var2 : z29VarArr) {
            nze.a(z29Var2, "Null interface");
        }
        Collections.addAll(this.b, z29VarArr);
    }
}
