// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ut2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ju2 f;
    public final HashSet g;

    public ut2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kg9.a(cls));
        for (Class cls2 : clsArr) {
            pif.a(cls2, "Null interface");
            this.b.add(kg9.a(cls2));
        }
    }

    public final void a(ak3 ak3Var) {
        if (this.b.contains(ak3Var.a)) {
            nn6.k("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(ak3Var);
        }
    }

    public final vt2 b() {
        if (!(this.f != null)) {
            wzb.b("Missing required property: factory.");
            return null;
        }
        return new vt2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            wzb.b("Instantiation type has already been set.");
        }
    }

    public ut2(kg9 kg9Var, kg9... kg9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kg9Var);
        for (kg9 kg9Var2 : kg9VarArr) {
            pif.a(kg9Var2, "Null interface");
        }
        Collections.addAll(this.b, kg9VarArr);
    }
}
