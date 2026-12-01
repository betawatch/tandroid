// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                ((p7a) zy0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
