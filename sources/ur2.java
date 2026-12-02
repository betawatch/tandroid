// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ur2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public js2 f;
    public final HashSet g;

    public ur2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59.a(cls));
        for (Class cls2 : clsArr) {
            x2f.a(cls2, "Null interface");
            this.b.add(t59.a(cls2));
        }
    }

    public final void a(pg3 pg3Var) {
        if (this.b.contains(pg3Var.a)) {
            of6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(pg3Var);
        }
    }

    public final vr2 b() {
        if (!(this.f != null)) {
            knb.g("Missing required property: factory.");
            return null;
        }
        return new vr2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            knb.g("Instantiation type has already been set.");
        }
    }

    public ur2(t59 t59Var, t59... t59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(t59Var);
        for (t59 t59Var2 : t59VarArr) {
            x2f.a(t59Var2, "Null interface");
        }
        Collections.addAll(this.b, t59VarArr);
    }
}
