// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fq3 implements my8 {
    public static final Object c = new Object();
    public volatile my8 a;
    public volatile Object b;

    public static my8 a(my8 my8Var) {
        if (my8Var instanceof fq3) {
            return my8Var;
        }
        fq3 fq3Var = new fq3();
        fq3Var.b = c;
        fq3Var.a = my8Var;
        return fq3Var;
    }

    @Override // ny8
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
