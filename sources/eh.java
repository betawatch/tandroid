// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                return ((z77) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ot7) obj).e;
            case 3:
                return ((ot7) obj).e;
            case 4:
                if (((t6b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((hyc) obj).I;
            default:
                return ((hyc) obj).J;
        }
    }
}
