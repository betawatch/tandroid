// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ eh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((a87) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((nt7) obj).e;
            case 3:
                return ((nt7) obj).e;
            case 4:
                if (((s6b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((gyc) obj).I;
            default:
                return ((gyc) obj).J;
        }
    }
}
