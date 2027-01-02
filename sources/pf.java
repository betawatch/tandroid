// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                return ((n57) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((hs7) obj).e;
            case 3:
                return ((hs7) obj).e;
            case 4:
                if (((rza) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((t1g) obj).I;
            default:
                return ((t1g) obj).J;
        }
    }
}
