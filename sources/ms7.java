// default package

import java.util.function.ToDoubleFunction;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements ToDoubleFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((z1d) obj).rating;
            case 1:
                return ((z1d) obj).rating;
            case 2:
                return ((z1d) obj).rating;
            case 3:
                return mpa.V0((qwc) obj);
            case 4:
                return mpa.V0((wwc) obj);
            case 5:
                return mpa.V0((swc) obj);
            default:
                return ((uof) obj).a;
        }
    }
}
