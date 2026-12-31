// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ sf(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((z77) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((uu7) obj).e;
            case 3:
                return ((uu7) obj).e;
            case 4:
                if (((r4b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((x1g) obj).I;
            default:
                return ((x1g) obj).J;
        }
    }
}
