// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ai(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ug7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((s38) obj).e;
            case 3:
                return ((s38) obj).e;
            case 4:
                if (((ljb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((ydd) obj).I;
            default:
                return ((ydd) obj).J;
        }
    }
}
