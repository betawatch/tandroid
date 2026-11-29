// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ fi(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((s67) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((mr7) obj).e;
            case 3:
                return ((mr7) obj).e;
            case 4:
                if (((n4b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((bwc) obj).I;
            default:
                return ((bwc) obj).J;
        }
    }
}
