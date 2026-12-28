// default package

import java.util.function.ToDoubleFunction;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class by7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ by7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((tsc) obj).rating;
            case 1:
                return ((tsc) obj).rating;
            case 2:
                return ((tsc) obj).rating;
            case 3:
                return gza.V0((rpc) obj);
            case 4:
                return gza.V0((xpc) obj);
            case 5:
                return gza.V0((tpc) obj);
            default:
                return ((xcf) obj).a;
        }
    }
}
