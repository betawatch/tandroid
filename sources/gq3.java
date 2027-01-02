// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gq3 implements ny8 {
    public static final Object c = new Object();
    public volatile ny8 a;
    public volatile Object b;

    public static ny8 a(ny8 ny8Var) {
        if (ny8Var instanceof gq3) {
            return ny8Var;
        }
        gq3 gq3Var = new gq3();
        gq3Var.b = c;
        gq3Var.a = ny8Var;
        return gq3Var;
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
