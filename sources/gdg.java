// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gdg implements kdg {
    public static final Object c = new Object();
    public volatile hdg a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static gdg b(hdg hdgVar) {
        if (hdgVar instanceof gdg) {
            return (gdg) hdgVar;
        }
        gdg gdgVar = new gdg();
        gdgVar.b = c;
        gdgVar.a = hdgVar;
        return gdgVar;
    }

    @Override // ldg
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.a();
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
