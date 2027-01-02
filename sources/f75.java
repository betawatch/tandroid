// default package

import j$.util.function.Predicate$-CC;
import java.util.function.Predicate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f75 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1d b;

    public /* synthetic */ f75(y1d y1dVar, byte b) {
        this.a = b;
        this.b = y1dVar;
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
        y1d y1dVar = (y1d) obj;
        switch (this.a) {
            case 0:
                if (y1dVar.id == this.b.id) {
                }
                break;
            default:
                if (y1dVar.id == this.b.id) {
                }
                break;
        }
        return false;
    }
}
