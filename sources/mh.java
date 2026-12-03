// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ mh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((s87) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((du7) obj).e;
            case 3:
                return ((du7) obj).e;
            case 4:
                if (((l7b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((czc) obj).I;
            default:
                return ((czc) obj).J;
        }
    }
}
