// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ fh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((a77) obj).Z0();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ks7) obj).e;
            case 3:
                return ((ks7) obj).e;
            case 4:
                if (((n5b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((cxc) obj).I;
            default:
                return ((cxc) obj).J;
        }
    }
}
