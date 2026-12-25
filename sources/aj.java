// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                return ((qh7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((s48) obj).e;
            case 3:
                return ((s48) obj).e;
            case 4:
                if (((kkb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((cfd) obj).I;
            default:
                return ((cfd) obj).J;
        }
    }
}
