// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rr3 implements e29 {
    public static final Object c = new Object();
    public volatile e29 a;
    public volatile Object b;

    public static e29 a(e29 e29Var) {
        if (e29Var instanceof rr3) {
            return e29Var;
        }
        rr3 rr3Var = new rr3();
        rr3Var.b = c;
        rr3Var.a = e29Var;
        return rr3Var;
    }

    @Override // e29
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
