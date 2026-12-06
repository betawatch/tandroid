// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ th(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((k97) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((wv7) obj).e;
            case 3:
                return ((wv7) obj).e;
            case 4:
                if (((i9b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((z0d) obj).I;
            default:
                return ((z0d) obj).J;
        }
    }
}
