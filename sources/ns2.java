// default package

import java.util.Collections;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ns2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public ct2 f;
    public final HashSet g;

    public ns2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kb9.a(cls));
        for (Class cls2 : clsArr) {
            waf.a(cls2, "Null interface");
            this.b.add(kb9.a(cls2));
        }
    }

    public final void a(ih3 ih3Var) {
        if (this.b.contains(ih3Var.a)) {
            vi6.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(ih3Var);
        }
    }

    public final os2 b() {
        if (!(this.f != null)) {
            cub.b("Missing required property: factory.");
            return null;
        }
        return new os2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            cub.b("Instantiation type has already been set.");
        }
    }

    public ns2(kb9 kb9Var, kb9... kb9VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(kb9Var);
        for (kb9 kb9Var2 : kb9VarArr) {
            waf.a(kb9Var2, "Null interface");
        }
        Collections.addAll(this.b, kb9VarArr);
    }
}
