// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class as2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ps2 f;
    public final HashSet g;

    public as2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z89.a(cls));
        for (Class cls2 : clsArr) {
            hvh.a(cls2, "Null interface");
            this.b.add(z89.a(cls2));
        }
    }

    public final void a(bi3 bi3Var) {
        if (this.b.contains(bi3Var.a)) {
            ji6.l("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(bi3Var);
        }
    }

    public final bs2 b() {
        if (!(this.f != null)) {
            vce.b("Missing required property: factory.");
            return null;
        }
        return new bs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            vce.b("Instantiation type has already been set.");
        }
    }

    public as2(z89 z89Var, z89... z89VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(z89Var);
        for (z89 z89Var2 : z89VarArr) {
            hvh.a(z89Var2, "Null interface");
        }
        Collections.addAll(this.b, z89VarArr);
    }
}
