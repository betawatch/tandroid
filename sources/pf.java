// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                return ((dc7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((cz7) obj).e;
            case 3:
                return ((cz7) obj).e;
            case 4:
                if (((qbb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((ztf) obj).I;
            default:
                return ((ztf) obj).J;
        }
    }
}
