// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                return ((y57) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((cr7) obj).e;
            case 3:
                return ((cr7) obj).e;
            case 4:
                if (((h4b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((svc) obj).I;
            default:
                return ((svc) obj).J;
        }
    }
}
