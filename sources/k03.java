// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k03 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz0 b;

    public /* synthetic */ k03(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                ((o03) lz0Var).S1.addAll((List) obj2);
                break;
            default:
                ((d8a) lz0Var).b2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
