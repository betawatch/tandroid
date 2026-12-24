// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ aj(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((fi7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((g58) obj).e;
            case 3:
                return ((g58) obj).e;
            case 4:
                if (((jlb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((lgd) obj).I;
            default:
                return ((lgd) obj).J;
        }
    }
}
