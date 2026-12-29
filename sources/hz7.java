// default package

import java.util.function.ToDoubleFunction;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ hz7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((mvc) obj).rating;
            case 1:
                return ((mvc) obj).rating;
            case 2:
                return ((mvc) obj).rating;
            case 3:
                return a1b.V0((jsc) obj);
            case 4:
                return a1b.V0((psc) obj);
            case 5:
                return a1b.V0((lsc) obj);
            default:
                return ((tgf) obj).a;
        }
    }
}
