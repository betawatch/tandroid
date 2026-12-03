// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                return ((u87) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((eu7) obj).e;
            case 3:
                return ((eu7) obj).e;
            case 4:
                if (((m7b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((dzc) obj).I;
            default:
                return ((dzc) obj).J;
        }
    }
}
