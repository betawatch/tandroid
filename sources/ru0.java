// default package

import j$.util.function.Predicate$-CC;
import java.util.HashSet;
import java.util.function.Predicate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ru0 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashSet b;

    public /* synthetic */ ru0(HashSet hashSet, byte b) {
        this.a = b;
        this.b = hashSet;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate$-CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$-CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean contains;
        byte b = this.a;
        HashSet hashSet = this.b;
        tu0 tu0Var = (tu0) obj;
        switch (b) {
            case 0:
                contains = hashSet.contains(Long.valueOf(tu0Var.b));
                break;
            default:
                contains = hashSet.contains(Long.valueOf(tu0Var.b));
                break;
        }
        return !contains;
    }
}
