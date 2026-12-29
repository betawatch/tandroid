// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bs2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public qs2 f;
    public final HashSet g;

    public bs2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(sa9.a(cls));
        for (Class cls2 : clsArr) {
            xyh.a(cls2, "Null interface");
            this.b.add(sa9.a(cls2));
        }
    }

    public final void a(ci3 ci3Var) {
        if (this.b.contains(ci3Var.a)) {
            ej6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(ci3Var);
        }
    }

    public final cs2 b() {
        if (!(this.f != null)) {
            rfe.b("Missing required property: factory.");
            return null;
        }
        return new cs2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            rfe.b("Instantiation type has already been set.");
        }
    }

    public bs2(sa9 sa9Var, sa9... sa9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(sa9Var);
        for (sa9 sa9Var2 : sa9VarArr) {
            xyh.a(sa9Var2, "Null interface");
        }
        Collections.addAll(this.b, sa9VarArr);
    }
}
