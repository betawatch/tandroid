// default package

import j$.util.function.Predicate$-CC;
import java.util.function.Predicate;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tb5 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ssc b;

    public /* synthetic */ tb5(ssc sscVar, byte b) {
        this.a = b;
        this.b = sscVar;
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
        ssc sscVar = (ssc) obj;
        switch (this.a) {
            case 0:
                if (sscVar.id == this.b.id) {
                }
                break;
            default:
                if (sscVar.id == this.b.id) {
                }
                break;
        }
        return false;
    }
}
