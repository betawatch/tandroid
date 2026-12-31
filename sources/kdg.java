// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kdg implements odg {
    public static final Object c = new Object();
    public volatile ldg a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static kdg b(ldg ldgVar) {
        if (ldgVar instanceof kdg) {
            return (kdg) ldgVar;
        }
        kdg kdgVar = new kdg();
        kdgVar.b = c;
        kdgVar.a = ldgVar;
        return kdgVar;
    }

    @Override // pdg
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
