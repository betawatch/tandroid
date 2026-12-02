// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
