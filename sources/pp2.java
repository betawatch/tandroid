// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pp2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public eq2 f;
    public final HashSet g;

    public pp2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y19.a(cls));
        for (Class cls2 : clsArr) {
            g7i.a(cls2, "Null interface");
            this.b.add(y19.a(cls2));
        }
    }

    public final void a(hf3 hf3Var) {
        if (this.b.contains(hf3Var.a)) {
            ld6.l("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(hf3Var);
        }
    }

    public final qp2 b() {
        if (!(this.f != null)) {
            fce.b("Missing required property: factory.");
            return null;
        }
        return new qp2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            fce.b("Instantiation type has already been set.");
        }
    }

    public pp2(y19 y19Var, y19... y19VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(y19Var);
        for (y19 y19Var2 : y19VarArr) {
            g7i.a(y19Var2, "Null interface");
        }
        Collections.addAll(this.b, y19VarArr);
    }
}
