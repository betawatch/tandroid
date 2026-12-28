// default package

import j$.util.function.BiConsumer$-CC;
import java.util.List;
import java.util.function.BiConsumer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i03 implements BiConsumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;

    public /* synthetic */ i03(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                ((m03) d01Var).V1.addAll((List) obj2);
                break;
            default:
                ((waa) d01Var).e2.addAll((List) obj2);
                break;
        }
    }

    public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$-CC.$default$andThen(this, biConsumer);
    }
}
