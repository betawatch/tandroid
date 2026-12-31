// default package

import j$.util.function.Predicate$-CC;
import java.util.function.Predicate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class b95 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u1d b;

    public /* synthetic */ b95(u1d u1dVar, byte b) {
        this.a = b;
        this.b = u1dVar;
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
        u1d u1dVar = (u1d) obj;
        switch (this.a) {
            case 0:
                if (u1dVar.id == this.b.id) {
                }
                break;
            default:
                if (u1dVar.id == this.b.id) {
                }
                break;
        }
        return false;
    }
}
