// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                return ((t87) obj).Z0();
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
