// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lq2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ar2 f;
    public final HashSet g;

    public lq2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(k59.a(cls));
        for (Class cls2 : clsArr) {
            d7i.a(cls2, "Null interface");
            this.b.add(k59.a(cls2));
        }
    }

    public final void a(kg3 kg3Var) {
        if (this.b.contains(kg3Var.a)) {
            qf6.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(kg3Var);
        }
    }

    public final mq2 b() {
        if (!(this.f != null)) {
            une.b("Missing required property: factory.");
            return null;
        }
        return new mq2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            une.b("Instantiation type has already been set.");
        }
    }

    public lq2(k59 k59Var, k59... k59VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(k59Var);
        for (k59 k59Var2 : k59VarArr) {
            d7i.a(k59Var2, "Null interface");
        }
        Collections.addAll(this.b, k59VarArr);
    }
}
