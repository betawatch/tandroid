// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ nh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((e97) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((pv7) obj).e;
            case 3:
                return ((pv7) obj).e;
            case 4:
                if (((z8b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((s0d) obj).I;
            default:
                return ((s0d) obj).J;
        }
    }
}
