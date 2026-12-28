// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ pf(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((xa7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((wx7) obj).e;
            case 3:
                return ((wx7) obj).e;
            case 4:
                if (((x9b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((gqf) obj).I;
            default:
                return ((gqf) obj).J;
        }
    }
}
