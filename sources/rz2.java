// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz2 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy0 b;

    public /* synthetic */ rz2(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                ((vz2) zy0Var).S1.addAll((List) obj2);
                break;
            default:
                ((o7a) zy0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
