// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public cr2 f;
    public final HashSet g;

    public nq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(q29.a(cls));
        for (Class cls2 : clsArr) {
            bze.a(cls2, "Null interface");
            this.b.add(q29.a(cls2));
        }
    }

    public final void a(ze3 ze3Var) {
        if (this.b.contains(ze3Var.a)) {
            kr5.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(ze3Var);
        }
    }

    public final oq2 b() {
        if (!(this.f != null)) {
            wtb.i("Missing required property: factory.");
            return null;
        }
        return new oq2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            wtb.i("Instantiation type has already been set.");
        }
    }

    public nq2(q29 q29Var, q29... q29VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(q29Var);
        for (q29 q29Var2 : q29VarArr) {
            bze.a(q29Var2, "Null interface");
        }
        Collections.addAll(this.b, q29VarArr);
    }
}
